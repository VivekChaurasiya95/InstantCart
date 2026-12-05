package in.swiggy.android.network.lottie;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import in.swiggy.android.apputils.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.airbnb.lottie.network.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f60281a;
    public final Lazy b;

    public e(o oVar, OkHttpClient.Builder builder) {
        builder.getClass();
        this.f60281a = oVar;
        this.b = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(builder, 17));
    }

    @Override // com.airbnb.lottie.network.c
    public final com.airbnb.lottie.network.b a(String str) {
        str.getClass();
        Request.Builder builderUrl = new Request.Builder().url(this.f60281a.a(str));
        Request requestBuild = builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl);
        OkHttpClient okHttpClient = (OkHttpClient) this.b.getF87262a();
        return new d((okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild)).execute());
    }
}
