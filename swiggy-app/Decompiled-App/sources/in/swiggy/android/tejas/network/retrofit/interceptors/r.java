package in.swiggy.android.tejas.network.retrofit.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Interceptor {

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    public r(in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.appBuildDetails = aVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).f41467a.getClass();
        iVar.getClass();
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "X-Api-Key", "cd917a06-c2a2-11eb-8529-0242ac130003");
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, Constants.Network.CONTENT_TYPE_HEADER, "application/json");
        return chain.proceed(OkHttp3Instrumentation.build(builderNewBuilder));
    }
}
