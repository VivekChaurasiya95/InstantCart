package in.swiggy.android.network.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.instamart_base.store.StoreType;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f60237a;
    public final IFeatureFlags b;

    public l(in.swiggy.android.instamart.repository.k kVar, IFeatureFlags iFeatureFlags) {
        kVar.getClass();
        iFeatureFlags.getClass();
        this.f60237a = kVar;
        this.b = iFeatureFlags;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        chain.getClass();
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        if (!Intrinsics.e(chain.request().getUrl().url().getPath(), "/api/v2/instamart/STORES_MENU")) {
            return chain.proceed(builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder));
        }
        if (com.facebook.appevents.j.O(this.b.getValue("categories_cdn_cache_enabled"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
            in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
            StoreType storeType = StoreType.PRIMARY;
            in.swiggy.android.instamart.repository.k kVar = this.f60237a;
            String strF = kVar.f(storeType);
            String strF2 = kVar.f(StoreType.SECONDARY);
            if (strF2 == null) {
                strF2 = "";
            }
            iVar.getClass();
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "store-cache-key", strF + strF2);
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "category-cache-version", "1");
        }
        Response responseProceed = chain.proceed(builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder));
        String strHeader$default = Response.header$default(responseProceed, "x-cache", null, 2, null);
        in.swiggy.android.analytics.newrelic.m.b("x-cache", strHeader$default != null ? strHeader$default : "");
        return responseProceed;
    }
}
