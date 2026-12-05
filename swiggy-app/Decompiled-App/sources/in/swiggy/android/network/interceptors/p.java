package in.swiggy.android.network.interceptors;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f60240a;
    public final in.swiggy.android.feature.ozone.a b;

    public p(in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.feature.ozone.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        this.f60240a = aVar;
        this.b = aVar2;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        String path = request.getUrl().url().getPath();
        path.getClass();
        if (path.equals("/api/v1/launch-configs")) {
            in.swiggy.android.feature.ozone.a aVar = this.b;
            if (aVar.e()) {
                in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
                String strB = aVar.b();
                if (strB == null) {
                    strB = "";
                }
                iVar.getClass();
                in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "x-oztok", strB);
            }
            in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) this.f60240a;
            if (fVar.T()) {
                in.swiggy.android.tejas.network.utils.i iVar2 = in.swiggy.android.tejas.network.utils.i.INSTANCE;
                String strT = fVar.t();
                strT.getClass();
                iVar2.getClass();
                in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, AnalyticsAttribute.USER_ID_ATTRIBUTE, strT);
            }
        }
        return chain.proceed(builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder));
    }
}
