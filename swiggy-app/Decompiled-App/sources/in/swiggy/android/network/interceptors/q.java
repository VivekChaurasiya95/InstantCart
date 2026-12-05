package in.swiggy.android.network.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.io.IOException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.utils.metadata.a f60241a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f60242c;

    public q(in.swiggy.android.utils.metadata.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.f60241a = aVar;
        this.b = aVar2;
        this.f60242c = iFeatureFlags;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        String strC;
        Object failure;
        chain.getClass();
        Request request = chain.request();
        String string = request.getUrl().url().toString();
        string.getClass();
        in.swiggy.android.feature.featureFlags.model.f fVarD = this.f60241a.d();
        String str = null;
        try {
            kotlin.k kVar = Result.b;
            if ((StringsKt.K(string, "media-assets.swiggy.com", false) || StringsKt.K(string, "res.cloudinary.com", false) || StringsKt.K(string, "instamart-media-assets.swiggy.com", false) || StringsKt.K(string, "dineout-media-assets.swiggy.com", false)) && fVarD != null && fVarD.a()) {
                strC = in.swiggy.android.utils.metadata.a.c(string);
                try {
                    Request.Builder builderUrl = request.newBuilder().url(HttpUrl.INSTANCE.get(in.swiggy.android.utils.metadata.a.b(string)));
                    request = builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl);
                } catch (Throwable th) {
                    th = th;
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
            } else {
                strC = null;
            }
            failure = Unit.f87273a;
        } catch (Throwable th2) {
            th = th2;
            strC = null;
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            in.swiggy.android.commons.utils.w.l("MediaRequestMetadataInterceptor", thA);
        } else {
            str = strC;
        }
        Response responseProceed = chain.proceed(request);
        if (!responseProceed.getIsSuccessful() && str != null && str.length() != 0) {
            float fB = 1000.0f * (fVarD != null ? fVarD.b() / 100.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            Random.f87473a.getClass();
            if (Random.b.d(1, 1000) <= fB) {
                in.swiggy.android.analytics.interfaces.a aVar = this.b;
                in.swiggy.android.analytics.gtm.c cVarT = aVar.t("-", "media-metadata-object", str, 9999);
                cVarT.f30019e = "media_asset_req";
                aVar.m(cVarT);
            }
        }
        return responseProceed;
    }
}
