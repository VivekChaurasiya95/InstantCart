package com.newrelic.agent.android.hybrid;

import androidx.compose.ui.unit.a;
import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.harvest.HarvestConfiguration;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.Payload;
import com.newrelic.agent.android.payload.PayloadSender;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class JSErrorDataSender extends PayloadSender {
    static final String JSERROR_COLLECTOR_PATH = "/mobile/errors?protocol_version=1&platform=";
    private final String appVersionOverride;

    public JSErrorDataSender(byte[] bArr, AgentConfiguration agentConfiguration, String str) {
        super(bArr, agentConfiguration);
        this.appVersionOverride = str;
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    public HttpURLConnection getConnection() throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(w.m(getProtocol(), this.agentConfiguration.getErrorCollectorHost(), getErrorCollectorPath())).openConnection();
        HarvestConfiguration harvestConfiguration = Harvest.getHarvestConfiguration();
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_POST);
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setReadTimeout(5000);
        httpURLConnection.setRequestProperty("Content-Encoding", "identity");
        httpURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, "application/json");
        httpURLConnection.setRequestProperty(Constants.Network.APPLICATION_LICENSE_HEADER, this.agentConfiguration.getApplicationToken());
        httpURLConnection.setRequestProperty(Constants.Network.ACCOUNT_ID_HEADER, harvestConfiguration.getAccount_id());
        httpURLConnection.setRequestProperty(Constants.Network.TRUSTED_ACCOUNT_ID_HEADER, harvestConfiguration.getTrusted_account_key());
        httpURLConnection.setRequestProperty(Constants.Network.ENTITY_GUID_HEADER, harvestConfiguration.getEntity_guid());
        httpURLConnection.setRequestProperty(Constants.Network.DEVICE_OS_NAME_HEADER, Agent.getDeviceInformation().getOsName());
        String str = this.appVersionOverride;
        httpURLConnection.setRequestProperty(Constants.Network.APP_VERSION_HEADER, (str == null || str.isEmpty()) ? Agent.getApplicationInformation().getAppVersion() : this.appVersionOverride);
        for (Map.Entry<String, String> entry : Harvest.getHarvestConfiguration().getRequest_headers_map().entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
        return httpURLConnection;
    }

    public String getErrorCollectorPath() {
        return w.k(JSERROR_COLLECTOR_PATH, this.agentConfiguration.getApplicationFramework().toString());
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    public void onFailedUpload(String str) {
        PayloadSender.log.error(str);
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_JSERROR_FAILED_UPLOAD);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0064  */
    @Override // com.newrelic.agent.android.payload.PayloadSender
    public void onRequestResponse(HttpURLConnection httpURLConnection) throws IOException {
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode == 200 || responseCode == 202) {
            StatsEngine.get().sampleTimeMs(MetricNames.SUPPORTABILITY_JSERROR_UPLOAD_TIME, this.timer.peek());
        } else if (responseCode == 403) {
            onFailedUpload(a.j(responseCode, "The data payload [", this.payload.getUuid(), "] was rejected and will be deleted - Response code [", "]"));
            StatsEngine.get().sampleTimeMs(MetricNames.SUPPORTABILITY_JSERROR_FAILED_UPLOAD, this.timer.peek());
        } else if (responseCode == 408) {
            onFailedUpload(a.j(responseCode, "The request to submit the payload [", this.payload.getUuid(), "] has timed out (will try again later) - Response code [", "]"));
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_JSERROR_UPLOAD_TIMEOUT);
        } else if (responseCode == 429) {
            onFailedUpload(a.j(responseCode, "The request to submit the payload [", this.payload.getUuid(), "] was throttled (will try again later) - Response code [", "]"));
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_JSERROR_UPLOAD_THROTTLED);
        } else if (responseCode != 500) {
            onFailedUpload(a.j(responseCode, "Something went wrong while submitting the payload [", this.payload.getUuid(), "] - (will try again later) - Response code [", "]"));
        } else {
            onFailedUpload(a.j(responseCode, "The data payload [", this.payload.getUuid(), "] was rejected and will be deleted - Response code [", "]"));
            StatsEngine.get().sampleTimeMs(MetricNames.SUPPORTABILITY_JSERROR_FAILED_UPLOAD, this.timer.peek());
        }
        AgentLog agentLog = PayloadSender.log;
        StringBuilder sbO = a.o(this.timer.toc(), "Payload [", this.payload.getUuid(), "] delivery took ");
        sbO.append("ms");
        agentLog.debug(sbO.toString());
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    public boolean shouldUploadOpportunistically() {
        return Agent.hasReachableNetworkConnection(null);
    }

    public JSErrorDataSender(byte[] bArr, AgentConfiguration agentConfiguration) {
        this(bArr, agentConfiguration, (String) null);
    }

    public JSErrorDataSender(Payload payload, AgentConfiguration agentConfiguration) {
        this(payload, agentConfiguration, (String) null);
    }

    public JSErrorDataSender(Payload payload, AgentConfiguration agentConfiguration, String str) {
        super(payload, agentConfiguration);
        this.appVersionOverride = str;
    }
}
