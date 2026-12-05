package in.swiggy.android.imPdp.viewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.product.Variation;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52913a;
    public final /* synthetic */ u b;

    public /* synthetic */ m(u uVar, int i2) {
        this.f52913a = i2;
        this.b = uVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f52913a;
        String str = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        boolean z = true;
        u uVar = this.b;
        switch (i2) {
            case 0:
                u uVar2 = this.b;
                z zVar = new z(uVar2.A2, uVar2.f4(), new IMPdpItemViewModel$imToolBarViewModel$2$1(0, uVar2, u.class, "sendDismissEvent", "sendDismissEvent()V", 0), new IMPdpItemViewModel$imToolBarViewModel$2$2(0, uVar2, u.class, "onShareButtonClicked", "onShareButtonClicked()V", 0));
                zVar.f52973e.f(uVar2.g4().get());
                return zVar;
            case 1:
                u.F4(uVar, 6);
                return Unit.f87273a;
            case 2:
                return uVar.Y1;
            case 3:
                return com.airbnb.lottie.compose.a.i("true", uVar.e4().getValue("im_pdp_media_video_handling"), false);
            case 4:
                String value = uVar.e4().getValue("im_pdp_share_image_url");
                if (value != null) {
                    str = value;
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(str, false));
            case 5:
                return Integer.valueOf((int) uVar.f52935d.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp));
            case 6:
                return Boolean.valueOf(org.slf4j.helpers.g.p(uVar.e4()));
            case 7:
                Variation variationP4 = uVar.p4();
                return new ObservableField(variationP4 != null ? new in.swiggy.android.dls.imageloading.e(in.swiggy.android.instamart.utils.b.f(variationP4), (in.swiggy.android.dls.imageloading.h) uVar.z4.getF87262a(), (in.swiggy.android.dls.imageloading.g) uVar.A4.getF87262a()) : null);
            case 8:
                return new ObservableField(uVar.j4(uVar.p4()));
            case 9:
                String value2 = uVar.e4().getValue("im_pdp_ard_changes");
                if (value2 != null) {
                    str = value2;
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(str, false));
            case 10:
                IFeatureFlags iFeatureFlagsE4 = uVar.e4();
                if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlagsE4) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlagsE4)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 11:
                return new in.swiggy.android.instamart_widgets.multivariant.viewmodel.h(uVar.G2, uVar.W3, uVar.N2, uVar.e3, uVar.f3, uVar.d3, uVar.g3, uVar.K2, uVar.L2, uVar.J2, uVar.M2, uVar.S3, uVar.T3, uVar.U3, uVar.V3, uVar.S2, uVar.R2, uVar.P2, uVar.T2, uVar.U2, uVar.p3, uVar.r3);
            case 12:
                return new in.swiggy.android.listingkit.f(uVar.n4(), (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, uVar.f52942k, ((Boolean) uVar.s4.getF87262a()).booleanValue(), 62);
            case 13:
                IFeatureFlags iFeatureFlagsE5 = uVar.e4();
                String value3 = iFeatureFlagsE5.getValue("pdp_revamp_revamp_layout_id");
                return Boolean.valueOf(Intrinsics.e(value3, iFeatureFlagsE5.getValue("pdp_revamp_enabled")) && value3 != null && value3.length() > 0);
            case 14:
                return new in.swiggy.android.listingkit.f(uVar.A3, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, uVar.f52942k, ((Boolean) uVar.s4.getF87262a()).booleanValue(), 62);
            case 15:
                in.swiggy.android.commonsui.utils.dls.j jVar = uVar.f52936e;
                IFeatureFlags iFeatureFlagsE6 = uVar.e4();
                in.swiggy.android.commonsui.utils.dls.i iVar = uVar.f52937f;
                in.swiggy.android.imCart.shipment.a aVar = uVar.x;
                if (aVar != null) {
                    return new in.swiggy.android.instamart_widgets.rxdescription.a(jVar, iFeatureFlagsE6, iVar, aVar, uVar.f52935d);
                }
                Intrinsics.l("deliverySlaProvider");
                throw null;
            case 16:
                return new in.swiggy.android.instamart_widgets.kycdescription.b(uVar.e4(), uVar.f52937f);
            case 17:
                in.swiggy.android.commonsui.utils.dls.j jVar2 = uVar.f52936e;
                BusinessLine businessLine = BusinessLine.Instamart;
                in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) uVar.f52938g;
                return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine, Integer.valueOf(bVar.b.d()), Integer.valueOf(bVar.b.d()), false, false, 994);
            case 18:
                boolean zO = com.facebook.appevents.j.O(uVar.e4().getValue("enable_quick_pdp_image_optimization"), false);
                in.swiggy.android.commonsui.utils.dls.i iVar2 = uVar.f52937f;
                if (zO) {
                    return in.swiggy.android.commonsui.utils.dls.i.e(iVar2, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, BusinessLine.Instamart);
                }
                return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Boolean.valueOf(com.facebook.appevents.j.O(uVar.e4().getValue("enable_im_native_migration_pdp_full_screen_preview_zoom"), false));
            case 20:
                in.swiggy.android.imCart.y yVarH4 = uVar.h4();
                in.swiggy.android.listingkit.interfaces.k kVarI = uVar.I();
                SharedPreferences sharedPreferences = uVar.D;
                if (sharedPreferences != null) {
                    return new in.swiggy.android.imCart.listeners.j(yVarH4, kVarI, sharedPreferences);
                }
                Intrinsics.l("lynxSharedPreferences");
                throw null;
            case 21:
                Set set = uVar.p0;
                if (set == null) {
                    Intrinsics.l("productDetailsCTAViewModelFactories");
                    throw null;
                }
                in.swiggy.android.instamart_widgets.pdp.productdetailscta.b bVar2 = (in.swiggy.android.instamart_widgets.pdp.productdetailscta.b) CollectionsKt.V(set);
                if (bVar2 == null) {
                    return null;
                }
                in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVar2 = new in.swiggy.android.instamart_widgets.pdp.productdetailscta.a(new o(uVar, 1), false, true, new o(uVar, 2));
                bVar2.f54836a.injectMembers(aVar2);
                return aVar2;
            case 22:
                String value4 = uVar.e4().getValue("im_multivariate");
                if (value4 != null ? com.facebook.appevents.j.O(value4, false) : com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) {
                    String value5 = uVar.e4().getValue("android_enable_im_multivariate");
                    z = value5 != null ? com.facebook.appevents.j.O(value5, false) : com.facebook.appevents.j.O("true", false);
                }
                return Boolean.valueOf(z);
            case 23:
                return Integer.valueOf(uVar.f52935d.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
            case 24:
                String value6 = uVar.e4().getValue("im_pdp_impression_ad_enabled_v2");
                if (value6 == null) {
                    value6 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, value6, false);
            case 25:
                String value7 = uVar.e4().getValue("xp_gd_mobile_app_enabled");
                return Boolean.valueOf(com.facebook.appevents.j.O(value7 != null ? value7 : "true", false));
            case 26:
                return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) uVar.f52938g).b.d());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return com.airbnb.lottie.compose.a.i("true", uVar.e4().getValue("enable_category_params_in_pdp"), false);
            case 28:
                return uVar.L4();
            default:
                return uVar.K4();
        }
    }
}
