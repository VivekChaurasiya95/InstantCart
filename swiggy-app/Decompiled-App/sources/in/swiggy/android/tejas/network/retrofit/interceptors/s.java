package in.swiggy.android.tejas.network.retrofit.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        Request request = chain.request();
        if (StringsKt.K(request.getUrl().getUrl(), "silentSession=true", false)) {
            in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
            Request.Builder builderNewBuilder = request.newBuilder();
            iVar.getClass();
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "silent_session", "true");
            request = OkHttp3Instrumentation.build(builderNewBuilder);
        }
        return chain.proceed(request);
    }
}
