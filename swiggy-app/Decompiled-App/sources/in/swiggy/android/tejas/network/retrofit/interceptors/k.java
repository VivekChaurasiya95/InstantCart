package in.swiggy.android.tejas.network.retrofit.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.RealResponseBody;
import okio.BufferedSource;
import okio.k0;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        String string;
        chain.getClass();
        Request request = chain.request();
        if (request.getHeaders().get("Content-Encoding") != null) {
            String str = request.getHeaders().get("Content-Encoding");
            if (com.facebook.appevents.j.D(0, (str == null || (string = StringsKt.u0(str).toString()) == null) ? null : Integer.valueOf(string.length())) && Intrinsics.e(chain.request().getHeaders().get("Content-Encoding"), "gzip")) {
                Request.Builder builderNewBuilder = request.newBuilder();
                String method = request.getMethod();
                RequestBody body = request.getBody();
                Request.Builder builderMethod = builderNewBuilder.method(method, body != null ? new j(body) : null);
                request = builderMethod == null ? builderMethod.build() : OkHttp3Instrumentation.build(builderMethod);
            }
        }
        in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
        Request.Builder builderNewBuilder2 = request.newBuilder();
        iVar.getClass();
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder2, "Accept-Encoding", "gzip");
        Response responseProceed = chain.proceed(OkHttp3Instrumentation.build(builderNewBuilder2));
        ResponseBody body2 = responseProceed.getBody();
        if (body2 == null) {
            return responseProceed;
        }
        String str2 = responseProceed.getHeaders().get("Content-Encoding");
        BufferedSource bodySource = body2.getBodySource();
        bodySource.request(Long.MAX_VALUE);
        if (str2 == null || !str2.equalsIgnoreCase("gzip")) {
            return responseProceed;
        }
        okio.u uVar = new okio.u(bodySource);
        Response.Builder builderHeaders = responseProceed.newBuilder().headers(responseProceed.getHeaders());
        MediaType mediaType = body2.getMediaType();
        RealResponseBody realResponseBody = new RealResponseBody(mediaType != null ? mediaType.getType() : null, body2.getContentLength(), new k0(uVar));
        return (builderHeaders == null ? builderHeaders.body(realResponseBody) : OkHttp3Instrumentation.body(builderHeaders, realResponseBody)).build();
    }
}
