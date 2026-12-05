package in.swiggy.android.tejas.network.retrofit.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Interceptor {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private static final String KEY_ACCEPT = "Accept";

    @NotNull
    private static final String KEY_CONTENT_TYPE = "Content-Type";

    @NotNull
    private static final String VALUE_ACCEPT = "application/xml";

    @NotNull
    private static final String VALUE_CONTENT_TYPE = "application/xml";

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        Request.Builder builderHeader = chain.request().newBuilder().header(KEY_ACCEPT, "application/xml").header("Content-Type", "application/xml");
        return chain.proceed(builderHeader == null ? builderHeader.build() : OkHttp3Instrumentation.build(builderHeader));
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
