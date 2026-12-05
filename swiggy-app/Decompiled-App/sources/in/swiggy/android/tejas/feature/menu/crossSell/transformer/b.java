package in.swiggy.android.tejas.feature.menu.crossSell.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.presentation.food.v2.CrossSellPerItem;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.EnrichedItem;
import com.swiggy.presentation.food.v2.RawCrossSellItems;
import com.swiggy.presentation.food.v2.RawItem;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c menuItemTransformer;

    @NotNull
    private final c restaurantTransformer;

    public b(c cVar, c cVar2, c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.menuItemTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.restaurantTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.menu.crossSell.model.b transform(CrossSellPerItem crossSellPerItem) {
        DishInfo dishInfo;
        Analytics analytics;
        RestaurantInfo restaurantInfo;
        Restaurant restaurant;
        crossSellPerItem.getClass();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (String str : crossSellPerItem.getCross_sell_map().keySet()) {
            ArrayList arrayList = new ArrayList();
            RawCrossSellItems rawCrossSellItems = crossSellPerItem.getCross_sell_map().get(str);
            if (rawCrossSellItems != null) {
                Iterator<T> it = rawCrossSellItems.getRaw_child_items().iterator();
                while (it.hasNext()) {
                    arrayList.add(((RawItem) it.next()).getId());
                }
            }
            map.put(str, arrayList);
        }
        for (String str2 : crossSellPerItem.getEnriched_items_map().keySet()) {
            EnrichedItem enrichedItem = crossSellPerItem.getEnriched_items_map().get(str2);
            if (enrichedItem != null) {
                c cVar = this.menuItemTransformer;
                Dish dish = enrichedItem.getDish();
                if (dish == null || (dishInfo = dish.getInfo()) == null) {
                    dishInfo = new DishInfo(null, null, null, null, null, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, 0, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, null, null, null, null, 0, null, false, false, null, null, null, null, false, null, null, null, false, null, null, null, null, null, null, false, null, null, null, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, -1, -1, 33554431, null);
                }
                MenuItem menuItem = (MenuItem) cVar.transform(dishInfo);
                c cVar2 = this.analyticsTransformer;
                Dish dish2 = enrichedItem.getDish();
                if (dish2 == null || (analytics = dish2.getAnalytics()) == null) {
                    analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                }
                AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
                c cVar3 = this.restaurantTransformer;
                Dish dish3 = enrichedItem.getDish();
                if (dish3 == null || (restaurant = dish3.getRestaurant()) == null || (restaurantInfo = restaurant.getInfo()) == null) {
                    restaurantInfo = new RestaurantInfo(null, null, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, null, 0L, null, null, false, null, null, null, null, null, false, false, null, null, null, false, false, null, null, null, null, false, null, false, false, null, null, null, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, false, null, null, null, null, false, null, null, null, false, false, null, null, null, null, null, null, false, null, -1, -1, -1, -1, 511, null);
                }
                in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant restaurant2 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant) cVar3.transform(restaurantInfo);
                if (menuItem != null && restaurant2 != null) {
                    map2.put(str2, new ListingMenuItem(menuItem, restaurant2, analyticsData, null, null, 24, null));
                }
            }
        }
        if (map.size() > 0 && map2.size() > 0) {
            return new in.swiggy.android.tejas.feature.menu.crossSell.model.b(map, map2);
        }
        if (map.size() > 0) {
            return new in.swiggy.android.tejas.feature.menu.crossSell.model.b(map, p0.c());
        }
        return null;
    }
}
