package in.swiggy.android.tejas.network.retrofit.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        Request request = chain.request();
        in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
        Request.Builder builderNewBuilder = request.newBuilder();
        iVar.getClass();
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "Accept", "application/json; charset=utf-8");
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, Constants.Network.CONTENT_TYPE_HEADER, "application/json; charset=utf-8");
        return chain.proceed(OkHttp3Instrumentation.build(builderNewBuilder));
    }
}
