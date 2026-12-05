package com.newrelic.agent.android.aei;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.PayloadController;
import com.newrelic.agent.android.payload.PayloadReporter;
import com.newrelic.agent.android.payload.PayloadSender;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes.dex */
public class AEITraceReporter extends PayloadReporter {
    static final String FILE_MASK = "threads-%s.dat";
    static final String TRACE_DATA_DIR = "aeitrace/";
    protected static AtomicReference<AEITraceReporter> instance = new AtomicReference<>(null);
    static long reportTTL = 172800;
    protected final Callable reportCachedAgentDataCallable;
    File traceStore;

    public AEITraceReporter(AgentConfiguration agentConfiguration) {
        super(agentConfiguration);
        this.traceStore = new File(System.getProperty("java.io.tmpdir", "/tmp"), TRACE_DATA_DIR).getAbsoluteFile();
        this.reportCachedAgentDataCallable = new com.amazonaws.waf.mobilesdk.j.f(this, 4);
        setEnabled(agentConfiguration.getApplicationExitConfiguration().isEnabled());
    }

    public static AEITraceReporter getInstance() {
        return instance.get();
    }

    public static AEITraceReporter initialize(File file, AgentConfiguration agentConfiguration) throws IOException {
        if (!file.isDirectory() || !file.exists() || !file.canWrite()) {
            kotlinx.io.a.B(w.D("Trace reports directory [", file.getAbsolutePath(), "] must exist and be writable!"));
            return null;
        }
        AtomicReference<AEITraceReporter> atomicReference = instance;
        AEITraceReporter aEITraceReporter = new AEITraceReporter(agentConfiguration);
        while (!atomicReference.compareAndSet(null, aEITraceReporter)) {
            if (atomicReference.get() != null) {
                return instance.get();
            }
        }
        AEITraceReporter aEITraceReporter2 = getInstance();
        File file2 = new File(file, TRACE_DATA_DIR);
        aEITraceReporter2.traceStore = file2;
        file2.mkdirs();
        if (!aEITraceReporter2.traceStore.exists() || !aEITraceReporter2.traceStore.canWrite()) {
            kotlinx.io.a.B(w.D("AEI: Threads directory [", file.getAbsolutePath(), "] must exist and be writable!"));
            return null;
        }
        AgentLog agentLog = PayloadReporter.log;
        agentLog.debug("AEI: saving AEI trace data to " + aEITraceReporter2.traceStore.getAbsolutePath());
        agentLog.debug("AEI: reporter instance initialized");
        return instance.get();
    }

    public static boolean isInitialized() {
        return instance.get() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$expire$3(long j2, File file) {
        return file.exists() && file.lastModified() + j2 < System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$expire$4(File file) {
        com.airbnb.lottie.compose.a.y("AEI:Thread data [", file.getName(), "] has expired and will be removed.", PayloadReporter.log);
        safeDelete(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getCachedTraces$2(String str, File file) {
        return file.isFile() && file.getName().matches(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$new$0() throws Exception {
        postCachedAgentData();
        if (!getCachedTraces().isEmpty()) {
            return null;
        }
        shutdown();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$postCachedAgentData$1(File file) {
        if (!postAEITrace(file)) {
            com.google.android.gms.internal.mlkit_genai_prompt.a.o("AEITraceReporter: upload failed for trace data [", file.getAbsolutePath(), "]", PayloadReporter.log);
            return;
        }
        AgentLog agentLog = PayloadReporter.log;
        agentLog.info("AEI: Uploaded trace data [" + file.getAbsolutePath() + "]");
        if (safeDelete(file)) {
            com.airbnb.lottie.compose.a.y("AEI: Trace data artifact[", file.getName(), "] removed from device", agentLog);
        }
    }

    public static void shutdown() {
        if (isInitialized()) {
            instance.get().stop();
            instance.set(null);
        }
    }

    public Set<File> expire(final long j2) {
        Set<File> set = (Set) Streams.list(this.traceStore, new FileFilter() { // from class: com.newrelic.agent.android.aei.f
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return AEITraceReporter.lambda$expire$3(j2, file);
            }
        }).collect(Collectors.toSet());
        set.forEach(new g(this, 0));
        return set;
    }

    public File generateUniqueDataFilename(int i2) {
        File file;
        int i3 = 5;
        while (true) {
            File file2 = this.traceStore;
            Locale.getDefault();
            file = new File(file2, "threads-" + i2 + ".dat");
            if (!file.exists() || 0 >= file.length()) {
                break;
            }
            int i4 = i3 - 1;
            if (i3 <= 0) {
                break;
            }
            i3 = i4;
        }
        if (file.exists()) {
            return null;
        }
        return file;
    }

    public Set<File> getCachedTraces() {
        HashSet hashSet = new HashSet();
        try {
            Locale.getDefault();
            return (Set) Streams.list(this.traceStore).filter(new h(0)).collect(Collectors.toSet());
        } catch (Exception e2) {
            com.airbnb.lottie.compose.a.x(e2, "AEI:Can't query cached log reports: ", PayloadReporter.log);
            return hashSet;
        }
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvest() {
        postCachedAgentData();
        if (getCachedTraces().isEmpty()) {
            shutdown();
        }
    }

    public Future postAEITrace(String str) {
        if (!Harvest.getHarvestConfiguration().getDataToken().isValid()) {
            PayloadReporter.log.error("AEITraceReporter: agent has not successfully connected and cannot report AEITrace.");
        } else {
            if (str != null) {
                AEITrace aEITraceDecomposeFromSystemTrace = new AEITrace().decomposeFromSystemTrace(str);
                if (aEITraceDecomposeFromSystemTrace.toString().getBytes().length > Constants.Network.MAX_PAYLOAD_SIZE) {
                    StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MAXPAYLOADSIZELIMIT_ENDPOINT.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "errors"));
                    return null;
                }
                PayloadSender.CompletionHandler completionHandler = new PayloadSender.CompletionHandler() { // from class: com.newrelic.agent.android.aei.AEITraceReporter.1
                    @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
                    public void onException(PayloadSender payloadSender, Exception exc) {
                        com.airbnb.lottie.compose.a.x(exc, "AEITraceReporter: AEITrace upload failed: ", PayloadReporter.log);
                    }

                    @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
                    public void onResponse(PayloadSender payloadSender) {
                        if (payloadSender.isSuccessfulResponse()) {
                            StatsEngine.get().sampleMetricDataUsage(MetricNames.SUPPORTABILITY_SUBDESTINATION_OUTPUT_BYTES.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "mobile_crash"), payloadSender.getPayloadSize(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        }
                    }
                };
                AEITraceSender aEITraceSender = new AEITraceSender(aEITraceDecomposeFromSystemTrace.toString(), this.agentConfiguration);
                if (!aEITraceSender.shouldUploadOpportunistically()) {
                    PayloadReporter.log.warn("AEITraceReporter: network is unreachable. AEITrace will be uploaded on next app launch");
                }
                return PayloadController.submitPayload(aEITraceSender, completionHandler);
            }
            PayloadReporter.log.warn("AEITraceReporter: attempted to report null AEITrace.");
        }
        return null;
    }

    public void postCachedAgentData() {
        if (isInitialized() && Agent.hasReachableNetworkConnection(null)) {
            getCachedTraces().forEach(new g(this, 1));
        }
        expire(Math.toIntExact(reportTTL));
    }

    public void reportAEITrace(String str, File file) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file, false);
            try {
                fileOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
                fileOutputStream.flush();
                fileOutputStream.close();
                file.setReadOnly();
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e2) {
            PayloadReporter.log.debug("AEITraceReporter: AppExitInfo artifact error. ".concat(String.valueOf(e2)));
        }
    }

    public boolean safeDelete(File file) {
        file.setReadOnly();
        file.delete();
        return !file.exists();
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void start() {
        if (isInitialized()) {
            if (!this.isStarted.compareAndSet(false, true)) {
                PayloadReporter.log.error("AEITraceReporter: failed to initialize.");
            } else {
                Harvest.addHarvestListener(instance.get());
                this.isStarted.set(true);
            }
        }
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void stop() {
        if (isStarted()) {
            Harvest.removeHarvestListener(instance.get());
            this.isStarted.set(false);
        }
    }

    public void reportAEITrace(String str, int i2) {
        reportAEITrace(str, generateUniqueDataFilename(i2));
    }

    public boolean postAEITrace(File file) {
        if (Harvest.getHarvestConfiguration().getDataToken().isValid()) {
            try {
                if (file.exists()) {
                    AEITraceSender aEITraceSender = new AEITraceSender(file, this.agentConfiguration);
                    aEITraceSender.call().getResponseCode();
                    return aEITraceSender.isSuccessfulResponse();
                }
                PayloadReporter.log.warn("AEI: Trace [" + file.getName() + "] vanished before it could be uploaded.");
                return false;
            } catch (Exception e2) {
                com.airbnb.lottie.compose.a.x(e2, "AEI: Trace upload failed: ", AgentLogManager.getAgentLog());
                return false;
            }
        }
        PayloadReporter.log.warn("AEITraceReporter: agent has not successfully connected and cannot report AEITrace. Will retry later");
        return false;
    }
}
