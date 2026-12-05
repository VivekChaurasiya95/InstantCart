package in.swiggy.android.tejas.network.retrofit.listeners;

import android.net.Uri;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.network.retrofit.utils.RequestEvents;
import in.swiggy.android.tejas.network.retrofit.utils.g;
import in.swiggy.android.tejas.utils.e;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.Dispatcher;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b extends EventListener {

    @NotNull
    public static final String HEADER_AMAZON_TRACE_ID = "x-amzn-trace-id";

    @NotNull
    public static final String HEADER_CONTENT_ENCODING = "Content-Encoding";

    @NotNull
    public static final String HEADER_FOOD_SELECTED_PATHWAYS_TAB = "selected_food_pathway_tab";

    @NotNull
    public static final String HEADER_KONG_PROXY_LATENCY = "x-kong-proxy-latency";

    @NotNull
    public static final String HEADER_KONG_UPSTREAM_LATENCY = "x-kong-upstream-latency";
    private static final int MAX_CALL_SEQUENCE_THRESHOLD = 5;

    @NotNull
    private final in.swiggy.android.tejas.network.retrofit.utils.b logger;

    @NotNull
    private final g metadata;

    @NotNull
    public static final a Companion = new a(0);
    private static final String TAG = b.class.getSimpleName();

    public b(g gVar, in.swiggy.android.tejas.network.retrofit.utils.b bVar) {
        bVar.getClass();
        this.metadata = gVar;
        this.logger = bVar;
    }

    @Override // okhttp3.EventListener
    public final void cacheConditionalHit(Call call, Response response) {
        call.getClass();
        response.getClass();
        this.metadata.B(RequestEvents.CacheConditionalHit, "");
    }

    @Override // okhttp3.EventListener
    public final void cacheHit(Call call, Response response) {
        call.getClass();
        response.getClass();
        this.metadata.B(RequestEvents.CacheHit, "");
    }

    @Override // okhttp3.EventListener
    public final void cacheMiss(Call call) {
        call.getClass();
        this.metadata.B(RequestEvents.CacheMiss, "");
    }

    @Override // okhttp3.EventListener
    public final void callEnd(Call call) {
        call.getClass();
        this.metadata.B(RequestEvents.CallEnd, "");
        ((in.swiggy.android.network.c) this.logger).b(this.metadata);
    }

    @Override // okhttp3.EventListener
    public final void callFailed(Call call, IOException iOException) {
        call.getClass();
        iOException.getClass();
        r rVarC = e.c(iOException);
        g gVar = this.metadata;
        String strB = rVarC.b();
        if (strB == null) {
            strB = "";
        }
        gVar.H(strB);
        this.metadata.B(RequestEvents.CallFailed, iOException.toString());
        ((in.swiggy.android.network.c) this.logger).b(this.metadata);
    }

    @Override // okhttp3.EventListener
    public final void callStart(Call call) {
        call.getClass();
        this.metadata.B(RequestEvents.CallStart, "");
    }

    @Override // okhttp3.EventListener
    public final void canceled(Call call) {
        call.getClass();
        this.metadata.B(RequestEvents.Canceled, "");
    }

    @Override // okhttp3.EventListener
    public final void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        call.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
        this.metadata.B(RequestEvents.ConnectEnd, String.valueOf(protocol));
    }

    @Override // okhttp3.EventListener
    public final void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        call.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
        iOException.getClass();
        w.i(TAG, "Connection failed for " + inetSocketAddress + " " + proxy + " " + protocol, iOException);
        this.metadata.B(RequestEvents.ConnectFailed, protocol + " " + iOException);
    }

    @Override // okhttp3.EventListener
    public final void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        call.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
        this.metadata.B(RequestEvents.ConnectStart, inetSocketAddress + " " + proxy);
    }

    @Override // okhttp3.EventListener
    public final void connectionAcquired(Call call, Connection connection) {
        boolean zE;
        call.getClass();
        connection.getClass();
        this.metadata.B(RequestEvents.ConnectionAcquired, connection.toString());
        if (this.metadata.c() > 5) {
            return;
        }
        String url = call.request().getUrl().getUrl();
        in.swiggy.android.tejas.network.retrofit.utils.e.INSTANCE.getClass();
        url.getClass();
        try {
            zE = Intrinsics.e(Uri.parse(url).getQueryParameter("preheat-705bcd6631704180b0fbc46acfe9afe8"), "true");
        } catch (Exception unused) {
            zE = false;
        }
        if (zE) {
            call.cancel();
        }
    }

    @Override // okhttp3.EventListener
    public final void connectionReleased(Call call, Connection connection) {
        call.getClass();
        connection.getClass();
        this.metadata.B(RequestEvents.ConnectionReleased, "");
    }

    @Override // okhttp3.EventListener
    public final void dispatcherQueueEnd(Call call, Dispatcher dispatcher) {
        call.getClass();
        dispatcher.getClass();
        int size = dispatcher.queuedCalls().size();
        this.metadata.F(size);
        this.metadata.B(RequestEvents.DispatcherQueueEnd, "queueSize=" + size);
    }

    @Override // okhttp3.EventListener
    public final void dispatcherQueueStart(Call call, Dispatcher dispatcher) {
        call.getClass();
        dispatcher.getClass();
        int size = dispatcher.queuedCalls().size();
        this.metadata.G(size);
        this.metadata.B(RequestEvents.DispatcherQueueStart, "queueSize=" + size);
    }

    @Override // okhttp3.EventListener
    public final void dnsEnd(Call call, String str, List list) {
        call.getClass();
        str.getClass();
        list.getClass();
        this.metadata.B(RequestEvents.DnsEnd, list.toString());
    }

    @Override // okhttp3.EventListener
    public final void dnsStart(Call call, String str) {
        call.getClass();
        str.getClass();
        this.metadata.B(RequestEvents.DnsStart, str);
    }

    @Override // okhttp3.EventListener
    public final void proxySelectEnd(Call call, HttpUrl httpUrl, List list) {
        call.getClass();
        httpUrl.getClass();
        list.getClass();
        this.metadata.B(RequestEvents.ProxySelectEnd, list.toString());
    }

    @Override // okhttp3.EventListener
    public final void proxySelectStart(Call call, HttpUrl httpUrl) {
        call.getClass();
        httpUrl.getClass();
        this.metadata.B(RequestEvents.ProxySelectStart, "");
    }

    @Override // okhttp3.EventListener
    public final void requestBodyEnd(Call call, long j2) {
        call.getClass();
        this.metadata.E(j2);
        this.metadata.B(RequestEvents.RequestBodyEnd, "byteCount=" + j2);
    }

    @Override // okhttp3.EventListener
    public final void requestBodyStart(Call call) {
        call.getClass();
        this.metadata.B(RequestEvents.RequestBodyStart, "");
    }

    @Override // okhttp3.EventListener
    public final void requestFailed(Call call, IOException iOException) {
        call.getClass();
        iOException.getClass();
        this.metadata.B(RequestEvents.RequestFailed, iOException.toString());
    }

    @Override // okhttp3.EventListener
    public final void requestHeadersEnd(Call call, Request request) {
        call.getClass();
        request.getClass();
        this.metadata.B(RequestEvents.RequestHeadersEnd, "");
        String strHeader = request.header("Content-Encoding");
        if (strHeader != null) {
            this.metadata.N(strHeader);
        }
        this.metadata.O(request.getMethod());
    }

    @Override // okhttp3.EventListener
    public final void requestHeadersStart(Call call) {
        call.getClass();
        this.metadata.B(RequestEvents.RequestHeadersStart, "");
    }

    @Override // okhttp3.EventListener
    public final void responseBodyEnd(Call call, long j2) {
        call.getClass();
        this.metadata.D(j2);
        this.metadata.B(RequestEvents.ResponseBodyEnd, "byteCount=" + j2);
    }

    @Override // okhttp3.EventListener
    public final void responseBodyStart(Call call) {
        call.getClass();
        this.metadata.B(RequestEvents.ResponseBodyStart, "");
    }

    @Override // okhttp3.EventListener
    public final void responseFailed(Call call, IOException iOException) {
        call.getClass();
        iOException.getClass();
        this.metadata.B(RequestEvents.ResponseFailed, iOException.toString());
    }

    @Override // okhttp3.EventListener
    public final void responseHeadersEnd(Call call, Response response) {
        call.getClass();
        response.getClass();
        this.metadata.B(RequestEvents.ResponseHeadersEnd, "");
        this.metadata.Q(String.valueOf(response.getCode()));
        String strHeader$default = Response.header$default(response, HEADER_KONG_UPSTREAM_LATENCY, null, 2, null);
        if (strHeader$default != null) {
            this.metadata.L(strHeader$default);
        }
        String strHeader$default2 = Response.header$default(response, HEADER_KONG_PROXY_LATENCY, null, 2, null);
        if (strHeader$default2 != null) {
            this.metadata.K(strHeader$default2);
        }
        String strHeader$default3 = Response.header$default(response, HEADER_AMAZON_TRACE_ID, null, 2, null);
        if (strHeader$default3 != null) {
            this.metadata.J(strHeader$default3);
        }
        String strHeader$default4 = Response.header$default(response, "Content-Encoding", null, 2, null);
        if (strHeader$default4 != null) {
            this.metadata.P(strHeader$default4);
        }
        String strHeader$default5 = Response.header$default(response, HEADER_FOOD_SELECTED_PATHWAYS_TAB, null, 2, null);
        if (strHeader$default5 != null) {
            this.metadata.I(strHeader$default5);
        }
        this.metadata.M(response.getProtocol().getProtocol());
    }

    @Override // okhttp3.EventListener
    public final void responseHeadersStart(Call call) {
        call.getClass();
        this.metadata.B(RequestEvents.ResponseHeadersStart, "");
    }

    @Override // okhttp3.EventListener
    public final void satisfactionFailure(Call call, Response response) {
        call.getClass();
        response.getClass();
        this.metadata.B(RequestEvents.SatisfactionFailure, "");
    }

    @Override // okhttp3.EventListener
    public final void secureConnectEnd(Call call, Handshake handshake) {
        call.getClass();
        this.metadata.B(RequestEvents.SecureConnectEnd, String.valueOf(handshake));
    }

    @Override // okhttp3.EventListener
    public final void secureConnectStart(Call call) {
        call.getClass();
        this.metadata.B(RequestEvents.SecureConnectStart, "");
    }
}
