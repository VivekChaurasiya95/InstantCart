package in.swiggy.android.network.interceptors;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.i f60236a;
    public final IFeatureFlags b;

    public k(in.swiggy.android.instamart.repository.i iVar, IFeatureFlags iFeatureFlags) {
        iVar.getClass();
        iFeatureFlags.getClass();
        this.f60236a = iVar;
        this.b = iFeatureFlags;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        chain.getClass();
        Request request = chain.request();
        if (com.facebook.appevents.j.O(this.b.getValue("android_im_cart_api_layout_kill_switch"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
            return chain.proceed(request);
        }
        String url = request.getUrl().getUrl();
        boolean z = Intrinsics.e(request.getMethod(), APIConstants.HTTP_REQUEST_TYPE_GET) && StringsKt.K(url, "/api/v2/view?cartType=INSTAMART", false);
        boolean z2 = Intrinsics.e(request.getMethod(), APIConstants.HTTP_REQUEST_TYPE_POST) && StringsKt.K(url, "api/v2/view/INSTAMART?pageType=INSTAMART_HOME", false);
        boolean zK = StringsKt.K(url, "/api/v2/view/clear-cart?cartType=INSTAMART", false);
        in.swiggy.android.instamart.repository.i iVar = this.f60236a;
        if (z || z2 || zK) {
            iVar.f54087g = null;
        }
        Response responseProceed = chain.proceed(request);
        if ((z || z2) && responseProceed.getIsSuccessful() && responseProceed.getBody() != null) {
            try {
                iVar.f54087g = responseProceed.peekBody(Long.MAX_VALUE).string();
            } catch (Exception unused) {
            }
        }
        return responseProceed;
    }
}
