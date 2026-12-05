package com.newrelic.agent.android.api.common;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.distributedtracing.TraceContext;
import defpackage.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TransactionData {
    private final String appData;
    private final long bytesReceived;
    private final long bytesSent;
    private final String carrier;
    private int errorCode;
    private final Object errorCodeLock;
    private final String httpMethod;
    private Map<String, String> params;
    private String responseBody;
    private final int statusCode;
    private final float time;
    private final long timestamp;
    private Map<String, Object> traceAttributes;
    private final TraceContext traceContext;
    private final String url;
    private final String wanType;

    public TransactionData(String str, String str2, String str3, float f2, int i2, int i3, long j2, long j3, String str4, String str5, TraceContext traceContext, Map<String, Object> map) {
        this.errorCodeLock = new Object();
        int iIndexOf = str.indexOf(63);
        if (iIndexOf < 0 && (iIndexOf = str.indexOf(59)) < 0) {
            iIndexOf = str.length();
        }
        this.url = str.substring(0, iIndexOf);
        this.httpMethod = str2;
        this.carrier = str3;
        this.time = f2;
        this.statusCode = i2;
        this.errorCode = i3;
        this.bytesSent = j2;
        this.bytesReceived = j3;
        this.appData = str4;
        this.wanType = str5;
        this.timestamp = System.currentTimeMillis();
        this.responseBody = null;
        this.params = new HashMap();
        this.traceContext = traceContext;
        this.traceAttributes = map;
    }

    public List<Object> asList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.url);
        arrayList.add(this.carrier);
        arrayList.add(Float.valueOf(this.time));
        arrayList.add(Integer.valueOf(this.statusCode));
        arrayList.add(Integer.valueOf(this.errorCode));
        arrayList.add(Long.valueOf(this.bytesSent));
        arrayList.add(Long.valueOf(this.bytesReceived));
        arrayList.add(this.appData);
        return arrayList;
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

    public String getCarrier() {
        return this.carrier;
    }

    public int getErrorCode() {
        int i2;
        synchronized (this.errorCodeLock) {
            i2 = this.errorCode;
        }
        return i2;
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

    public float getTime() {
        return this.time;
    }

    public long getTimestamp() {
        return this.timestamp;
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

    public String getWanType() {
        return this.wanType;
    }

    public void setErrorCode(int i2) {
        synchronized (this.errorCodeLock) {
            this.errorCode = i2;
        }
    }

    public void setParams(Map<String, String> map) {
        this.params = map;
    }

    public void setResponseBody(String str) {
        if (FeatureFlag.featureEnabled(FeatureFlag.HttpResponseBodyCapture)) {
            if (str == null || str.isEmpty()) {
                this.responseBody = null;
            } else {
                this.responseBody = str;
            }
        }
    }

    public void setTraceAttributes(Map<String, Object> map) {
        this.traceAttributes = map;
    }

    public String toString() {
        long j2 = this.timestamp;
        String str = this.url;
        String str2 = this.httpMethod;
        String str3 = this.carrier;
        float f2 = this.time;
        int i2 = this.statusCode;
        int i3 = this.errorCode;
        String strValueOf = String.valueOf(this.errorCodeLock);
        long j3 = this.bytesSent;
        long j4 = this.bytesReceived;
        String str4 = this.appData;
        String str5 = this.wanType;
        StringBuilder sb = new StringBuilder("TransactionData{timestamp=");
        sb.append(j2);
        sb.append(", url='");
        sb.append(str);
        a.z(sb, "', httpMethod='", str2, "', carrier='", str3);
        sb.append("', time=");
        sb.append(f2);
        sb.append(", statusCode=");
        sb.append(i2);
        sb.append(", errorCode=");
        sb.append(i3);
        sb.append(", errorCodeLock=");
        sb.append(strValueOf);
        l.C(j3, ", bytesSent=", ", bytesReceived=", sb);
        sb.append(j4);
        sb.append(", appData='");
        sb.append(str4);
        return w.p(sb, "', wanType='", str5, "'}");
    }

    public TransactionData(String str, String str2, String str3, float f2, int i2, int i3, long j2, long j3, String str4, String str5, TraceContext traceContext, String str6, Map<String, String> map, Map<String, Object> map2) {
        this(str, str2, str3, f2, i2, i3, j2, j3, str4, str5, traceContext, map2);
        this.responseBody = str6;
        this.params = map;
    }
}
