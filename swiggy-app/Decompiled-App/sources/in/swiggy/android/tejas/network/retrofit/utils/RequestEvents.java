package in.swiggy.android.tejas.network.retrofit.utils;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/network/retrofit/utils/RequestEvents;", "", "stringName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringName", "()Ljava/lang/String;", "CacheConditionalHit", "CacheHit", "CacheMiss", "CallEnd", "CallFailed", "CallStart", "Canceled", "ConnectEnd", "ConnectFailed", "ConnectStart", "ConnectionAcquired", "ConnectionReleased", "DnsEnd", "DnsStart", "ProxySelectEnd", "ProxySelectStart", "RequestBodyEnd", "RequestBodyStart", "RequestFailed", "RequestHeadersEnd", "RequestHeadersStart", "ResponseBodyEnd", "ResponseBodyStart", "ResponseFailed", "ResponseHeadersEnd", "ResponseHeadersStart", "SatisfactionFailure", "SecureConnectEnd", "SecureConnectStart", "DispatcherQueueStart", "DispatcherQueueEnd", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum RequestEvents {
    CacheConditionalHit("cacheConditionalHit"),
    CacheHit("cacheHit"),
    CacheMiss("cacheMiss"),
    CallEnd("callEnd"),
    CallFailed("callFailed"),
    CallStart("callStart"),
    Canceled("canceled"),
    ConnectEnd("connectEnd"),
    ConnectFailed("connectFailed"),
    ConnectStart("connectStart"),
    ConnectionAcquired("connectionAcquired"),
    ConnectionReleased("connectionReleased"),
    DnsEnd("dnsEnd"),
    DnsStart("dnsStart"),
    ProxySelectEnd("proxySelectEnd"),
    ProxySelectStart("proxySelectStart"),
    RequestBodyEnd("requestBodyEnd"),
    RequestBodyStart("requestBodyStart"),
    RequestFailed("requestFailed"),
    RequestHeadersEnd("requestHeadersEnd"),
    RequestHeadersStart("requestHeadersStart"),
    ResponseBodyEnd("responseBodyEnd"),
    ResponseBodyStart("responseBodyStart"),
    ResponseFailed("responseFailed"),
    ResponseHeadersEnd("responseHeadersEnd"),
    ResponseHeadersStart("responseHeadersStart"),
    SatisfactionFailure("satisfactionFailure"),
    SecureConnectEnd("secureConnectEnd"),
    SecureConnectStart("secureConnectStart"),
    DispatcherQueueStart("dispatcherQueueStart"),
    DispatcherQueueEnd("dispatcherQueueEnd");

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final String stringName;

    RequestEvents(String str) {
        this.stringName = str;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getStringName() {
        return this.stringName;
    }
}
