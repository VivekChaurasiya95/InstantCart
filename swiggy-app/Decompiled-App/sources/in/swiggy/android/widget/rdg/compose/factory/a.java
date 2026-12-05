package in.swiggy.android.widget.rdg.compose.factory;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.BoltMenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.f1;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f76610a;
    public final /* synthetic */ ListingMenuItem b;

    public /* synthetic */ a(c cVar, ListingMenuItem listingMenuItem) {
        this.f76610a = cVar;
        this.b = listingMenuItem;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ListingMenuItem listingMenuItem = this.b;
        MenuItem menuItem = listingMenuItem.getMenuItem();
        String str = menuItem.mId;
        if (str == null) {
            str = "";
        }
        c cVar = this.f76610a;
        int iP = cVar.p(menuItem);
        w.e("c", "RDG cart change dishId=" + str + " quantity=" + iP);
        c0 c0Var = (c0) cVar.r.get(str);
        if (c0Var != null) {
            ((q0) c0Var).l(null, Integer.valueOf(iP));
        }
        if (iP > 0 && cVar.t.remove(str)) {
            b2 b2Var = cVar.f76617g;
            AnalyticsData itemAnalyticsData = listingMenuItem.getItemAnalyticsData();
            if (itemAnalyticsData == null) {
                itemAnalyticsData = cVar.f76613c;
            }
            BoltMenuItemEntity boltMenuItemEntity = new BoltMenuItemEntity(listingMenuItem, itemAnalyticsData, cVar.f76612a.a().a().getCta());
            String str2 = listingMenuItem.getMenuItem().mId;
            str2.getClass();
            MenuScrollConfig menuScrollConfig = listingMenuItem.getMenuItem().menuScrollConfig;
            Restaurant restaurant = cVar.f76623m;
            boltMenuItemEntity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str2, menuScrollConfig, restaurant.redirectionCta, cVar.o, new RestaurantEntity(restaurant, null, null, null, null, null, false, null, null, 510, null), new LinkedHashMap()));
            b2Var.f69854a.a(new f1(boltMenuItemEntity, new RdgComposeViewModel$onMenuItemChanged$2(0, cVar, c.class, "queueSourceAttribution", "queueSourceAttribution()V", 0)));
        }
        return Unit.f87273a;
    }
}
