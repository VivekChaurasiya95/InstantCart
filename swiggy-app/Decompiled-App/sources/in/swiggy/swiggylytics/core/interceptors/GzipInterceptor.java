package in.swiggy.swiggylytics.core.interceptors;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import in.swiggy.android.swiggylytics.eventHandlers.a;
import in.swiggy.swiggylytics.core.utils.GzipUtils;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.RealResponseBody;
import okio.BufferedSource;
import okio.k0;
import okio.u;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/interceptors/GzipInterceptor;", "Lokhttp3/Interceptor;", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class GzipInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f85570a;
    public final Lazy b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/swiggylytics/core/interceptors/GzipInterceptor$Companion;", "", "", "HEADER_CONTENT_ENCODING", "Ljava/lang/String;", "ENCODING_GZIP", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
    }

    public GzipInterceptor(Context context) {
        context.getClass();
        this.f85570a = context;
        this.b = LazyKt.lazy(new a(this, 5));
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        chain.getClass();
        if (!((Boolean) this.b.getF87262a()).booleanValue()) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        if (request.getBody() != null) {
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.getClass();
            builderNewBuilder.removeHeader("Content-Encoding");
            int i2 = 0;
            while (true) {
                if (i2 >= 4) {
                    builderNewBuilder.addHeader("Content-Encoding", "gzip");
                    break;
                }
                char cCharAt = "gzip".charAt(i2);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                    break;
                }
                i2++;
            }
            String method = request.getMethod();
            RequestBody body = request.getBody();
            Request.Builder builderMethod = builderNewBuilder.method(method, body != null ? GzipUtils.a(body) : null);
            request = builderMethod == null ? builderMethod.build() : OkHttp3Instrumentation.build(builderMethod);
        }
        Response responseProceed = chain.proceed(request);
        ResponseBody body2 = responseProceed.getBody();
        if (body2 == null) {
            return responseProceed;
        }
        String str = responseProceed.getHeaders().get("Content-Encoding");
        BufferedSource source = body2.getSource();
        source.request(Long.MAX_VALUE);
        if (str == null || !str.equalsIgnoreCase("gzip")) {
            return responseProceed;
        }
        u uVar = new u(source);
        Response.Builder builderHeaders = responseProceed.newBuilder().headers(responseProceed.getHeaders());
        MediaType mediaType = body2.getMediaType();
        RealResponseBody realResponseBody = new RealResponseBody(mediaType != null ? mediaType.getType() : null, body2.getContentLength(), new k0(uVar));
        return (builderHeaders == null ? builderHeaders.body(realResponseBody) : OkHttp3Instrumentation.body(builderHeaders, realResponseBody)).build();
    }
}
