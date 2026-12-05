package com.newrelic.agent.android.instrumentation;

import androidx.camera.camera2.internal.l;
import com.airbnb.lottie.compose.a;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.common.TransactionData;
import com.newrelic.agent.android.distributedtracing.TraceContext;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.newrelic.agent.android.util.Util;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TransactionState {
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private String appData;
    private String contentType;
    private String httpMethod;
    private TraceContext trace;
    private TransactionData transactionData;
    private String url;
    private int statusCode = 0;
    private int errorCode = 0;
    private long bytesSent = 0;
    private long bytesReceived = 0;
    private long endTime = 0;
    private String carrier = "unknown";
    private String wanType = "unknown";
    private State state = State.READY;
    private long startTime = System.currentTimeMillis();
    private Map<String, String> params = new HashMap();

    public enum State {
        READY,
        SENT,
        COMPLETE
    }

    public TransactionState() {
        if (FeatureFlag.featureEnabled(FeatureFlag.DefaultInteractions)) {
            TraceMachine.enterNetworkSegment("External/unknownhost");
        }
    }

    public static boolean isRequestError(int i2) {
        return ((long) i2) >= 400;
    }

    public TransactionData end() {
        if (!isComplete()) {
            this.state = State.COMPLETE;
            this.endTime = System.currentTimeMillis();
            TraceMachine.exitMethod();
        }
        return toTransactionData();
    }

    public long getBytesReceived() {
        return this.bytesReceived;
    }

    public long getBytesSent() {
        return this.bytesSent;
    }

    public String getContentType() {
        return this.contentType;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getHttpMethod() {
        return this.httpMethod;
    }

    public Map<String, String> getParams() {
        return this.params;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public TraceContext getTrace() {
        return this.trace;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isComplete() {
        return this.state == State.COMPLETE;
    }

    public boolean isErrorOrFailure() {
        return isRequestError() || isRequestFailure();
    }

    public boolean isRequestFailure() {
        return isRequestFailure(this.errorCode);
    }

    public boolean isSent() {
        State state = this.state;
        return state == State.SENT || state == State.COMPLETE;
    }

    public void setAppData(String str) {
        if (isComplete()) {
            a.y("setAppData(...) called on TransactionState in ", this.state.toString(), " state", log);
        } else {
            this.appData = str;
            TraceMachine.setCurrentTraceParam("encoded_app_data", str);
        }
    }

    public void setBytesReceived(long j2) {
        if (isComplete()) {
            a.y("setBytesReceived(...) called on TransactionState in ", this.state.toString(), " state", log);
        } else {
            this.bytesReceived = j2;
            TraceMachine.setCurrentTraceParam("bytes_received", Long.valueOf(j2));
        }
    }

    public void setBytesSent(long j2) {
        if (isComplete()) {
            a.y("setBytesSent(...) called on TransactionState in ", this.state.toString(), " state", log);
        } else {
            this.bytesSent = j2;
            TraceMachine.setCurrentTraceParam("bytes_sent", Long.valueOf(j2));
        }
    }

    public void setCarrier(String str) {
        if (isSent()) {
            a.y("setCarrier(...) called on TransactionState in ", this.state.toString(), " state", log);
        } else {
            this.carrier = str;
            TraceMachine.setCurrentTraceParam(AnalyticsAttribute.CARRIER_ATTRIBUTE, str);
        }
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public void setErrorCode(int i2) {
        if (!isComplete()) {
            this.errorCode = i2;
            TraceMachine.setCurrentTraceParam("error_code", Integer.valueOf(i2));
            return;
        }
        TransactionData transactionData = this.transactionData;
        if (transactionData != null) {
            transactionData.setErrorCode(i2);
        }
        a.y("setErrorCode(...) called on TransactionState in ", this.state.toString(), " state", log);
    }

    public void setHttpMethod(String str) {
        if (isSent()) {
            a.y("setHttpMethod(...) called on TransactionState in ", this.state.toString(), " state", log);
        } else {
            this.httpMethod = str;
            TraceMachine.setCurrentTraceParam("http_method", str);
        }
    }

    public void setParams(Map<String, String> map) {
        this.params = map;
    }

    public State setState(State state) {
        this.state = state;
        return state;
    }

    public void setStatusCode(int i2) {
        if (isComplete()) {
            a.y("setStatusCode(...) called on TransactionState in ", this.state.toString(), " state", log);
        } else {
            this.statusCode = i2;
            TraceMachine.setCurrentTraceParam("status_code", Integer.valueOf(i2));
        }
    }

    public void setTrace(TraceContext traceContext) {
        if (!isSent()) {
            this.trace = traceContext;
        } else {
            a.y("setCatPayload(...) called on TransactionState in ", this.state.toString(), " state", log);
        }
    }

    public void setUrl(String str) {
        String strSanitizeUrl = Util.sanitizeUrl(str);
        if (strSanitizeUrl == null) {
            return;
        }
        if (isSent()) {
            a.y("setUrl(...) called on TransactionState in ", this.state.toString(), " state", log);
            return;
        }
        this.url = strSanitizeUrl;
        try {
            if (FeatureFlag.featureEnabled(FeatureFlag.DefaultInteractions)) {
                TraceMachine.setCurrentDisplayName("External/" + new URL(strSanitizeUrl).getHost());
            }
        } catch (MalformedURLException unused) {
            log.error("unable to parse host name from ".concat(strSanitizeUrl));
        }
        if (FeatureFlag.featureEnabled(FeatureFlag.DefaultInteractions)) {
            TraceMachine.setCurrentTraceParam("uri", strSanitizeUrl);
        }
    }

    public void setWanType(String str) {
        if (isSent()) {
            a.y("setWanType(...) called on TransactionState in ", this.state.toString(), " state", log);
        } else {
            this.wanType = str;
            TraceMachine.setCurrentTraceParam("wan_type", str);
        }
    }

    public String toString() {
        String str = this.url;
        String str2 = this.httpMethod;
        int i2 = this.statusCode;
        int i3 = this.errorCode;
        long j2 = this.bytesSent;
        long j3 = this.bytesReceived;
        long j4 = this.startTime;
        long j5 = this.endTime;
        String str3 = this.appData;
        String str4 = this.carrier;
        String str5 = this.wanType;
        String strValueOf = String.valueOf(this.state);
        String str6 = this.contentType;
        String strValueOf2 = String.valueOf(this.transactionData);
        StringBuilder sbW = w.w("TransactionState{url='", str, "', httpMethod='", str2, "', statusCode=");
        l.B(i2, i3, ", errorCode=", ", bytesSent=", sbW);
        sbW.append(j2);
        l.C(j3, ", bytesReceived=", ", startTime=", sbW);
        sbW.append(j4);
        l.C(j5, ", endTime=", ", appData='", sbW);
        androidx.compose.ui.unit.a.z(sbW, str3, "', carrier='", str4, "', wanType='");
        androidx.compose.ui.unit.a.z(sbW, str5, "', state=", strValueOf, ", contentType='");
        return l.w(sbW, str6, "', transactionData=", strValueOf2, "}");
    }

    public TransactionData toTransactionData() {
        float f2;
        if (!isComplete()) {
            log.debug("toTransactionData() called on incomplete TransactionState");
        }
        if (this.url == null) {
            log.error("Attempted to convert a TransactionState instance with no URL into a TransactionData");
            return null;
        }
        long j2 = this.endTime;
        long j3 = this.startTime;
        float f3 = (j2 - j3) / 1000.0f;
        if (f3 < b.DEFAULT_ASPECT_RATIO) {
            AgentLog agentLog = log;
            StringBuilder sbS = w.s(j3, "Invalid response duration detected: start[", "] end[");
            sbS.append(j2);
            sbS.append("]");
            agentLog.error(sbS.toString());
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_RESPONSE_TIME_INVALID_DURATION);
            f2 = 0.0f;
        } else {
            f2 = f3;
        }
        if (this.transactionData == null) {
            this.transactionData = new TransactionData(this.url, this.httpMethod, this.carrier, f2, this.statusCode, this.errorCode, this.bytesSent, this.bytesReceived, this.appData, this.wanType, this.trace, "", this.params, null);
        }
        return this.transactionData;
    }

    public boolean isRequestError() {
        return isRequestError(this.statusCode);
    }

    public static boolean isRequestFailure(int i2) {
        return i2 != 0;
    }
}
