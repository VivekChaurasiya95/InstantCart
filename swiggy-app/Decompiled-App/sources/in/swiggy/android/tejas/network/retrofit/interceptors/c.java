package in.swiggy.android.tejas.network.retrofit.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Interceptor {

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    @NotNull
    private final IFeatureFlags iFeatureFlags;

    public c(IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        iFeatureFlags.getClass();
        this.appBuildDetails = aVar;
        this.iFeatureFlags = iFeatureFlags;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        String strA = in.swiggy.android.tejas.utils.a.a(chain, this.appBuildDetails, this.iFeatureFlags, "application/json; charset=utf-8");
        in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
        Request.Builder builderRemoveHeader = chain.request().newBuilder().removeHeader("Accept");
        iVar.getClass();
        in.swiggy.android.tejas.network.utils.i.t(builderRemoveHeader, "Accept", strA);
        return chain.proceed(OkHttp3Instrumentation.build(builderRemoveHeader));
    }
}
