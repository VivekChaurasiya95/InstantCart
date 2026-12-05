package in.swiggy.android.utils.appsflyer;

import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import in.swiggy.android.apputils.deeplink.DeeplinkSource;
import in.swiggy.android.commons.utils.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements DeepLinkListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.processors.a f67988a;

    public b(io.reactivex.processors.a aVar) {
        aVar.getClass();
        this.f67988a = aVar;
    }

    @Override // com.appsflyer.deeplink.DeepLinkListener
    public final void onDeepLinking(DeepLinkResult deepLinkResult) {
        deepLinkResult.getClass();
        if (a.f67987a[deepLinkResult.getStatus().ordinal()] != 1) {
            w.e(c.f67989a, deepLinkResult.getStatus().toString());
            return;
        }
        DeepLink deepLink = deepLinkResult.getDeepLink();
        if (deepLink == null || !Intrinsics.e(deepLink.isDeferred(), Boolean.TRUE)) {
            return;
        }
        try {
            String deepLinkValue = deepLink.getDeepLinkValue();
            w.e(c.f67989a, deepLinkValue);
            io.reactivex.processors.a aVar = this.f67988a;
            if (deepLinkValue == null) {
                deepLinkValue = "";
            }
            aVar.t(new in.swiggy.android.apputils.deeplink.a(deepLinkValue, DeeplinkSource.APP_FLYER));
        } catch (Exception e2) {
            w.e(c.f67989a, e2.toString());
        }
    }
}
