package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.ApplicationFramework;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.harvest.HarvestConfiguration;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.Payload;
import com.newrelic.agent.android.payload.PayloadSender;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.APIConstants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplaySender extends PayloadSender {
    private final Map<String, String> frozenAttributes;
    private final long frozenUrlTimestamp;
    private HarvestConfiguration harvestConfiguration;
    private final boolean isFromOfflineStore;
    protected Payload payload;
    private Map<String, Object> replayDataMap;

    public SessionReplaySender(OfflineSessionReplayPayload offlineSessionReplayPayload, AgentConfiguration agentConfiguration, HarvestConfiguration harvestConfiguration) {
        super(new Payload(offlineSessionReplayPayload.getBody()), agentConfiguration);
        this.payload = new Payload(offlineSessionReplayPayload.getBody());
        this.harvestConfiguration = harvestConfiguration;
        this.replayDataMap = null;
        this.frozenAttributes = new LinkedHashMap(offlineSessionReplayPayload.getAttributes());
        this.frozenUrlTimestamp = offlineSessionReplayPayload.getUrlTimestamp();
        this.isFromOfflineStore = true;
        setPayload(this.payload.getBytes());
    }

    private String encodeValue(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            PayloadSender.log.error("Encoding error: " + e2.getMessage());
            return "";
        }
    }

    private HttpURLConnection getHttpURLConnection(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_POST);
        httpURLConnection.setRequestProperty(this.agentConfiguration.getAppTokenHeader(), this.agentConfiguration.getApplicationToken());
        httpURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, Constants.Network.ContentType.OCTET_STREAM);
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        return httpURLConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getConnection$0(StringBuilder sb, String str, String str2) {
        if (sb.length() > 0) {
            sb.append(Constants.SessionReplay.URL_ENCODED_AMPERSAND);
        }
        sb.append(encodeValue(str));
        sb.append(Constants.SessionReplay.URL_ENCODED_EQUALS);
        sb.append(encodeValue(str2));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.payload.PayloadSender, java.util.concurrent.Callable
    public PayloadSender call() throws Exception {
        if (shouldUploadOpportunistically()) {
            this.timer.tic();
            return super.call();
        }
        PayloadSender.log.warn("Session Replay: endpoint is not reachable. Will try later...");
        return this;
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    public URI getCollectorURI() {
        return URI.create(getProtocol() + this.agentConfiguration.getCollectorHost() + "/mobile/blobs?");
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    public HttpURLConnection getConnection() throws IOException {
        Map map;
        long jCurrentTimeMillis;
        if (this.isFromOfflineStore) {
            map = this.frozenAttributes;
            if (map == null) {
                map = new HashMap();
            }
            jCurrentTimeMillis = this.frozenUrlTimestamp;
        } else {
            AnalyticsControllerImpl analyticsControllerImpl = AnalyticsControllerImpl.getInstance();
            HashMap map2 = new HashMap();
            map2.put(Constants.SessionReplay.ENTITY_GUID, AgentConfiguration.getInstance().getEntityGuid());
            map2.put(Constants.SessionReplay.IS_FIRST_CHUNK, String.valueOf(this.replayDataMap.get(Constants.SessionReplay.IS_FIRST_CHUNK)));
            map2.put(Constants.SessionReplay.RRWEB_VERSION, Constants.SessionReplay.RRWEB_VERSION_VALUE);
            map2.put(Constants.SessionReplay.DECOMPRESSED_BYTES, String.valueOf(this.replayDataMap.get(Constants.SessionReplay.DECOMPRESSED_BYTES)));
            map2.put(Constants.SessionReplay.PAYLOAD_TYPE, Constants.SessionReplay.PAYLOAD_TYPE_STANDARD);
            map2.put(Constants.SessionReplay.REPLAY_FIRST_TIMESTAMP, String.valueOf(this.replayDataMap.get(Constants.SessionReplay.FIRST_TIMESTAMP)));
            map2.put(Constants.SessionReplay.REPLAY_LAST_TIMESTAMP, String.valueOf(this.replayDataMap.get(Constants.SessionReplay.LAST_TIMESTAMP)));
            map2.put(Constants.SessionReplay.CONTENT_ENCODING, "gzip");
            map2.put("appVersion", Agent.getApplicationInformation().getAppVersion());
            map2.put(Constants.INSTRUMENTATION_PROVIDER, Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE);
            map2.put(Constants.INSTRUMENTATION_NAME, AgentConfiguration.getInstance().getApplicationFramework().equals(ApplicationFramework.Native) ? Constants.INSTRUMENTATION_ANDROID_NAME : AgentConfiguration.getInstance().getApplicationFramework().name());
            map2.put(Constants.INSTRUMENTATION_VERSION, AgentConfiguration.getInstance().getApplicationFrameworkVersion());
            map2.put(Constants.INSTRUMENTATION_COLLECTOR_NAME, Constants.INSTRUMENTATION_ANDROID_NAME);
            for (AnalyticsAttribute analyticsAttribute : analyticsControllerImpl.getSessionAttributes()) {
                map2.put(analyticsAttribute.getName(), analyticsAttribute.asJsonElement().getAsString());
            }
            map2.put(Constants.SessionReplay.HAS_META, String.valueOf(this.replayDataMap.get(Constants.SessionReplay.HAS_META)));
            if (this.replayDataMap.get("sessionId") != null) {
                map2.put("sessionId", String.valueOf(this.replayDataMap.get("sessionId")));
            }
            map = map2;
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        final StringBuilder sb = new StringBuilder();
        try {
            map.forEach(new BiConsumer() { // from class: com.newrelic.agent.android.sessionReplay.f
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.f24928a.lambda$getConnection$0(sb, (String) obj, (String) obj2);
                }
            });
        } catch (Exception e2) {
            PayloadSender.log.error("Error encoding attributes: " + e2.getMessage());
        }
        return getHttpURLConnection(String.valueOf(getCollectorURI()) + "type=SessionReplay&app_id=" + this.harvestConfiguration.getApplication_id() + "&protocol_version=0&timestamp=" + jCurrentTimeMillis + "&attributes=" + String.valueOf(sb));
    }

    public boolean isFromOfflineStore() {
        return this.isFromOfflineStore;
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    public boolean isSuccessfulResponse() {
        int i2 = this.responseCode;
        return i2 == 200 || i2 == 202;
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    public void onFailedUpload(String str) {
        PayloadSender.log.error(str);
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_FAILED_UPLOAD);
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    public void onRequestResponse(HttpURLConnection httpURLConnection) throws IOException {
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode == 200 || responseCode == 202) {
            StatsEngine.get().sampleTimeMs(MetricNames.SUPPORTABILITY_SESSION_REPLAY_UPLOAD_TIME, this.timer.duration());
            int payloadSize = getPayloadSize();
            StatsEngine statsEngine = StatsEngine.SUPPORTABILITY;
            statsEngine.sample(MetricNames.SUPPORTABILITY_SESSION_REPLAY_COMPRESSED, payloadSize);
            Map<String, Object> map = this.replayDataMap;
            if (map != null && (map.get(Constants.SessionReplay.DECOMPRESSED_BYTES) instanceof Integer)) {
                statsEngine.sample(MetricNames.SUPPORTABILITY_SESSION_REPLAY_UNCOMPRESSED, ((Integer) this.replayDataMap.get(Constants.SessionReplay.DECOMPRESSED_BYTES)).intValue());
            }
            PayloadSender.log.info("Session Replay Blob: [" + payloadSize + "] bytes successfully submitted.");
        } else if (responseCode == 403) {
            onFailedUpload(androidx.compose.ui.unit.a.j(responseCode, "The data payload [", this.payload.getUuid(), "] was rejected and will be deleted - Response code [", "]"));
            StatsEngine.get().sampleTimeMs(MetricNames.SUPPORTABILITY_SESSION_REPLAY_FAILED_UPLOAD, this.timer.duration());
        } else if (responseCode == 408) {
            onFailedUpload(androidx.compose.ui.unit.a.j(responseCode, "The request to submit the payload [", this.payload.getUuid(), "] has timed out (will try again later) - Response code [", "]"));
            StatsEngine.get().sampleTimeMs(MetricNames.SUPPORTABILITY_SESSION_REPLAY_UPLOAD_TIMEOUT, this.timer.duration());
        } else if (responseCode == 414) {
            onFailedUpload(androidx.compose.ui.unit.a.j(responseCode, "The request URL to submit the payload [", this.payload.getUuid(), "] is to large (will try again later) - Response code [", "]"));
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_URL_SIZE_LIMIT_EXCEEDED);
        } else if (responseCode == 429) {
            onFailedUpload(androidx.compose.ui.unit.a.j(responseCode, "The request to submit the payload [", this.payload.getUuid(), "] was throttled (will try again later) - Response code [", "]"));
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_UPLOAD_THROTTLED);
        } else if (responseCode != 500) {
            onFailedUpload(androidx.compose.ui.unit.a.j(responseCode, "Something went wrong while submitting the payload [", this.payload.getUuid(), "] - (will try again later) - Response code [", "]"));
        } else {
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_UPLOAD_REJECTED);
            onFailedUpload("Session Replay Blob upload requests have been throttled (will try again later) - Response code [" + responseCode + "]");
        }
        AgentLog agentLog = PayloadSender.log;
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.timer.toc(), "Payload [", this.payload.getUuid(), "] delivery took ");
        sbO.append("ms");
        agentLog.debug(sbO.toString());
    }

    public SessionReplaySender(Payload payload, AgentConfiguration agentConfiguration, HarvestConfiguration harvestConfiguration, Map<String, Object> map) throws IOException {
        super(payload, agentConfiguration);
        this.payload = payload;
        this.harvestConfiguration = harvestConfiguration;
        this.replayDataMap = map;
        this.frozenAttributes = null;
        this.frozenUrlTimestamp = 0L;
        this.isFromOfflineStore = false;
        setPayload(payload.getBytes());
    }

    public SessionReplaySender(byte[] bArr, AgentConfiguration agentConfiguration) {
        super(bArr, agentConfiguration);
        this.frozenAttributes = null;
        this.frozenUrlTimestamp = 0L;
        this.isFromOfflineStore = false;
    }
}
