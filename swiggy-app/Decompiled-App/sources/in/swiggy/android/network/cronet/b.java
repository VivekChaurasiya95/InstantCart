package in.swiggy.android.network.cronet;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import org.chromium.net.CronetException;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends RequestFinishedInfo.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f60200a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Executor executor, in.swiggy.android.analytics.newrelic.b bVar) {
        super(executor);
        bVar.getClass();
        this.f60200a = bVar;
    }

    public static long a(Date date, Date date2) {
        if (date == null || date2 == null) {
            return 0L;
        }
        return date2.getTime() - date.getTime();
    }

    public static String b(String str, Map map) {
        List list = (List) map.get(str);
        return list != null ? CollectionsKt.b0(list, ", ", null, null, null, 62) : "";
    }

    @Override // org.chromium.net.RequestFinishedInfo.Listener
    public final void onRequestFinished(RequestFinishedInfo requestFinishedInfo) {
        Map<String, List<String>> mapC;
        long j2;
        String str;
        String message;
        String negotiatedProtocol;
        String proxyServer;
        if (requestFinishedInfo == null) {
            return;
        }
        String url = requestFinishedInfo.getUrl();
        if (url == null) {
            url = "";
        }
        UrlResponseInfo responseInfo = requestFinishedInfo.getResponseInfo();
        int httpStatusCode = responseInfo != null ? responseInfo.getHttpStatusCode() : 0;
        Long totalTimeMs = requestFinishedInfo.getMetrics().getTotalTimeMs();
        long jLongValue = totalTimeMs != null ? totalTimeMs.longValue() : 0L;
        long jA = a(requestFinishedInfo.getMetrics().getDnsStart(), requestFinishedInfo.getMetrics().getDnsEnd());
        long jA2 = a(requestFinishedInfo.getMetrics().getSslStart(), requestFinishedInfo.getMetrics().getSslEnd());
        long jA3 = a(requestFinishedInfo.getMetrics().getConnectStart(), requestFinishedInfo.getMetrics().getConnectEnd());
        Date requestStart = requestFinishedInfo.getMetrics().getRequestStart();
        long time = requestStart != null ? requestStart.getTime() : 0L;
        Date requestEnd = requestFinishedInfo.getMetrics().getRequestEnd();
        long time2 = requestEnd != null ? requestEnd.getTime() : 0L;
        UrlResponseInfo responseInfo2 = requestFinishedInfo.getResponseInfo();
        if (responseInfo2 == null || (mapC = responseInfo2.getAllHeaders()) == null) {
            mapC = p0.c();
        }
        String strB = b(in.swiggy.android.tejas.network.retrofit.listeners.b.HEADER_KONG_UPSTREAM_LATENCY, mapC);
        String strB2 = b(in.swiggy.android.tejas.network.retrofit.listeners.b.HEADER_KONG_PROXY_LATENCY, mapC);
        String strB3 = b(in.swiggy.android.tejas.network.retrofit.listeners.b.HEADER_AMAZON_TRACE_ID, mapC);
        Long ttfbMs = requestFinishedInfo.getMetrics().getTtfbMs();
        long jLongValue2 = ttfbMs != null ? ttfbMs.longValue() : 0L;
        int finishedReason = requestFinishedInfo.getFinishedReason();
        UrlResponseInfo responseInfo3 = requestFinishedInfo.getResponseInfo();
        String str2 = (responseInfo3 == null || (proxyServer = responseInfo3.getProxyServer()) == null) ? "" : proxyServer;
        UrlResponseInfo responseInfo4 = requestFinishedInfo.getResponseInfo();
        String str3 = (responseInfo4 == null || (negotiatedProtocol = responseInfo4.getNegotiatedProtocol()) == null) ? "" : negotiatedProtocol;
        CronetException exception = requestFinishedInfo.getException();
        if (exception == null || (message = exception.getMessage()) == null) {
            j2 = jLongValue;
            str = "";
        } else {
            long j3 = jLongValue;
            str = message;
            j2 = j3;
        }
        Long sentByteCount = requestFinishedInfo.getMetrics().getSentByteCount();
        long jLongValue3 = sentByteCount != null ? sentByteCount.longValue() : 0L;
        Long receivedByteCount = requestFinishedInfo.getMetrics().getReceivedByteCount();
        this.f60200a.a("request_perf_cronet", p0.i(new Pair(PaymentConstants.URL, url), new Pair("status_code", Integer.valueOf(httpStatusCode)), new Pair("start_timestamp", Long.valueOf(time)), new Pair("end_timestamp", Long.valueOf(time2)), new Pair("total_duration", Long.valueOf(j2)), new Pair("dns_duration", Long.valueOf(jA)), new Pair("tls_duration", Long.valueOf(jA2)), new Pair("connection_duration", Long.valueOf(jA3)), new Pair("header_kong_upstream_latency", strB), new Pair("header_kong_proxy_latency", strB2), new Pair("header_amazon_trace_id", strB3), new Pair("ttfb", Long.valueOf(jLongValue2)), new Pair(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, Integer.valueOf(finishedReason)), new Pair("proxy", str2), new Pair("protocol", str3), new Pair("sent_bytes", Long.valueOf(jLongValue3)), new Pair("received_bytes", Long.valueOf(receivedByteCount != null ? receivedByteCount.longValue() : 0L)), new Pair("sent_duration", Long.valueOf(a(requestFinishedInfo.getMetrics().getSendingStart(), requestFinishedInfo.getMetrics().getSendingEnd()))), new Pair("received_duration", Long.valueOf(a(requestFinishedInfo.getMetrics().getResponseStart(), requestFinishedInfo.getMetrics().getRequestEnd()))), new Pair("error_message", str)));
    }
}
