package com.newrelic.agent.android.hybrid;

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
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class JSErrorDataReporter extends PayloadReporter {
    protected static final AtomicReference<JSErrorDataReporter> instance = new AtomicReference<>(null);
    private static final AtomicBoolean reportExceptions = new AtomicBoolean(false);
    private final AtomicInteger inFlightStartupSends;
    protected final JSErrorStore jsErrorStore;
    protected final Callable reportCachedJSErrorDataCallable;
    private final AtomicBoolean startupSendInProgress;

    public JSErrorDataReporter(AgentConfiguration agentConfiguration) {
        super(agentConfiguration);
        this.startupSendInProgress = new AtomicBoolean(false);
        this.inFlightStartupSends = new AtomicInteger(0);
        this.reportCachedJSErrorDataCallable = new Callable() { // from class: com.newrelic.agent.android.hybrid.JSErrorDataReporter.1
            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                JSErrorDataReporter.this.reportCachedJSErrorData();
                return null;
            }
        };
        this.jsErrorStore = agentConfiguration.getJsErrorStore();
        this.isEnabled.set(FeatureFlag.featureEnabled(FeatureFlag.JSError));
    }

    public static JSErrorDataReporter getInstance() {
        JSErrorDataReporter jSErrorDataReporter = instance.get();
        if (jSErrorDataReporter == null) {
            PayloadReporter.log.warn("JSErrorDataReporter.getInstance(): Reporter not initialized");
        }
        return jSErrorDataReporter;
    }

    public static JSErrorDataReporter initialize(AgentConfiguration agentConfiguration) {
        AtomicReference<JSErrorDataReporter> atomicReference = instance;
        JSErrorDataReporter jSErrorDataReporter = new JSErrorDataReporter(agentConfiguration);
        while (!atomicReference.compareAndSet(null, jSErrorDataReporter) && atomicReference.get() == null) {
        }
        reportExceptions.set(agentConfiguration.getReportHandledExceptions());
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
                JSErrorDataController.reset();
            }
        }
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvest() {
        PayloadController.submitCallable(this.reportCachedJSErrorDataCallable);
    }

    public void reportCachedJSErrorData() {
        if (Agent.hasReachableNetworkConnection(null)) {
            if (this.jsErrorStore == null) {
                PayloadReporter.log.warn("JSErrorStore is not initialized");
                return;
            }
            this.startupSendInProgress.set(true);
            try {
                List<JSErrorDataController.HarvestSnapshot> storedJSErrorData = JSErrorDataController.getInstance().getStoredJSErrorData();
                if (storedJSErrorData != null && !storedJSErrorData.isEmpty()) {
                    this.inFlightStartupSends.set(storedJSErrorData.size());
                    for (JSErrorDataController.HarvestSnapshot harvestSnapshot : storedJSErrorData) {
                        if (reportJSErrorData(new Payload(harvestSnapshot.payloadJson.getBytes(StandardCharsets.UTF_8)), harvestSnapshot.snapshotIds, true, harvestSnapshot.appVersion) == null && this.inFlightStartupSends.decrementAndGet() == 0) {
                            this.startupSendInProgress.set(false);
                        }
                    }
                    return;
                }
                this.startupSendInProgress.set(false);
            } catch (Exception e2) {
                this.inFlightStartupSends.set(0);
                this.startupSendInProgress.set(false);
                PayloadReporter.log.error("JSErrorDataReporter: Failed to report cached JS errors: " + e2.getMessage());
            }
        }
    }

    public Future reportJSErrorData(Payload payload, final List<String> list, final boolean z, String str) {
        JSErrorDataSender jSErrorDataSender = new JSErrorDataSender(payload, getAgentConfiguration(), str);
        if (payload.getBytes().length <= Constants.Network.MAX_PAYLOAD_SIZE) {
            return PayloadController.submitPayload(jSErrorDataSender, new PayloadSender.CompletionHandler() { // from class: com.newrelic.agent.android.hybrid.JSErrorDataReporter.2
                @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
                public void onException(PayloadSender payloadSender, Exception exc) {
                    if (z && JSErrorDataReporter.this.inFlightStartupSends.decrementAndGet() <= 0) {
                        JSErrorDataReporter.this.startupSendInProgress.set(false);
                    }
                    a.x(exc, "JSErrorDataReporter.reportJSErrorData(Payload): ", PayloadReporter.log);
                }

                @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
                public void onResponse(PayloadSender payloadSender) {
                    if (z && JSErrorDataReporter.this.inFlightStartupSends.decrementAndGet() <= 0) {
                        JSErrorDataReporter.this.startupSendInProgress.set(false);
                    }
                    if (payloadSender.isSuccessfulResponse()) {
                        JSErrorDataController.getInstance().deleteErrors(list);
                        StatsEngine.get().sampleMetricDataUsage(MetricNames.SUPPORTABILITY_SUBDESTINATION_OUTPUT_BYTES.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "f"), payloadSender.getPayload().getBytes().length, b.DEFAULT_ASPECT_RATIO);
                    } else if (payloadSender.getResponseCode() != 403) {
                        PayloadReporter.log.warn("JSErrorDataReporter: payload send failed, errors retained for retry");
                    } else {
                        JSErrorDataController.getInstance().deleteErrors(list);
                        PayloadReporter.log.error("JSErrorDataReporter: payload permanently rejected (403), errors discarded.");
                    }
                }
            });
        }
        StatsEngine.notice().inc(MetricNames.SUPPORTABILITY_MAXPAYLOADSIZELIMIT_ENDPOINT.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "f"));
        PayloadReporter.log.error("Unable to upload handled exceptions because payload is larger than 1 MB, handled exceptions are discarded.");
        return null;
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void start() {
        if (!PayloadController.isInitialized()) {
            PayloadReporter.log.error("JSErrorDataReporter.start(): Must initialize PayloadController first.");
        } else if (isEnabled() && this.isStarted.compareAndSet(false, true)) {
            Harvest.addHarvestListener(this);
        }
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void stop() {
        Harvest.removeHarvestListener(this);
    }

    public Future storeAndReportJSErrorData(Payload payload, List<String> list, String str) {
        return reportJSErrorData(payload, list, false, str);
    }
}
