package in.swiggy.android.widgetitem.dishfirst;

import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79445a;
    public final /* synthetic */ h b;

    public /* synthetic */ e(h hVar, int i2) {
        this.f79445a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f79445a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                return new RestaurantEntity(hVar.f79450a.getRestaurant(), null, null, null, null, null, false, null, null, 510, null);
            case 1:
                in.swiggy.android.analytics.interfaces.a aVarK = hVar.k();
                AnalyticsData analyticsData = hVar.f79451c;
                String screenName = analyticsData.getScreenName();
                Integer position = analyticsData.getPosition();
                Restaurant restaurant = hVar.b;
                String str = restaurant.adTrackingID;
                if (str == null) {
                    str = "";
                }
                String strA = in.swiggy.android.listingkit.analytics.a.a(str, analyticsData.getClickObjectName());
                String value = analyticsData.getValue();
                String str2 = restaurant.adTrackingID;
                String strB = in.swiggy.android.listingkit.analytics.a.b(str2 != null ? str2 : "", analyticsData.getContext());
                String attributionContext = analyticsData.getAttributionContext();
                String str3 = restaurant.mId;
                Integer intOrNull = StringsKt.toIntOrNull(hVar.n);
                Integer numValueOf = Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 9999);
                Integer intOrNull2 = StringsKt.toIntOrNull(hVar.f79457i);
                return new c(aVarK, screenName, position, strA, value, strB, attributionContext, str3, numValueOf, Integer.valueOf(intOrNull2 != null ? intOrNull2.intValue() : 9999));
            case 2:
                androidx.camera.view.c cVar = hVar.f79461m;
                if (cVar != null) {
                    cVar.f1976a = true;
                }
                int i3 = hVar.F.b;
                Lazy lazy = hVar.O;
                if (i3 == 0) {
                    ((in.swiggy.android.dish.dishviewmodels.t) lazy.getF87262a()).a();
                } else {
                    ((in.swiggy.android.dish.dishviewmodels.t) lazy.getF87262a()).c();
                }
                return Unit.f87273a;
            case 3:
                androidx.camera.view.c cVar2 = hVar.f79461m;
                if (cVar2 != null) {
                    cVar2.f1976a = true;
                }
                ((in.swiggy.android.dish.dishviewmodels.t) hVar.O.getF87262a()).b();
                return Unit.f87273a;
            case 4:
                AnalyticsData analyticsData2 = hVar.f79451c;
                return Boolean.valueOf(Intrinsics.e(analyticsData2 != null ? analyticsData2.getScreenName() : null, "menu") && com.payu.otpparser.d.d0(hVar.o));
            case 5:
                return Integer.valueOf(hVar.U0().n(hVar.f79459k ? w.dimen_175dp : in.swiggy.android.commonsui.ui.g.dimen_153dp));
            case 6:
                return Boolean.valueOf(h0.e0(hVar.f79450a.getMenuItem(), hVar.b));
            default:
                return new in.swiggy.android.dish.dishviewmodels.t(hVar, 11);
        }
    }
}
