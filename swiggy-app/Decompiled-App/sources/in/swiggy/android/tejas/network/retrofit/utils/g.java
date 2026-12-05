package in.swiggy.android.tejas.network.retrofit.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    private long _connectStartTime;
    private long _dispatcherQueueStartTime;
    private long _dnsStartTime;
    private final List<a> _eventLogs;
    private long _tlsStartTime;
    private long bytesReceived;
    private long bytesSent;
    private final long callSequence;
    private long connectDuration;
    private int connectFailedCount;
    private long connectionDuration;
    private long dispatcherQueueDuration;
    private int dispatcherQueueSizeAtEnd;
    private int dispatcherQueueSizeAtStart;
    private long dnsDuration;
    private long endTimeStamp;

    @NotNull
    private String errorType;

    @NotNull
    private String foodSelectedPathwaysTab;

    @NotNull
    private String headerAmazonTraceId;

    @NotNull
    private String headerKongProxyLatency;

    @NotNull
    private String headerKongUpstreamLatency;
    private boolean isTerminated;

    @NotNull
    private String protocol;

    @NotNull
    private String requestContentEncoding;
    private int requestFailedCount;

    @NotNull
    private String requestMethod;

    @NotNull
    private String responseContentEncoding;
    private int responseFailedCount;
    private final long startTimeStamp;

    @NotNull
    private String statusCode;
    private long tlsDuration;
    private long totalDuration;

    @NotNull
    private final String url;

    public g(long j2, String str) {
        str.getClass();
        this.callSequence = j2;
        this.url = str;
        this._eventLogs = Collections.synchronizedList(new ArrayList());
        this.startTimeStamp = System.currentTimeMillis();
        this.headerKongProxyLatency = "";
        this.headerKongUpstreamLatency = "";
        this.headerAmazonTraceId = "";
        this.statusCode = "";
        this.protocol = "";
        this.requestContentEncoding = "";
        this.responseContentEncoding = "";
        this.foodSelectedPathwaysTab = "";
        this.requestMethod = "";
        this.errorType = "";
    }

    public final String A() {
        return this.url;
    }

    public final void B(RequestEvents requestEvents, String str) {
        requestEvents.getClass();
        str.getClass();
        if (this.isTerminated) {
            return;
        }
        this._eventLogs.add(new a(requestEvents, System.currentTimeMillis() - this.startTimeStamp, str));
        switch (f.$EnumSwitchMapping$0[requestEvents.ordinal()]) {
            case 1:
            case 2:
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.endTimeStamp = jCurrentTimeMillis;
                this.totalDuration = jCurrentTimeMillis - this.startTimeStamp;
                this.isTerminated = true;
                break;
            case 3:
                this._dnsStartTime = System.currentTimeMillis();
                break;
            case 4:
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                this.dnsDuration = jCurrentTimeMillis2 - this._dnsStartTime;
                this._connectStartTime = jCurrentTimeMillis2;
                break;
            case 5:
                this._tlsStartTime = System.currentTimeMillis();
                break;
            case 6:
                this.tlsDuration = System.currentTimeMillis() - this._tlsStartTime;
                break;
            case 7:
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                long j2 = this._connectStartTime;
                if (j2 != 0) {
                    this.connectDuration = jCurrentTimeMillis3 - j2;
                }
                this.connectionDuration = jCurrentTimeMillis3 - this.startTimeStamp;
                break;
            case 8:
                this.connectFailedCount++;
                break;
            case 9:
                this.requestFailedCount++;
                break;
            case 10:
                this.responseFailedCount++;
                break;
            case 11:
                this._dispatcherQueueStartTime = System.currentTimeMillis();
                break;
            case 12:
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                long j3 = this._dispatcherQueueStartTime;
                if (j3 != 0) {
                    this.dispatcherQueueDuration = jCurrentTimeMillis4 - j3;
                }
                break;
        }
    }

    public final void D(long j2) {
        this.bytesReceived = j2;
    }

    public final void E(long j2) {
        this.bytesSent = j2;
    }

    public final void F(int i2) {
        this.dispatcherQueueSizeAtEnd = i2;
    }

    public final void G(int i2) {
        this.dispatcherQueueSizeAtStart = i2;
    }

    public final void H(String str) {
        this.errorType = str;
    }

    public final void I(String str) {
        this.foodSelectedPathwaysTab = str;
    }

    public final void J(String str) {
        this.headerAmazonTraceId = str;
    }

    public final void K(String str) {
        this.headerKongProxyLatency = str;
    }

    public final void L(String str) {
        this.headerKongUpstreamLatency = str;
    }

    public final void M(String str) {
        str.getClass();
        this.protocol = str;
    }

    public final void N(String str) {
        this.requestContentEncoding = str;
    }

    public final void O(String str) {
        str.getClass();
        this.requestMethod = str;
    }

    public final void P(String str) {
        this.responseContentEncoding = str;
    }

    public final void Q(String str) {
        str.getClass();
        this.statusCode = str;
    }

    public final long a() {
        return this.bytesReceived;
    }

    public final long b() {
        return this.bytesSent;
    }

    public final long c() {
        return this.callSequence;
    }

    public final long d() {
        return this.connectDuration;
    }

    public final int e() {
        return this.connectFailedCount;
    }

    public final long f() {
        return this.connectionDuration;
    }

    public final long g() {
        return this.dispatcherQueueDuration;
    }

    public final int h() {
        return this.dispatcherQueueSizeAtEnd;
    }

    public final int i() {
        return this.dispatcherQueueSizeAtStart;
    }

    public final long j() {
        return this.dnsDuration;
    }

    public final long k() {
        return this.endTimeStamp;
    }

    public final String l() {
        String strB0;
        List<a> list = this._eventLogs;
        list.getClass();
        synchronized (list) {
            List<a> list2 = this._eventLogs;
            list2.getClass();
            strB0 = CollectionsKt.b0(list2, "\n", null, null, null, 62);
        }
        return strB0;
    }

    public final String m() {
        return this.foodSelectedPathwaysTab;
    }

    public final String n() {
        return this.headerAmazonTraceId;
    }

    public final String o() {
        return this.headerKongProxyLatency;
    }

    public final String p() {
        return this.headerKongUpstreamLatency;
    }

    public final String q() {
        return this.protocol;
    }

    public final String r() {
        return this.requestContentEncoding;
    }

    public final int s() {
        return this.requestFailedCount;
    }

    public final String t() {
        return this.requestMethod;
    }

    public final String u() {
        return this.responseContentEncoding;
    }

    public final int v() {
        return this.responseFailedCount;
    }

    public final long w() {
        return this.startTimeStamp;
    }

    public final String x() {
        return this.statusCode;
    }

    public final long y() {
        return this.tlsDuration;
    }

    public final long z() {
        return this.totalDuration;
    }
}
