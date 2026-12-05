package in.swiggy.android.widget.rxcards.viewmodels.rig;

import androidx.compose.foundation.pager.h0;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78086a;
    public final /* synthetic */ p b;

    public /* synthetic */ n(p pVar, int i2) {
        this.f78086a = i2;
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        String clickObjectName;
        int i2 = this.f78086a;
        p pVar = this.b;
        switch (i2) {
            case 0:
                ListingMenuItem listingMenuItem = pVar.f78088a;
                AnalyticsData analyticsData = pVar.f78089c;
                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                    clickObjectName = "click_mux_widget_item";
                }
                pVar.i(analyticsData != null ? analyticsData.getPosition() : null, clickObjectName);
                int iC0 = pVar.b().c0(listingMenuItem.getMenuItem());
                in.swiggy.android.dishkit.interfaces.a aVar = pVar.f78092f;
                if (aVar != null) {
                    aVar.F(listingMenuItem, null, pVar.f78089c, (224 & 64) != 0 ? null : pVar.o, pVar.b, null, (224 & 32) != 0 ? new in.swiggy.android.discovery.utils.cache.c(19) : new h0(pVar, iC0, 25), (224 & 128) != 0 ? false : false);
                }
                return Unit.f87273a;
            case 1:
                return Integer.valueOf(pVar.u.n(in.swiggy.android.widget.rxcards.c.horizontal_toing_dish_item_image_card_width_default_v2));
            case 2:
                return Integer.valueOf(pVar.u.n(in.swiggy.android.widget.rxcards.c.horizontal_toing_dish_item_image_card_height_default));
            case 3:
                ((in.swiggy.android.dish.dishviewmodels.t) pVar.I.getF87262a()).b();
                return Unit.f87273a;
            case 4:
                Lazy lazy = pVar.I;
                Integer num = (Integer) pVar.C.b;
                if (num != null && num.intValue() == 0) {
                    ((in.swiggy.android.dish.dishviewmodels.t) lazy.getF87262a()).a();
                } else {
                    ((in.swiggy.android.dish.dishviewmodels.t) lazy.getF87262a()).c();
                }
                return Unit.f87273a;
            case 5:
                String str = pVar.b.adTrackingID;
                return (str == null || StringsKt.T(str)) ? "impression_mux_widget_item" : "impression_mux_widget_item-ad";
            case 6:
                in.swiggy.android.mvvm.services.k kVar = pVar.u;
                return new in.swiggy.dls.common_component_kit.model.l(kVar.n(in.swiggy.android.dls.h.dimen_6dp), kVar.n(in.swiggy.android.dls.h.dimen_6dp), 10);
            case 7:
                return new in.swiggy.android.dish.dishviewmodels.t(pVar, 10);
            default:
                RestaurantEntity restaurantEntity = new RestaurantEntity(pVar.f78088a.getRestaurant(), null, null, null, null, null, false, null, null, 510, null);
                restaurantEntity.setContextMetadata(pVar.f78099m);
                return restaurantEntity;
        }
    }
}
