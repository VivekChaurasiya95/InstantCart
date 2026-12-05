package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.ApplicableFacets;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ApplicableFacetsEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c applicableFacetsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantTransformer;

    public j(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.tejas.commons.transformers.c cVar4, d dVar) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.menuItemTransformer = cVar;
        this.restaurantTransformer = cVar2;
        this.analyticsTransformer = cVar3;
        this.ctaTransformer = cVar4;
        this.applicableFacetsTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final MenuItemV2Entity transform(Dish dish) {
        Analytics analytics;
        RestaurantInfo restaurantInfo;
        Cta cta;
        String str;
        dish.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.menuItemTransformer;
        DishInfo info = dish.getInfo();
        if (info == null) {
            info = new DishInfo(null, null, null, null, null, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, 0, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, null, null, null, null, 0, null, false, false, null, null, null, null, false, null, null, null, false, null, null, null, null, null, null, false, null, null, null, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, -1, -1, 33554431, null);
        }
        MenuItem menuItem = (MenuItem) cVar.transform(info);
        ApplicableFacets applicable_facets = dish.getApplicable_facets();
        ApplicableFacetsEntity applicableFacetsEntity = applicable_facets != null ? (ApplicableFacetsEntity) this.applicableFacetsTransformer.transform(applicable_facets) : null;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analyticsTransformer;
        Restaurant restaurant = dish.getRestaurant();
        if (restaurant == null || (analytics = restaurant.getAnalytics()) == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.restaurantTransformer;
        Restaurant restaurant2 = dish.getRestaurant();
        if (restaurant2 == null || (restaurantInfo = restaurant2.getInfo()) == null) {
            restaurantInfo = new RestaurantInfo(null, null, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, null, 0L, null, null, false, null, null, null, null, null, false, false, null, null, null, false, false, null, null, null, null, false, null, false, false, null, null, null, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, false, null, null, null, null, false, null, null, null, false, false, null, null, null, null, null, null, false, null, -1, -1, -1, -1, 511, null);
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant restaurant3 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant) cVar3.transform(restaurantInfo);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.analyticsTransformer;
        Analytics analytics2 = dish.getAnalytics();
        if (analytics2 == null) {
            analytics2 = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData2 = (AnalyticsData) cVar4.transform(analytics2);
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.ctaTransformer;
        Restaurant restaurant4 = dish.getRestaurant();
        if (restaurant4 == null || (cta = restaurant4.getCta()) == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar5.transform(cta);
        if (menuItem == null || (str = menuItem.mId) == null) {
            str = "null";
        }
        String str2 = str;
        if (menuItem == null || restaurant3 == null) {
            return null;
        }
        return new MenuItemV2Entity(new ListingMenuItem(menuItem, restaurant3, null, null, null, 28, null), analyticsData, !dish.getHide_restaurant_details(), analyticsData2, cta2, str2, applicableFacetsEntity);
    }
}
