package com.newrelic.agent.android.agentdata;

import androidx.compose.ui.unit.a;
import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.Payload;
import com.newrelic.agent.android.payload.PayloadController;
import com.newrelic.agent.android.payload.PayloadSender;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class AgentDataSender extends PayloadSender {
    public AgentDataSender(byte[] bArr, AgentConfiguration agentConfiguration) {
        super(bArr, agentConfiguration);
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    public HttpURLConnection getConnection() throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(w.m(getProtocol(), this.agentConfiguration.getHexCollectorHost(), this.agentConfiguration.getHexCollectorPath())).openConnection();
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_POST);
        httpURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, Constants.Network.ContentType.OCTET_STREAM);
        httpURLConnection.setRequestProperty(this.agentConfiguration.getAppTokenHeader(), this.agentConfiguration.getApplicationToken());
        httpURLConnection.setRequestProperty(this.agentConfiguration.getDeviceOsNameHeader(), Agent.getDeviceInformation().getOsName());
        httpURLConnection.setRequestProperty(this.agentConfiguration.getAppVersionHeader(), Agent.getApplicationInformation().getAppVersion());
        httpURLConnection.setConnectTimeout(this.agentConfiguration.getHexCollectorTimeout());
        httpURLConnection.setReadTimeout(this.agentConfiguration.getHexCollectorTimeout());
        return httpURLConnection;
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    public void onFailedUpload(String str) {
        PayloadSender.log.error(str);
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_HEX_FAILED_UPLOAD);
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    public void onRequestResponse(HttpURLConnection httpURLConnection) throws IOException {
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode == 200 || responseCode == 202) {
            StatsEngine.get().sampleTimeMs(MetricNames.SUPPORTABILITY_HEX_UPLOAD_TIME, this.timer.peek());
        } else if (responseCode == 400 || responseCode == 403) {
            onFailedUpload(a.j(responseCode, "The data payload [", this.payload.getUuid(), "] was rejected and will be deleted - Response code [", "]"));
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_PAYLOAD_REJECTED_DEVICE_OFFLINE);
        } else if (responseCode == 408) {
            onFailedUpload(a.j(responseCode, "The request to submit the payload [", this.payload.getUuid(), "] has timed out (will try again later) - Response code [", "]"));
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_HEX_UPLOAD_TIMEOUT);
        } else if (responseCode != 429) {
            Payload payload = this.payload;
            if (responseCode != 500) {
                onFailedUpload(a.j(responseCode, "Something went wrong while submitting the payload [", payload.getUuid(), "] - (will try again later) - Response code [", "]"));
            } else {
                onFailedUpload(a.j(responseCode, "The data payload [", payload.getUuid(), "] was rejected and will be deleted - Response code [", "]"));
                StatsEngine.get().sampleTimeMs(MetricNames.SUPPORTABILITY_HEX_FAILED_UPLOAD, this.timer.peek());
            }
        } else {
            onFailedUpload(a.j(responseCode, "The request to submit the payload [", this.payload.getUuid(), "] was throttled (will try again later) - Response code [", "]"));
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_HEX_UPLOAD_THROTTLED);
        }
        AgentLog agentLog = PayloadSender.log;
        StringBuilder sbO = a.o(this.timer.toc(), "Payload [", this.payload.getUuid(), "] delivery took ");
        sbO.append("ms");
        agentLog.debug(sbO.toString());
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    public boolean shouldUploadOpportunistically() {
        return PayloadController.shouldUploadOpportunistically();
    }

    public AgentDataSender(Payload payload, AgentConfiguration agentConfiguration) {
        super(payload, agentConfiguration);
    }
}
