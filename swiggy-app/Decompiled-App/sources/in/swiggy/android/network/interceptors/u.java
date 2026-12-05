package in.swiggy.android.network.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f60256a;

    public u(in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.f60256a = aVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        int i2 = t.f60255a[((in.swiggy.android.dependencyconfig.d) this.f60256a).a().ordinal()];
        if (i2 == 1) {
            in.swiggy.android.tejas.network.utils.i.INSTANCE.getClass();
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "x-channel", "IM-Shell");
        } else if (i2 == 2) {
            in.swiggy.android.tejas.network.utils.i.INSTANCE.getClass();
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "x-channel", "dineout-app");
        } else if (i2 == 3) {
            in.swiggy.android.tejas.network.utils.i.INSTANCE.getClass();
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "x-channel", "toing-app");
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "category", "food");
        }
        return chain.proceed(builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder));
    }
}
