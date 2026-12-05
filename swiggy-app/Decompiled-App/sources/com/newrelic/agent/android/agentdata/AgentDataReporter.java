package com.newrelic.agent.android.agentdata;

import com.airbnb.lottie.compose.a;
import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.Payload;
import com.newrelic.agent.android.payload.PayloadController;
import com.newrelic.agent.android.payload.PayloadReporter;
import com.newrelic.agent.android.payload.PayloadSender;
import com.newrelic.agent.android.payload.PayloadStore;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class AgentDataReporter extends PayloadReporter {
    protected static final AtomicReference<AgentDataReporter> instance = new AtomicReference<>(null);
    private static boolean reportExceptions = false;
    protected final PayloadStore<Payload> payloadStore;
    protected final Callable reportCachedAgentDataCallable;

    public AgentDataReporter(AgentConfiguration agentConfiguration) {
        super(agentConfiguration);
        this.reportCachedAgentDataCallable = new Callable() { // from class: com.newrelic.agent.android.agentdata.AgentDataReporter.1
            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                AgentDataReporter.this.reportCachedAgentData();
                return null;
            }
        };
        this.payloadStore = agentConfiguration.getPayloadStore();
        this.isEnabled.set(FeatureFlag.featureEnabled(FeatureFlag.HandledExceptions));
    }

    public static AgentDataReporter getInstance() {
        return instance.get();
    }

    public static AgentDataReporter initialize(AgentConfiguration agentConfiguration) {
        AtomicReference<AgentDataReporter> atomicReference = instance;
        AgentDataReporter agentDataReporter = new AgentDataReporter(agentConfiguration);
        while (!atomicReference.compareAndSet(null, agentDataReporter) && atomicReference.get() == null) {
        }
        reportExceptions = agentConfiguration.getReportHandledExceptions();
        return instance.get();
    }

    public static boolean isInitialized() {
        return instance.get() != null;
    }

    public static void shutdown() {
        if (isInitialized()) {
            try {
                instance.get().stop();
            } finally {
                instance.set(null);
            }
        }
    }

    public void deletePayload(Payload payload) {
        PayloadStore<Payload> payloadStore = this.payloadStore;
        if (payloadStore != null) {
            payloadStore.delete(payload);
        }
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public boolean isPayloadStale(Payload payload) {
        if (!payload.isStale(this.agentConfiguration.getPayloadTTL())) {
            return false;
        }
        deletePayload(payload);
        PayloadReporter.log.info("Payload [" + payload.getUuid() + "] has become stale, and has been removed");
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_PAYLOAD_REMOVED_STALE);
        return true;
    }

    public void onAgentDataResponse(PayloadSender payloadSender) {
        if (payloadSender.isSuccessfulResponse()) {
            deletePayload(payloadSender.getPayload());
            StatsEngine.get().sampleMetricDataUsage(MetricNames.SUPPORTABILITY_SUBDESTINATION_OUTPUT_BYTES.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "f"), payloadSender.getPayload().getBytes().length, b.DEFAULT_ASPECT_RATIO);
        } else if (payloadSender.getResponseCode() == 400 || payloadSender.getResponseCode() == 403) {
            deletePayload(payloadSender.getPayload());
        } else if (FeatureFlag.featureEnabled(FeatureFlag.OfflineStorage)) {
            PayloadReporter.log.warn("AgentDataReporter didn't send due to lack of network connection");
        }
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvest() {
        PayloadController.submitCallable(this.reportCachedAgentDataCallable);
    }

    public Future reportAgentData(Payload payload) {
        AgentDataSender agentDataSender = new AgentDataSender(payload, getAgentConfiguration());
        if (payload.getBytes().length <= Constants.Network.MAX_PAYLOAD_SIZE) {
            return PayloadController.submitPayload(agentDataSender, new PayloadSender.CompletionHandler() { // from class: com.newrelic.agent.android.agentdata.AgentDataReporter.3
                @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
                public void onException(PayloadSender payloadSender, Exception exc) {
                    a.x(exc, "AgentDataReporter.reportAgentData(Payload): ", PayloadReporter.log);
                }

                @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
                public void onResponse(PayloadSender payloadSender) {
                    AgentDataReporter.this.onAgentDataResponse(payloadSender);
                }
            });
        }
        StatsEngine.notice().inc(MetricNames.SUPPORTABILITY_MAXPAYLOADSIZELIMIT_ENDPOINT.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "f"));
        deletePayload(payload);
        PayloadReporter.log.error("Unable to upload handled exceptions because payload is larger than 1 MB, handled exceptions are discarded.");
        return null;
    }

    public void reportCachedAgentData() {
        if (Agent.hasReachableNetworkConnection(null)) {
            if (!isInitialized()) {
                PayloadReporter.log.error("AgentDataReporter not initialized");
                return;
            }
            PayloadStore<Payload> payloadStore = this.payloadStore;
            if (payloadStore != null) {
                for (Payload payload : payloadStore.fetchAll()) {
                    if (!isPayloadStale(payload)) {
                        reportAgentData(payload);
                    }
                }
            }
        }
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void start() {
        if (!PayloadController.isInitialized()) {
            PayloadReporter.log.error("AgentDataReporter.start(): Must initialize PayloadController first.");
        } else if (isEnabled() && this.isStarted.compareAndSet(false, true)) {
            PayloadController.submitCallable(this.reportCachedAgentDataCallable);
            Harvest.addHarvestListener(this);
        }
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void stop() {
        Harvest.removeHarvestListener(this);
    }

    public Future storeAndReportAgentData(Payload payload) {
        if (this.payloadStore != null && payload.isPersisted() && this.payloadStore.store(payload)) {
            payload.setPersisted(false);
        }
        return reportAgentData(payload);
    }

    public static boolean reportAgentData(byte[] bArr) {
        if (isInitialized()) {
            if (!reportExceptions) {
                return false;
            }
            final Payload payload = new Payload(bArr);
            AgentDataReporter agentDataReporter = instance.get();
            if (PayloadController.isInitialized()) {
                PayloadController.submitCallable(new Callable<Void>() { // from class: com.newrelic.agent.android.agentdata.AgentDataReporter.2
                    @Override // java.util.concurrent.Callable
                    public Void call() {
                        try {
                            AgentDataReporter.this.storeAndReportAgentData(payload);
                            return null;
                        } catch (Exception e2) {
                            a.x(e2, "AgentDataReporter.reportAgentData: failed to store/report handled exception off-thread: ", PayloadReporter.log);
                            return null;
                        }
                    }
                });
                return true;
            }
            agentDataReporter.storeAndReportAgentData(payload);
            return true;
        }
        PayloadReporter.log.error("AgentDataReporter not initialized");
        return false;
    }
}
