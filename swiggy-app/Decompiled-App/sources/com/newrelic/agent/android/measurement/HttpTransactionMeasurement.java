package com.newrelic.agent.android.measurement;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.newrelic.agent.android.api.common.TransactionData;
import com.newrelic.agent.android.distributedtracing.TraceContext;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.newrelic.agent.android.util.Util;
import defpackage.w;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class HttpTransactionMeasurement extends BaseMeasurement {
    private final String appData;
    private final long bytesReceived;
    private final long bytesSent;
    private final int errorCode;
    private final String httpMethod;
    private Map<String, String> params;
    private String responseBody;
    private final int statusCode;
    private final double totalTime;
    private Map<String, Object> traceAttributes;
    private TraceContext traceContext;
    private String url;

    public HttpTransactionMeasurement(TransactionData transactionData) {
        this(transactionData.getUrl(), transactionData.getHttpMethod(), transactionData.getStatusCode(), transactionData.getErrorCode(), transactionData.getTimestamp(), transactionData.getTime(), transactionData.getBytesSent(), transactionData.getBytesReceived(), transactionData.getAppData());
        this.responseBody = transactionData.getResponseBody();
        this.params = transactionData.getParams();
        this.traceContext = transactionData.getTraceContext();
        this.traceAttributes = transactionData.getTraceAttributes();
    }

    @Override // com.newrelic.agent.android.measurement.BaseMeasurement, com.newrelic.agent.android.measurement.Measurement
    public double asDouble() {
        return this.totalTime;
    }

    public String getAppData() {
        return this.appData;
    }

    public long getBytesReceived() {
        return this.bytesReceived;
    }

    public long getBytesSent() {
        return this.bytesSent;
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

    public String getResponseBody() {
        return this.responseBody;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public double getTotalTime() {
        return this.totalTime;
    }

    public Map<String, Object> getTraceAttributes() {
        return this.traceAttributes;
    }

    public TraceContext getTraceContext() {
        return this.traceContext;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    @Override // com.newrelic.agent.android.measurement.BaseMeasurement
    public String toString() {
        String str = this.url;
        String str2 = this.httpMethod;
        double d2 = this.totalTime;
        int i2 = this.statusCode;
        int i3 = this.errorCode;
        long j2 = this.bytesSent;
        long j3 = this.bytesReceived;
        String str3 = this.appData;
        String str4 = this.responseBody;
        String strValueOf = String.valueOf(this.params);
        StringBuilder sbW = w.w("HttpTransactionMeasurement{url='", str, "', httpMethod='", str2, "', totalTime=");
        sbW.append(d2);
        sbW.append(", statusCode=");
        sbW.append(i2);
        sbW.append(", errorCode=");
        sbW.append(i3);
        sbW.append(", bytesSent=");
        sbW.append(j2);
        l.C(j3, ", bytesReceived=", ", appData='", sbW);
        a.z(sbW, str3, "', responseBody='", str4, "', params='");
        return l.v(sbW, strValueOf, "'}");
    }

    public HttpTransactionMeasurement(String str, String str2, int i2, int i3, long j2, double d2, long j3, long j4, String str3, String str4) {
        this(str, str2, i2, i3, j2, d2, j3, j4, str3);
        this.responseBody = str4;
    }

    public HttpTransactionMeasurement(String str, String str2, int i2, int i3, long j2, double d2, long j3, long j4, String str3) {
        super(MeasurementType.Network);
        String strSanitizeUrl = Util.sanitizeUrl(str);
        setName(strSanitizeUrl);
        setScope(TraceMachine.getCurrentScope());
        setStartTime(j2);
        setEndTime(j2 + ((long) ((int) d2)));
        setExclusiveTime((int) (1000.0d * d2));
        this.url = strSanitizeUrl;
        this.httpMethod = str2;
        this.statusCode = i2;
        this.bytesSent = j3;
        this.bytesReceived = j4;
        this.totalTime = d2;
        this.appData = str3;
        this.errorCode = i3;
        this.responseBody = null;
        this.params = null;
        this.traceContext = null;
    }
}
