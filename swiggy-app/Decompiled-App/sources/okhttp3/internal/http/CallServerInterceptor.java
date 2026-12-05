package okhttp3.internal.http;

import com.facebook.internal.x;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.e;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.TrailersSource;
import okhttp3.internal.UnreadableResponseBody;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http2.ConnectionShutdownException;
import okio.i0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Lokhttp3/internal/http/CallServerInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "shouldIgnoreAndWaitForRealResponse", "", "code", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class CallServerInterceptor implements Interceptor {

    @NotNull
    public static final CallServerInterceptor INSTANCE = new CallServerInterceptor();

    private CallServerInterceptor() {
    }

    private final boolean shouldIgnoreAndWaitForRealResponse(int code) {
        if (code == 100) {
            return true;
        }
        return 102 <= code && code < 200;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, okhttp3.Response$Builder] */
    /* JADX WARN: Type inference failed for: r0v9, types: [okhttp3.Response$Builder] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        boolean z;
        ?? r6;
        IOException iOException;
        ?? responseHeaders;
        Response responseBuild;
        Response.Builder builder;
        chain.getClass();
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        final Exchange exchange = realInterceptorChain.getExchange();
        exchange.getClass();
        Request request = realInterceptorChain.getRequest();
        RequestBody body = request.getBody();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = false;
        ?? r7 = (!HttpMethod.permitsRequestBody(request.getMethod()) || body == null) ? 0 : 1;
        boolean zEqualsIgnoreCase = "upgrade".equalsIgnoreCase(request.header("Connection"));
        try {
            exchange.writeRequestHeaders(request);
            try {
                if (r7 != 0) {
                    if ("100-continue".equalsIgnoreCase(request.header("Expect"))) {
                        exchange.flushRequest();
                        Response.Builder responseHeaders2 = exchange.readResponseHeaders(true);
                        try {
                            exchange.responseHeadersStart();
                            z = false;
                            builder = responseHeaders2;
                        } catch (IOException e2) {
                            e = e2;
                            z = true;
                            r6 = responseHeaders2;
                            if ((e instanceof ConnectionShutdownException) || !exchange.getHasFailure()) {
                                throw e;
                            }
                            ?? r17 = r6;
                            iOException = e;
                            responseHeaders = r17;
                        }
                    } else {
                        z = true;
                        builder = null;
                    }
                    if (builder != null) {
                        exchange.noRequestBody();
                        r7 = builder;
                        if (!exchange.getConnection$okhttp().isMultiplexed$okhttp()) {
                            exchange.noNewExchangesOnConnection();
                            r7 = builder;
                        }
                    } else if (body.isDuplex()) {
                        exchange.flushRequest();
                        body.writeTo(x.r(exchange.createRequestBody(request, true)));
                        r7 = builder;
                    } else {
                        i0 i0VarR = x.r(exchange.createRequestBody(request, false));
                        body.writeTo(i0VarR);
                        i0VarR.close();
                        r7 = builder;
                    }
                } else {
                    exchange.noRequestBody();
                    z = true;
                    r7 = 0;
                }
                if (body == null || !body.isDuplex()) {
                    exchange.finishRequest();
                }
                responseHeaders = r7;
                iOException = null;
            } catch (IOException e3) {
                e = e3;
                r6 = r7;
            }
        } catch (IOException e4) {
            e = e4;
            z = true;
            r6 = 0;
        }
        if (responseHeaders == 0) {
            try {
                responseHeaders = exchange.readResponseHeaders(false);
                responseHeaders.getClass();
                if (z) {
                    exchange.responseHeadersStart();
                    z = false;
                }
            } catch (IOException e5) {
                if (iOException == null) {
                    throw e5;
                }
                e.a(iOException, e5);
                throw iOException;
            }
        }
        Response responseBuild2 = responseHeaders.request(request).handshake(exchange.getConnection$okhttp().getHandshake()).sentRequestAtMillis(jCurrentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
        int code = responseBuild2.getCode();
        while (shouldIgnoreAndWaitForRealResponse(code)) {
            Response.Builder responseHeaders3 = exchange.readResponseHeaders(z2);
            responseHeaders3.getClass();
            if (z) {
                exchange.responseHeadersStart();
            }
            responseBuild2 = responseHeaders3.request(request).handshake(exchange.getConnection$okhttp().getHandshake()).sentRequestAtMillis(jCurrentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
            code = responseBuild2.getCode();
            z2 = false;
        }
        exchange.responseHeadersEnd(responseBuild2);
        boolean z3 = code == 101;
        if (z3 && exchange.getConnection$okhttp().isMultiplexed$okhttp()) {
            throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
        }
        boolean z4 = z3 && "upgrade".equalsIgnoreCase(Response.header$default(responseBuild2, "Connection", null, 2, null));
        if (zEqualsIgnoreCase && z4) {
            Response.Builder builderNewBuilder = responseBuild2.newBuilder();
            UnreadableResponseBody unreadableResponseBody = new UnreadableResponseBody(responseBuild2.getBody().getMediaType(), responseBuild2.getBody().getContentLength());
            responseBuild = (builderNewBuilder == null ? builderNewBuilder.body(unreadableResponseBody) : OkHttp3Instrumentation.body(builderNewBuilder, unreadableResponseBody)).socket(exchange.upgradeToSocket()).build();
        } else {
            final ResponseBody responseBodyOpenResponseBody = exchange.openResponseBody(responseBuild2);
            Response.Builder builderNewBuilder2 = responseBuild2.newBuilder();
            responseBuild = (builderNewBuilder2 == null ? builderNewBuilder2.body(responseBodyOpenResponseBody) : OkHttp3Instrumentation.body(builderNewBuilder2, responseBodyOpenResponseBody)).trailers(new TrailersSource() { // from class: okhttp3.internal.http.CallServerInterceptor.intercept.1
            }).build();
        }
        if ("close".equalsIgnoreCase(responseBuild.getRequest().header("Connection")) || "close".equalsIgnoreCase(Response.header$default(responseBuild, "Connection", null, 2, null))) {
            exchange.noNewExchangesOnConnection();
        }
        if ((code != 204 && code != 205) || responseBuild.getBody().getContentLength() <= 0) {
            return responseBuild;
        }
        throw new ProtocolException("HTTP " + code + " had non-zero Content-Length: " + responseBuild.getBody().getContentLength());
    }
}
