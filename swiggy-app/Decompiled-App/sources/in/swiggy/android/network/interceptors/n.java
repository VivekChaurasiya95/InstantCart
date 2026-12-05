package in.swiggy.android.network.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f60238a;

    public n(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f60238a = iFeatureFlags;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        Request request = chain.request();
        HttpUrl url = request.getUrl();
        if (!StringsKt.K(url.encodedPath(), "/api/v1/instamart", false)) {
            return chain.proceed(request);
        }
        m mVar = InstamartLatLngQueryInterceptor$LatLngMode.Companion;
        String value = this.f60238a.getValue("enable_im_lat_long_full_names");
        mVar.getClass();
        InstamartLatLngQueryInterceptor$LatLngMode instamartLatLngQueryInterceptor$LatLngModeA = m.a(value);
        if (instamartLatLngQueryInterceptor$LatLngModeA == InstamartLatLngQueryInterceptor$LatLngMode.SHORT) {
            return chain.proceed(request);
        }
        String strQueryParameter = url.queryParameter("lat");
        String strQueryParameter2 = url.queryParameter("lng");
        if (strQueryParameter == null || strQueryParameter2 == null) {
            return chain.proceed(request);
        }
        HttpUrl.Builder builderNewBuilder = url.newBuilder();
        if (url.queryParameter(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE) == null) {
            builderNewBuilder.addQueryParameter(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, strQueryParameter);
        }
        if (url.queryParameter(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE) == null) {
            builderNewBuilder.addQueryParameter(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, strQueryParameter2);
        }
        if (instamartLatLngQueryInterceptor$LatLngModeA == InstamartLatLngQueryInterceptor$LatLngMode.FULL) {
            builderNewBuilder.removeAllQueryParameters("lat");
            builderNewBuilder.removeAllQueryParameters("lng");
        }
        Request.Builder builderUrl = request.newBuilder().url(builderNewBuilder.build());
        return chain.proceed(builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl));
    }
}
