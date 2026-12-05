package in.swiggy.android.tejas.network.retrofit.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.payu.threedsbase.constants.APIConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Interceptor {

    @NotNull
    private static final String CACHE_TIMEOUT_VALUE = "60";

    @NotNull
    public static final a Companion = new a(0);

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        Request request = chain.request();
        if (Intrinsics.e(request.getMethod(), APIConstants.HTTP_REQUEST_TYPE_GET)) {
            String url = request.getUrl().getUrl();
            if (StringsKt.K(url, "v1/tag/search", false) || StringsKt.K(url, "v2/search", false)) {
                Request.Builder builderAddHeader = request.newBuilder().addHeader("Cache-Control", StringsKt.u0("public, max-stale=60").toString());
                return chain.proceed(builderAddHeader == null ? builderAddHeader.build() : OkHttp3Instrumentation.build(builderAddHeader)).newBuilder().addHeader("Cache-Control", StringsKt.u0("public, max-age=60").toString()).build();
            }
        }
        return chain.proceed(request);
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
