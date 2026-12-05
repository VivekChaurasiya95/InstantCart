package in.swiggy.android.couponlessoffers.ui;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39102a;
    public final /* synthetic */ CouponLessOfferSuccessFragment b;

    public /* synthetic */ a(CouponLessOfferSuccessFragment couponLessOfferSuccessFragment, int i2) {
        this.f39102a = i2;
        this.b = couponLessOfferSuccessFragment;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CouponLessCroutonData couponLessCroutonData;
        int i2 = this.f39102a;
        CouponLessOfferSuccessFragment couponLessOfferSuccessFragment = this.b;
        switch (i2) {
            case 0:
                return CouponLessOfferSuccessFragment.u1(couponLessOfferSuccessFragment);
            default:
                in.swiggy.android.couponlessoffers.viewmodel.a aVar = (in.swiggy.android.couponlessoffers.viewmodel.a) couponLessOfferSuccessFragment.P.getF87262a();
                if (!aVar.f39117f && (couponLessCroutonData = aVar.f39114c) != null) {
                    aVar.f39117f = true;
                    Pair pair = new Pair("bl", "IM");
                    String str = couponLessCroutonData.b;
                    if (str == null) {
                        str = "";
                    }
                    Pair pair2 = new Pair(EntityTileTextContainer.TITLE, str);
                    String str2 = couponLessCroutonData.f39090c;
                    HashMap mapE = p0.e(pair, pair2, new Pair(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, str2 != null ? str2 : ""));
                    String str3 = aVar.f39115d;
                    if (str3 == null) {
                        str3 = "Instamart";
                    } else {
                        if (StringsKt.T(str3)) {
                            str3 = null;
                        }
                        if (str3 == null) {
                            str3 = "Instamart";
                        }
                    }
                    aVar.b.d(aVar.b.v(9999, str3, "click-offer-auto-applied-card", "-", mapE));
                }
                couponLessOfferSuccessFragment.dismissAllowingStateLoss();
                return Unit.f87273a;
        }
    }
}
