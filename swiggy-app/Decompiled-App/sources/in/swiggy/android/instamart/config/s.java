package in.swiggy.android.instamart.config;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart.discovery.landing.compose.screen.t1;
import in.swiggy.android.instamart.discovery.landing.compose.screen.v0;
import in.swiggy.android.instamart_base.offer.PdpOfferData;
import in.swiggy.android.instamart_base.product.Analytics;
import in.swiggy.android.instamart_base.product.BackgroundGradient;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.CalloutInfo;
import in.swiggy.android.instamart_base.product.CalloutMedia;
import in.swiggy.android.instamart_base.product.DefaultTag;
import in.swiggy.android.instamart_base.product.HealthTag;
import in.swiggy.android.instamart_base.product.InstaUpAnchorTag;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.ItemCustomization;
import in.swiggy.android.instamart_base.product.ListingVariantInfo;
import in.swiggy.android.instamart_base.product.LpgCallout;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.Offer;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.OfferCallout$$serializer;
import in.swiggy.android.instamart_base.product.OfferPanel;
import in.swiggy.android.instamart_base.product.OfferPanel$$serializer;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.widget.compose.kit.h0;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.h1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53446a;

    public /* synthetic */ s(int i2) {
        this.f53446a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f53446a) {
            case 0:
                return ImReelSneakPeekTriggerMode._init_$_anonymous_();
            case 1:
                h1 h1VarD = in.swiggy.android.commons.utils.f.d();
                return kotlinx.coroutines.n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(in.swiggy.android.commons.utils.f.b().R0()));
            case 2:
                androidx.compose.ui.text.font.m mVar = v0.f53901a;
                return 0;
            case 3:
                return Unit.f87273a;
            case 4:
                in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                return Boolean.valueOf(in.swiggy.android.perfkit.perfprofiling.a.b(1) == PerformanceLevel.LOW);
            case 5:
                Lazy lazy = t1.f53896a;
                return 0;
            case 6:
                return new h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.pagination.compose.h(BusinessLine.Instamart))), null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65534);
            case 7:
                in.swiggy.android.instamart_base.offer.b bVar = PdpOfferData.Companion;
                return new kotlinx.serialization.internal.e(OfferPanel$$serializer.INSTANCE, 0);
            case 8:
                in.swiggy.android.instamart_base.offer.b bVar2 = PdpOfferData.Companion;
                return new kotlinx.serialization.internal.e(OfferCallout$$serializer.INSTANCE, 0);
            case 9:
                return Analytics._childSerializers$_anonymous_();
            case 10:
                return BackgroundGradient._childSerializers$_anonymous_();
            case 11:
                return BackgroundGradient._childSerializers$_anonymous_$0();
            case 12:
                return Badge._childSerializers$_anonymous_();
            case 13:
                return CalloutInfo._childSerializers$_anonymous_();
            case 14:
                return CalloutMedia._childSerializers$_anonymous_();
            case 15:
                return DefaultTag._childSerializers$_anonymous_();
            case 16:
                return HealthTag._childSerializers$_anonymous_();
            case 17:
                return InstaUpAnchorTag._childSerializers$_anonymous_();
            case 18:
                return InstamartProduct._childSerializers$_anonymous_();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return InstamartProduct._childSerializers$_anonymous_$0();
            case 20:
                return InstamartProduct._childSerializers$_anonymous_$1();
            case 21:
                return ItemCustomization._childSerializers$_anonymous_();
            case 22:
                return ListingVariantInfo._childSerializers$_anonymous_();
            case 23:
                return ListingVariantInfo._childSerializers$_anonymous_$0();
            case 24:
                return LpgCallout._childSerializers$_anonymous_();
            case 25:
                return LpgCallout.LpgType._init_$_anonymous_();
            case 26:
                return MaxSaverPrice._childSerializers$_anonymous_();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Offer._childSerializers$_anonymous_();
            case 28:
                return OfferCallout._childSerializers$_anonymous_();
            default:
                return OfferPanel._childSerializers$_anonymous_();
        }
    }
}
