package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.ApplicationFramework;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.harvest.HarvestConfiguration;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.Payload;
import com.newrelic.agent.android.payload.PayloadController;
import com.newrelic.agent.android.payload.PayloadReporter;
import com.newrelic.agent.android.payload.PayloadSender;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class SessionReplayReporter extends PayloadReporter {
    protected static final AtomicReference<SessionReplayReporter> instance = new AtomicReference<>(null);
    private Boolean hasMeta;
    protected final Callable reportCachedSessionReplayDataCallable;
    protected final SessionReplayStore sessionReplayStore;

    public SessionReplayReporter(AgentConfiguration agentConfiguration) {
        super(agentConfiguration);
        this.hasMeta = Boolean.TRUE;
        this.reportCachedSessionReplayDataCallable = new Callable() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayReporter.1
            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                SessionReplayReporter.this.reportCachedSessionReplayData();
                return null;
            }
        };
        this.sessionReplayStore = agentConfiguration.getSessionReplayStore();
        this.isEnabled.set(agentConfiguration.getSessionReplayConfiguration().isEnabled());
    }

    private Map<String, String> buildFrozenAttributes(Map<String, Object> map) {
        AnalyticsControllerImpl analyticsControllerImpl = AnalyticsControllerImpl.getInstance();
        AgentConfiguration agentConfiguration = AgentConfiguration.getInstance();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Constants.SessionReplay.ENTITY_GUID, agentConfiguration.getEntityGuid());
        linkedHashMap.put(Constants.SessionReplay.IS_FIRST_CHUNK, String.valueOf(map.get(Constants.SessionReplay.IS_FIRST_CHUNK)));
        linkedHashMap.put(Constants.SessionReplay.RRWEB_VERSION, Constants.SessionReplay.RRWEB_VERSION_VALUE);
        linkedHashMap.put(Constants.SessionReplay.DECOMPRESSED_BYTES, String.valueOf(map.get(Constants.SessionReplay.DECOMPRESSED_BYTES)));
        linkedHashMap.put(Constants.SessionReplay.PAYLOAD_TYPE, Constants.SessionReplay.PAYLOAD_TYPE_STANDARD);
        linkedHashMap.put(Constants.SessionReplay.REPLAY_FIRST_TIMESTAMP, String.valueOf(map.get(Constants.SessionReplay.FIRST_TIMESTAMP)));
        linkedHashMap.put(Constants.SessionReplay.REPLAY_LAST_TIMESTAMP, String.valueOf(map.get(Constants.SessionReplay.LAST_TIMESTAMP)));
        linkedHashMap.put(Constants.SessionReplay.CONTENT_ENCODING, "gzip");
        linkedHashMap.put("appVersion", Agent.getApplicationInformation().getAppVersion());
        linkedHashMap.put(Constants.INSTRUMENTATION_PROVIDER, Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE);
        linkedHashMap.put(Constants.INSTRUMENTATION_NAME, agentConfiguration.getApplicationFramework().equals(ApplicationFramework.Native) ? Constants.INSTRUMENTATION_ANDROID_NAME : agentConfiguration.getApplicationFramework().name());
        linkedHashMap.put(Constants.INSTRUMENTATION_VERSION, agentConfiguration.getApplicationFrameworkVersion());
        linkedHashMap.put(Constants.INSTRUMENTATION_COLLECTOR_NAME, Constants.INSTRUMENTATION_ANDROID_NAME);
        for (AnalyticsAttribute analyticsAttribute : analyticsControllerImpl.getSessionAttributes()) {
            linkedHashMap.put(analyticsAttribute.getName(), analyticsAttribute.asJsonElement().getAsString());
        }
        linkedHashMap.put(Constants.SessionReplay.HAS_META, String.valueOf(map.get(Constants.SessionReplay.HAS_META)));
        if (map.get("sessionId") != null) {
            linkedHashMap.put("sessionId", String.valueOf(map.get("sessionId")));
        }
        return linkedHashMap;
    }

    public static SessionReplayReporter getInstance() {
        return instance.get();
    }

    private static byte[] gzipCompress(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                gZIPOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static SessionReplayReporter initialize(AgentConfiguration agentConfiguration) {
        AtomicReference<SessionReplayReporter> atomicReference = instance;
        SessionReplayReporter sessionReplayReporter = new SessionReplayReporter(agentConfiguration);
        while (!atomicReference.compareAndSet(null, sessionReplayReporter) && atomicReference.get() == null) {
        }
        return instance.get();
    }

    public static boolean isInitialized() {
        return instance.get() != null;
    }

    private PayloadSender sendCachedPayload(OfflineSessionReplayPayload offlineSessionReplayPayload) {
        try {
            Future futureSubmitPayload = PayloadController.submitPayload(new SessionReplaySender(offlineSessionReplayPayload, getAgentConfiguration(), HarvestConfiguration.getDefaultHarvestConfiguration()), null);
            if (futureSubmitPayload == null) {
                return null;
            }
            Object obj = futureSubmitPayload.get();
            if (obj instanceof PayloadSender) {
                return (PayloadSender) obj;
            }
            return null;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException e2) {
            PayloadReporter.log.error("SessionReplayReporter.sendCachedPayload: ".concat(String.valueOf(e2)));
            return null;
        } catch (Exception e3) {
            com.airbnb.lottie.compose.a.x(e3, "SessionReplayReporter.sendCachedPayload: ", PayloadReporter.log);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldPersistForRetry(int i2) {
        if (i2 == 0) {
            return true;
        }
        return (i2 == 400 || i2 == 403) ? false : true;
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

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvest() {
        PayloadController.submitCallable(this.reportCachedSessionReplayDataCallable);
    }

    public void reportCachedSessionReplayData() {
        OfflineSessionReplayStore offlineSessionReplayStore;
        if (FeatureFlag.featureEnabled(FeatureFlag.OfflineStorage) && isInitialized() && (offlineSessionReplayStore = this.agentConfiguration.getOfflineSessionReplayStore()) != null && offlineSessionReplayStore.count() != 0 && Agent.hasReachableNetworkConnection(null)) {
            long payloadTTL = this.agentConfiguration.getPayloadTTL();
            for (OfflineSessionReplayPayload offlineSessionReplayPayload : offlineSessionReplayStore.fetchAll()) {
                if (offlineSessionReplayPayload.isStale(payloadTTL)) {
                    offlineSessionReplayStore.delete(offlineSessionReplayPayload);
                    StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_OFFLINE_STALE_DROPPED);
                } else {
                    PayloadSender payloadSenderSendCachedPayload = sendCachedPayload(offlineSessionReplayPayload);
                    if (payloadSenderSendCachedPayload != null && payloadSenderSendCachedPayload.isSuccessfulResponse()) {
                        offlineSessionReplayStore.delete(offlineSessionReplayPayload);
                        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_OFFLINE_FLUSHED);
                    } else {
                        if (payloadSenderSendCachedPayload == null || shouldPersistForRetry(payloadSenderSendCachedPayload.getResponseCode())) {
                            return;
                        }
                        offlineSessionReplayStore.delete(offlineSessionReplayPayload);
                        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_OFFLINE_REJECTED);
                        PayloadReporter.log.warn(androidx.compose.ui.unit.a.j(payloadSenderSendCachedPayload.getResponseCode(), "SessionReplayReporter: cached payload [", offlineSessionReplayPayload.getUuid(), "] permanently rejected (response ", "), dropped"));
                    }
                }
            }
        }
    }

    public Future reportSessionReplayData(Payload payload, Map<String, Object> map) throws IOException {
        map.put(Constants.SessionReplay.HAS_META, this.hasMeta);
        map.put(Constants.SessionReplay.DECOMPRESSED_BYTES, Integer.valueOf(payload.getBytes().length));
        byte[] bArrGzipCompress = gzipCompress(payload.getBytes());
        final OfflineSessionReplayPayload offlineSessionReplayPayload = null;
        if (bArrGzipCompress.length > Constants.Network.MAX_PAYLOAD_SIZE) {
            StatsEngine.SUPPORTABILITY.sample(MetricNames.SUPPORTABILITY_MAXPAYLOADSIZELIMIT_ENDPOINT.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "SessionReplay"), bArrGzipCompress.length);
            PayloadReporter.log.warn("SessionReplayReporter.reportSessionReplayData(Payload): Payload size (" + bArrGzipCompress.length + " bytes) exceeds maximum allowed size (1000000 bytes). Payload not sent.");
            return null;
        }
        final OfflineSessionReplayStore offlineSessionReplayStore = this.agentConfiguration.getOfflineSessionReplayStore();
        final boolean z = FeatureFlag.featureEnabled(FeatureFlag.OfflineStorage) && offlineSessionReplayStore != null;
        if (z) {
            if (!Agent.hasReachableNetworkConnection(null)) {
                Map<String, String> mapBuildFrozenAttributes = buildFrozenAttributes(map);
                mapBuildFrozenAttributes.put(AnalyticsAttribute.OFFLINE_NAME_ATTRIBUTE, "true");
                long jCurrentTimeMillis = System.currentTimeMillis();
                offlineSessionReplayStore.store(new OfflineSessionReplayPayload(payload.getUuid(), jCurrentTimeMillis, jCurrentTimeMillis, mapBuildFrozenAttributes, bArrGzipCompress));
                StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_OFFLINE_PERSISTED);
                StatsEngine.notice().inc(MetricNames.OFFLINE_STORAGE_SESSION_REPLAY_COUNT);
                com.airbnb.lottie.compose.a.y("SessionReplayReporter: network unreachable; payload [", payload.getUuid(), "] persisted to offline cache", PayloadReporter.log);
                return null;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            offlineSessionReplayPayload = new OfflineSessionReplayPayload(payload.getUuid(), jCurrentTimeMillis2, jCurrentTimeMillis2, buildFrozenAttributes(map), bArrGzipCompress);
        }
        return PayloadController.submitPayload(new SessionReplaySender(new Payload(bArrGzipCompress), getAgentConfiguration(), HarvestConfiguration.getDefaultHarvestConfiguration(), map), new PayloadSender.CompletionHandler() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayReporter.2
            @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
            public void onException(PayloadSender payloadSender, Exception exc) {
                OfflineSessionReplayPayload offlineSessionReplayPayload2;
                OfflineSessionReplayStore offlineSessionReplayStore2;
                com.airbnb.lottie.compose.a.x(exc, "SessionReplayReporter.reportSessionReplayData(Payload): ", PayloadReporter.log);
                if (!z || (offlineSessionReplayPayload2 = offlineSessionReplayPayload) == null || (offlineSessionReplayStore2 = offlineSessionReplayStore) == null) {
                    return;
                }
                offlineSessionReplayStore2.store(offlineSessionReplayPayload2);
                StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_OFFLINE_PERSISTED);
            }

            @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
            public void onResponse(PayloadSender payloadSender) {
                if (payloadSender.isSuccessfulResponse() || !z || offlineSessionReplayPayload == null || offlineSessionReplayStore == null) {
                    return;
                }
                int responseCode = payloadSender.getResponseCode();
                if (SessionReplayReporter.shouldPersistForRetry(responseCode)) {
                    offlineSessionReplayStore.store(offlineSessionReplayPayload);
                    StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_OFFLINE_PERSISTED);
                    PayloadReporter.log.debug(androidx.compose.ui.unit.a.j(responseCode, "SessionReplayReporter: payload [", offlineSessionReplayPayload.getUuid(), "] persisted for retry (response ", ")"));
                }
            }
        });
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void start() {
        if (!PayloadController.isInitialized()) {
            PayloadReporter.log.error("SessionReplayDataReporter.start(): Must initialize PayloadController first.");
        } else if (isEnabled() && this.isStarted.compareAndSet(false, true) && FeatureFlag.featureEnabled(FeatureFlag.OfflineStorage)) {
            Harvest.addHarvestListener(this);
        }
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void stop() {
        Harvest.removeHarvestListener(this);
    }

    public void storeAndReportSessionReplayData(Payload payload, Map<String, Object> map) {
        try {
            reportSessionReplayData(payload, map);
        } catch (IOException e2) {
            PayloadReporter.log.error("SessionReplayReporter.storeAndReportSessionReplayData(Payload): ".concat(String.valueOf(e2)));
        }
    }

    public static boolean reportSessionReplayData(byte[] bArr, Map<String, Object> map) {
        if (isInitialized() && map != null) {
            instance.get().storeAndReportSessionReplayData(new Payload(bArr), map);
            return true;
        }
        PayloadReporter.log.error("SessionReplayDataReporter not initialized");
        return false;
    }
}
