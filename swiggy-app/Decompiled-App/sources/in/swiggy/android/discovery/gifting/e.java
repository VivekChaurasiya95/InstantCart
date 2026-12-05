package in.swiggy.android.discovery.gifting;

import android.content.SharedPreferences;
import android.net.Uri;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.listingkit.interfaces.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41972a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f41972a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strK;
        int i2 = this.f41972a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                f fVar2 = this.b;
                dagger.a aVar = fVar2.f41981j;
                if (aVar == null) {
                    Intrinsics.l("trackCroutonStore");
                    throw null;
                }
                com.google.android.exoplayer2.text.pgs.c cVar = new com.google.android.exoplayer2.text.pgs.c(fVar2, 28);
                in.swiggy.android.analytics.interfaces.a aVar2 = fVar2.f41976e;
                aVar2.getClass();
                in.swiggy.android.overlays.trackCrouton.analytics.a aVar3 = new in.swiggy.android.overlays.trackCrouton.analytics.a(aVar2, "gifting");
                GiftingWrapperUseCase$trackCroutonViewModel$2$2 giftingWrapperUseCase$trackCroutonViewModel$2$2 = new GiftingWrapperUseCase$trackCroutonViewModel$2$2(1, fVar2, f.class, "onTrackCroutonClick", "onTrackCroutonClick(Lin/swiggy/android/overlays/trackCrouton/dataSource/TrackCrouton;)V", 0);
                dagger.a aVar4 = fVar2.n;
                if (aVar4 == null) {
                    Intrinsics.l("croutonProvider");
                    throw null;
                }
                in.swiggy.android.overlays.trackCrouton.e eVar = new in.swiggy.android.overlays.trackCrouton.e(aVar, cVar, aVar3, giftingWrapperUseCase$trackCroutonViewModel$2$2, false, (in.swiggy.android.croutonFramework.a) aVar4.get(), 112);
                dagger.a aVar5 = fVar2.f41984m;
                if (aVar5 != null) {
                    ((dagger.b) aVar5.get()).injectMembers(eVar);
                    return eVar;
                }
                Intrinsics.l("trackCroutonViewModelInjector");
                throw null;
            case 1:
                return fVar.f41977f.R();
            case 2:
                in.swiggy.android.analytics.interfaces.a aVar6 = fVar.f41976e;
                aVar6.a(aVar6.g((String) fVar.t.getF87262a(), "impression-gifting-cart-crouton", "", "9999"));
                return new in.swiggy.android.giftingCart.crouton.b(fVar.f41973a, i.c(fVar.f41974c, in.swiggy.dls.giftstore_component_kit.b.gf_ck_placeholder, false, null, false, 30), j.b(fVar.b, false, null, null, false, false, 511), new e(fVar, 3));
            default:
                in.swiggy.android.analytics.interfaces.a aVar7 = fVar.f41976e;
                aVar7.d(aVar7.g((String) fVar.t.getF87262a(), "click-go-to-gifting-cart-crouton", "", "9999"));
                k kVar = fVar.f41975d;
                SharedPreferences sharedPreferences = fVar.f41978g;
                IFeatureFlags iFeatureFlags = fVar.f41979h;
                if (fVar.f41982k == null) {
                    Intrinsics.l("buildConfigDataProvider");
                    throw null;
                }
                sharedPreferences.getClass();
                iFeatureFlags.getClass();
                String value = iFeatureFlags.getValue("xp_gifting_cart_static_html_link");
                if (value == null) {
                    value = "";
                }
                if (StringsKt.T(value)) {
                    sharedPreferences.getString("web_cart_url", "");
                    strK = "swiggy://webviewV2?isFromBottomBar=false&webview_url=https://payments.swiggy.com/?state=GIFTING_CART";
                } else {
                    strK = w.k("swiggy://webviewV2?isFromBottomBar=false&webview_url=", Uri.encode(value));
                }
                k.v(kVar, "deeplink", strK, null, 4);
                return Unit.f87273a;
        }
    }
}
