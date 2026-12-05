package in.swiggy.android.network.interceptors;

import android.content.SharedPreferences;
import com.payu.threedsbase.constants.APIConstants;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.p0;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.utils.metadata.a f60232a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f60233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f60234d;

    public i(in.swiggy.android.utils.metadata.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar) {
        aVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        this.f60232a = aVar;
        this.b = sharedPreferences;
        this.f60233c = bVar;
        this.f60234d = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 16));
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        long j2;
        chain.getClass();
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        try {
            kotlin.k kVar = Result.b;
            String strHeader$default = Response.header$default(responseProceed, "content-length", null, 2, null);
            j2 = strHeader$default != null ? Long.parseLong(strHeader$default) : 0L;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
        if (responseProceed.getBody() != null && j2 > 0) {
            Lazy lazy = this.f60234d;
            if (((Number) lazy.getF87262a()).longValue() > 0 && j2 >= ((Number) lazy.getF87262a()).longValue()) {
                String url = request.getUrl().getUrl();
                String strValueOf = String.valueOf(j2);
                url.getClass();
                strValueOf.getClass();
                in.swiggy.android.commons.utils.w.l("GlideImageSizeInterceptor", new Throwable(defpackage.w.n("glide_image_download_size_exceeds_threshold url is ", url, " and size is ", strValueOf)));
                in.swiggy.android.feature.featureFlags.model.f fVarD = this.f60232a.d();
                this.f60233c.a("glide_image_size", p0.g(new Pair("image_url", request.getUrl().getUrl()), new Pair("image_size_bytes", Long.valueOf(j2)), new Pair(APIConstants.PAYMENT_API_META_DATA, (fVarD == null || !fVarD.a()) ? "{}" : in.swiggy.android.utils.metadata.a.c(request.getUrl().getUrl()))));
            }
        }
        return responseProceed;
    }
}
