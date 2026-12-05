package in.swiggy.android.widget.rxcards.viewmodels.rig;

import androidx.compose.foundation.pager.h0;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78073a;
    public final /* synthetic */ m b;

    public /* synthetic */ k(m mVar, int i2) {
        this.f78073a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f78073a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                String str = mVar.b.adTrackingID;
                return (str == null || StringsKt.T(str)) ? "impression_mux_widget_item" : "impression_mux_widget_item-ad";
            case 1:
                ListingMenuItem listingMenuItem = mVar.f78074a;
                AnalyticsData analyticsData = mVar.f78075c;
                String clickObjectName = analyticsData.getClickObjectName();
                if (clickObjectName == null) {
                    clickObjectName = "click_mux_widget_item";
                }
                mVar.f(analyticsData.getPosition(), clickObjectName);
                int iC0 = mVar.a().c0(listingMenuItem.getMenuItem());
                in.swiggy.android.dishkit.interfaces.a aVar = mVar.f78078f;
                if (aVar != null) {
                    aVar.F(listingMenuItem, null, analyticsData, (224 & 64) != 0 ? null : mVar.o, mVar.b, null, (224 & 32) != 0 ? new in.swiggy.android.discovery.utils.cache.c(19) : new h0(mVar, iC0, 24), (224 & 128) != 0 ? false : false);
                }
                return Unit.f87273a;
            case 2:
                ((in.swiggy.android.dish.dishviewmodels.t) mVar.H.getF87262a()).b();
                return Unit.f87273a;
            case 3:
                Lazy lazy = mVar.H;
                Integer num = (Integer) mVar.B.b;
                if (num != null && num.intValue() == 0) {
                    ((in.swiggy.android.dish.dishviewmodels.t) lazy.getF87262a()).a();
                } else {
                    ((in.swiggy.android.dish.dishviewmodels.t) lazy.getF87262a()).c();
                }
                return Unit.f87273a;
            case 4:
                in.swiggy.android.mvvm.services.k kVar = mVar.t;
                return new in.swiggy.dls.common_component_kit.model.l(kVar.n(in.swiggy.android.dls.h.dimen_6dp), kVar.n(in.swiggy.android.dls.h.dimen_6dp), 10);
            case 5:
                return new in.swiggy.android.dish.dishviewmodels.t(mVar, 9);
            case 6:
                RestaurantEntity restaurantEntity = new RestaurantEntity(mVar.f78074a.getRestaurant(), null, null, null, null, null, false, null, null, 510, null);
                restaurantEntity.setContextMetadata(mVar.f78085m);
                return restaurantEntity;
            case 7:
                return Integer.valueOf(mVar.t.n(in.swiggy.android.widget.rxcards.c.horizontal_toing_dish_item_image_card_width_default));
            default:
                return Integer.valueOf(mVar.t.n(in.swiggy.android.widget.rxcards.c.horizontal_toing_dish_item_image_card_height_default));
        }
    }
}
