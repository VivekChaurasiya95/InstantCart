package in.swiggy.android.dish.impl;

import in.swiggy.android.dochatbot.viewmodels.f;
import in.swiggy.android.food.pageviewmodels.d;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.dishkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43726a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f43727c;

    public b(a aVar, in.swiggy.android.menu.impl.a aVar2) {
        this.f43726a = 1;
        aVar.getClass();
        aVar2.getClass();
        this.b = aVar2;
        this.f43727c = new in.swiggy.android.dodigitalmenu.navigator.b(this, 0);
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final void F(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        int i2 = this.f43726a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                listingMenuItem.getClass();
                restaurant.getClass();
                function0.getClass();
                ((d) obj).invoke(new in.swiggy.android.dishkit.model.a(listingMenuItem.getMenuItem(), restaurant, analyticsData, function0, listingMenuItem.getAddButtonConfiguration(), z));
                break;
            default:
                listingMenuItem.getClass();
                restaurant.getClass();
                function0.getClass();
                ((in.swiggy.android.menu.impl.a) obj).e("DoDigitalMenuFragment", listingMenuItem.getMenuItem(), restaurant, analyticsData, new f(7), false);
                break;
        }
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final Function1 L2() {
        int i2 = this.f43726a;
        Function1 function1 = this.f43727c;
        switch (i2) {
            case 0:
                return (in.swiggy.android.dinersone.ui.scenes.a) function1;
            default:
                return (in.swiggy.android.dodigitalmenu.navigator.b) function1;
        }
    }

    public b(d dVar) {
        this.f43726a = 0;
        this.b = dVar;
        this.f43727c = new in.swiggy.android.dinersone.ui.scenes.a(this, 16);
    }
}
