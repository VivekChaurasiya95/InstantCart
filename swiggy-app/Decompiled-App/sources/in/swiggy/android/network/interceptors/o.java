package in.swiggy.android.network.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.irctc.a f60239a;

    public o(in.swiggy.android.tejas.feature.irctc.a aVar) {
        aVar.getClass();
        this.f60239a = aVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        in.swiggy.android.tejas.feature.irctc.a aVar = this.f60239a;
        String strA = aVar.a();
        if (com.facebook.appevents.f.b) {
            if (strA != null) {
                in.swiggy.android.tejas.network.utils.i.INSTANCE.getClass();
                in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "irctcData", strA);
            }
            in.swiggy.koordinates.core.e eVarF = aVar.f();
            String strValueOf = String.valueOf(eVarF != null ? Double.valueOf(eVarF.f85061a) : null);
            in.swiggy.koordinates.core.e eVarF2 = aVar.f();
            String strValueOf2 = String.valueOf(eVarF2 != null ? Double.valueOf(eVarF2.b) : null);
            if (!strValueOf.equals("null") && !strValueOf2.equals("null")) {
                in.swiggy.android.tejas.network.utils.i.INSTANCE.getClass();
                in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "irctcLat", strValueOf);
                in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "irctcLng", strValueOf2);
            }
        }
        return chain.proceed(builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder));
    }
}
