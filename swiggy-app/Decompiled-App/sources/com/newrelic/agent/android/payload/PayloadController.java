package com.newrelic.agent.android.payload;

import androidx.compose.ui.platform.m;
import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.agentdata.AgentDataReporter;
import com.newrelic.agent.android.crash.CrashReporter;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.harvest.HarvestLifecycleAware;
import com.newrelic.agent.android.hybrid.JSErrorDataReporter;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.sessionReplay.SessionReplayReporter;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.stats.TicToc;
import com.newrelic.agent.android.util.NamedThreadFactory;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class PayloadController implements HarvestLifecycleAware {
    public static final int PAYLOAD_COLLECTOR_TIMEOUT = 5000;
    public static final long PAYLOAD_REQUEUE_PERIOD_MS = 120000;
    private final AgentConfiguration agentConfiguration;
    protected static final AgentLog log = AgentLogManager.getAgentLog();
    protected static Lock payloadQueueLock = new ReentrantLock(false);
    protected static AtomicReference<PayloadController> instance = new AtomicReference<>(null);
    protected static ThrottledScheduledThreadPoolExecutor queueExecutor = null;
    protected static ScheduledFuture<?> requeueFuture = null;
    protected static ConcurrentLinkedQueue<PayloadReaper> payloadReaperQueue = null;
    protected static ConcurrentLinkedQueue<PayloadReaper> payloadReaperRetryQueue = null;
    protected static Map<String, Future> reapersInFlight = null;
    protected static boolean opportunisticUploads = false;
    protected static final Runnable dequeueRunnable = new m(10);
    protected static final Runnable requeueRunnable = new m(11);

    public static class ThrottledScheduledThreadPoolExecutor extends ScheduledThreadPoolExecutor implements AutoCloseable {
        protected static final int THROTTLE_LIMIT = 16;
        protected static final int THROTTLE_SLEEP = 50;

        public ThrottledScheduledThreadPoolExecutor(int i2, ThreadFactory threadFactory) {
            super(i2, threadFactory);
        }

        @Override // java.lang.AutoCloseable
        public final /* synthetic */ void close() {
            boolean zIsTerminated;
            if (this == ForkJoinPool.commonPool() || (zIsTerminated = isTerminated())) {
                return;
            }
            shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }

        @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Callable<T> callable) {
            if (getQueue().size() >= 16) {
                StatsEngine.get().inc(MetricNames.SUPPORTABILITY_HEX_UPLOAD_THROTTLED);
            }
            return super.submit(callable);
        }
    }

    public PayloadController(AgentConfiguration agentConfiguration) {
        this.agentConfiguration = agentConfiguration;
    }

    private final void dequeuePayloadSenders() {
        if (payloadQueueLock.tryLock()) {
            while (!payloadReaperQueue.isEmpty()) {
                try {
                    PayloadReaper payloadReaperPoll = payloadReaperQueue.poll();
                    if (payloadReaperPoll != null) {
                        try {
                            submitPayload(payloadReaperPoll);
                        } catch (Exception e2) {
                            log.error("PayloadController.dequeuePayloadSenders(): " + String.valueOf(e2));
                        }
                    }
                } catch (Throwable th) {
                    payloadQueueLock.unlock();
                    throw th;
                }
            }
            payloadQueueLock.unlock();
        }
    }

    public static PayloadController initialize(AgentConfiguration agentConfiguration) {
        AtomicReference<PayloadController> atomicReference = instance;
        PayloadController payloadController = new PayloadController(agentConfiguration);
        while (!atomicReference.compareAndSet(null, payloadController)) {
            if (atomicReference.get() != null) {
                return instance.get();
            }
        }
        payloadReaperQueue = new ConcurrentLinkedQueue<>();
        payloadReaperRetryQueue = new ConcurrentLinkedQueue<>();
        ThrottledScheduledThreadPoolExecutor throttledScheduledThreadPoolExecutor = new ThrottledScheduledThreadPoolExecutor(agentConfiguration.getIOThreadSize(), new NamedThreadFactory("PayloadWorker"));
        queueExecutor = throttledScheduledThreadPoolExecutor;
        requeueFuture = throttledScheduledThreadPoolExecutor.scheduleWithFixedDelay(requeueRunnable, PAYLOAD_REQUEUE_PERIOD_MS, PAYLOAD_REQUEUE_PERIOD_MS, TimeUnit.MILLISECONDS);
        reapersInFlight = new ConcurrentHashMap();
        opportunisticUploads = false;
        CrashReporter crashReporterInitialize = CrashReporter.initialize(agentConfiguration);
        if (crashReporterInitialize != null) {
            crashReporterInitialize.start();
        } else {
            log.warn("PayloadController: No crash reporter - crash reporting will be disabled");
        }
        AgentDataReporter agentDataReporterInitialize = AgentDataReporter.initialize(agentConfiguration);
        if (agentDataReporterInitialize != null) {
            agentDataReporterInitialize.start();
        } else {
            log.warn("PayloadController: No payload reporter - payload reporting will be disabled");
        }
        SessionReplayReporter sessionReplayReporterInitialize = SessionReplayReporter.initialize(agentConfiguration);
        if (sessionReplayReporterInitialize != null) {
            sessionReplayReporterInitialize.start();
        } else {
            log.warn("SessionReplayController: No session replay reporter - session replay reporting will be disabled");
        }
        JSErrorDataReporter jSErrorDataReporterInitialize = JSErrorDataReporter.initialize(agentConfiguration);
        if (jSErrorDataReporterInitialize != null) {
            jSErrorDataReporterInitialize.start();
        } else {
            log.warn("JSErrorDataController: No JSError reporter - JSError reporting will be disabled");
        }
        Harvest.addHarvestListener(instance.get());
        return instance.get();
    }

    public static boolean isInitialized() {
        return instance.get() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0() {
        if (isInitialized()) {
            instance.get().dequeuePayloadSenders();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$1() {
        if (isInitialized()) {
            instance.get().requeuePayloadSenders();
        }
    }

    public static boolean payloadInFlight(Payload payload) {
        return reapersInFlight.containsKey(payload.getUuid());
    }

    private void requeuePayloadSenders() {
        if (payloadQueueLock.tryLock()) {
            while (!payloadReaperRetryQueue.isEmpty()) {
                try {
                    PayloadReaper payloadReaperPoll = payloadReaperRetryQueue.poll();
                    if (payloadReaperPoll != null) {
                        if (payloadReaperPoll.sender.getPayload().isStale(this.agentConfiguration.getPayloadTTL())) {
                            log.warn("PayloadController: Will not re-queue stale payload.");
                        } else {
                            submitPayload(payloadReaperPoll);
                        }
                    }
                } catch (Throwable th) {
                    payloadQueueLock.unlock();
                    throw th;
                }
            }
            payloadQueueLock.unlock();
        }
    }

    public static boolean shouldUploadOpportunistically() {
        return opportunisticUploads && Agent.hasReachableNetworkConnection(null);
    }

    public static void shutdown() {
        if (isInitialized()) {
            try {
                Harvest.removeHarvestListener(instance.get());
                ScheduledFuture<?> scheduledFuture = requeueFuture;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    requeueFuture = null;
                }
                ThrottledScheduledThreadPoolExecutor throttledScheduledThreadPoolExecutor = queueExecutor;
                if (throttledScheduledThreadPoolExecutor != null) {
                    throttledScheduledThreadPoolExecutor.shutdown();
                    try {
                        if (!queueExecutor.awaitTermination(5000L, TimeUnit.MILLISECONDS)) {
                            log.warn("PayloadController: upload thread(s) timed-out before handler");
                            queueExecutor.shutdownNow();
                        }
                        AgentDataReporter.shutdown();
                        CrashReporter.shutdown();
                        SessionReplayReporter.shutdown();
                        JSErrorDataReporter.shutdown();
                    } catch (InterruptedException e2) {
                        log.error("PayloadController.shutdown(): ".concat(String.valueOf(e2)));
                    }
                }
                instance.set(null);
            } catch (Exception e3) {
                com.airbnb.lottie.compose.a.x(e3, "PayloadController.shutdown(): ", log);
            }
        }
    }

    public static Future submitCallable(Callable<?> callable) {
        return queueExecutor.submit(callable);
    }

    public static Future submitPayload(PayloadSender payloadSender, PayloadSender.CompletionHandler completionHandler) {
        TicToc ticToc = new TicToc();
        if (!isInitialized()) {
            return null;
        }
        ticToc.tic();
        PayloadReaper payloadReaper = new PayloadReaper(payloadSender, completionHandler) { // from class: com.newrelic.agent.android.payload.PayloadController.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.newrelic.agent.android.payload.PayloadReaper, java.util.concurrent.Callable
            public PayloadSender call() throws Exception {
                PayloadSender payloadSenderCall = super.call();
                if (payloadSenderCall != null && !payloadSenderCall.isSuccessfulResponse() && payloadSenderCall.shouldRetry()) {
                    PayloadController.payloadReaperRetryQueue.offer(this);
                }
                PayloadController.reapersInFlight.remove(getUuid());
                return payloadSenderCall;
            }
        };
        payloadReaperQueue.remove(payloadReaper);
        payloadReaperRetryQueue.remove(payloadReaper);
        Future futureSubmit = reapersInFlight.get(payloadReaper.getUuid());
        if (futureSubmit != null) {
            log.warn("PayloadController: Upload of payload [" + payloadReaper.getUuid() + "] is already in progress.");
            return futureSubmit;
        }
        if (payloadSender.shouldUploadOpportunistically()) {
            futureSubmit = queueExecutor.submit(payloadReaper);
            reapersInFlight.put(payloadReaper.getUuid(), futureSubmit);
        } else {
            payloadReaperQueue.offer(payloadReaper);
        }
        log.debug("PayloadController: " + ticToc.toc() + "ms. waiting to submit payload [" + payloadReaper.getUuid() + "].");
        return futureSubmit;
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvest() {
        queueExecutor.submit(dequeueRunnable);
    }

    public boolean uploadOpportunistically() {
        return opportunisticUploads;
    }

    public static Future submitPayload(PayloadSender payloadSender) {
        return submitPayload(payloadSender, null);
    }

    public static Future submitPayload(PayloadReaper payloadReaper) {
        if (!isInitialized()) {
            return null;
        }
        payloadReaperQueue.remove(payloadReaper);
        payloadReaperRetryQueue.remove(payloadReaper);
        Future future = reapersInFlight.get(payloadReaper.getUuid());
        if (future != null) {
            log.warn("PayloadController: Upload of payload [" + payloadReaper.getUuid() + "] is already in progress.");
            return future;
        }
        Future futureSubmit = queueExecutor.submit(payloadReaper);
        reapersInFlight.put(payloadReaper.getUuid(), futureSubmit);
        return futureSubmit;
    }
}
