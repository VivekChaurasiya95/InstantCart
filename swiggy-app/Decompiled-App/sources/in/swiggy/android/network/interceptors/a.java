package in.swiggy.android.network.interceptors;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import in.swiggy.swiggylytics.core.utils.GzipUtils;
import java.io.IOException;
import java.net.URL;
import kotlin.Lazy;
import kotlin.LazyKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f60211a;
    public final Lazy b;

    public a(Context context) {
        context.getClass();
        this.f60211a = context;
        this.b = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 15));
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        URL url = request.getUrl().url();
        String path = url.getPath();
        String host = url.getHost();
        try {
            path.getClass();
            host.getClass();
            if ((path.equals("/message") || (path.equals("/message-set") && host.equals("analytics.swiggy.com"))) && ((Boolean) this.b.getF87262a()).booleanValue() && request.getBody() != null) {
                Request.Builder builderNewBuilder2 = request.newBuilder();
                String method = request.getMethod();
                RequestBody body = request.getBody();
                builderNewBuilder = builderNewBuilder2.method(method, body != null ? GzipUtils.a(body) : null);
                in.swiggy.android.tejas.network.utils.i.INSTANCE.getClass();
                in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "Content-Encoding", "gzip");
            }
            return chain.proceed(builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder));
        } catch (IOException e2) {
            in.swiggy.android.commons.utils.w.l("a", e2);
            return chain.proceed(request);
        }
    }
}
