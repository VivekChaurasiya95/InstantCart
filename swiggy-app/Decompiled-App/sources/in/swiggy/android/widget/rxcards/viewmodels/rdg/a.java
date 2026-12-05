package in.swiggy.android.widget.rxcards.viewmodels.rdg;

import androidx.compose.foundation.pager.h0;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78012a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f78012a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String clickObjectName;
        int iN;
        int i2 = this.f78012a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                ListingMenuItem listingMenuItem = bVar.f78019a;
                AnalyticsData analyticsData = bVar.f78020c;
                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                    clickObjectName = "click_mux_widget_item";
                }
                bVar.o(clickObjectName, bVar.p0, String.valueOf(bVar.c0), String.valueOf(bVar.A0));
                int iC0 = bVar.d().c0(listingMenuItem.getMenuItem());
                in.swiggy.android.dishkit.interfaces.a aVar = bVar.Z;
                if (aVar != null) {
                    aVar.F(listingMenuItem, null, bVar.f78020c, (224 & 64) != 0 ? null : null, bVar.b, null, (224 & 32) != 0 ? new in.swiggy.android.discovery.utils.cache.c(19) : new h0(bVar, iC0, 21), (224 & 128) != 0 ? false : false);
                }
                return Unit.f87273a;
            case 1:
                iN = bVar.u.n(in.swiggy.android.widget.rxcards.c.horizontal_toing_dish_item_image_card_width_default);
                break;
            case 2:
                iN = bVar.u.n(in.swiggy.android.widget.rxcards.c.horizontal_toing_dish_item_image_card_height_default);
                break;
            default:
                in.swiggy.android.mvvm.services.k kVar = bVar.u;
                return new in.swiggy.dls.common_component_kit.model.l(kVar.n(in.swiggy.android.dls.h.dimen_6dp), kVar.n(in.swiggy.android.dls.h.dimen_6dp), 10);
        }
        return Integer.valueOf(iN);
    }
}
