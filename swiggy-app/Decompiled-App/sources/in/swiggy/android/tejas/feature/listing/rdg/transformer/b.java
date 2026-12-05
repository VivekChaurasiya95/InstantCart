package in.swiggy.android.tejas.feature.listing.rdg.transformer;

import com.facebook.appevents.ml.g;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.DishGroup;
import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.HeaderAction;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RestaurantDishGroup;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c headerActionTransformer;

    @NotNull
    private final c menuItemTransformer;

    @NotNull
    private final c restaurantTransformer;

    public b(c cVar, c cVar2, c cVar3, c cVar4, in.swiggy.android.tejas.feature.listing.rig.transformer.headerAction.a aVar) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.menuItemTransformer = cVar;
        this.restaurantTransformer = cVar2;
        this.analyticsTransformer = cVar3;
        this.ctaTransformer = cVar4;
        this.headerActionTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantInfo restaurantInfo;
        Analytics analytics;
        WidgetType widgetTypeValueOf;
        Cta cta;
        boolean z;
        Cta cta2;
        HeaderAction headerAction;
        Restaurant restaurant;
        List<Dish> dishes;
        Restaurant restaurant2;
        Restaurant restaurant3;
        Restaurant restaurant4;
        RestaurantDishGroup restaurantDishGroup = (RestaurantDishGroup) obj;
        restaurantDishGroup.getClass();
        c cVar = this.restaurantTransformer;
        DishGroup dish_group = restaurantDishGroup.getDish_group();
        if (dish_group == null || (restaurant4 = dish_group.getRestaurant()) == null || (restaurantInfo = restaurant4.getInfo()) == null) {
            restaurantInfo = new RestaurantInfo(null, null, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, null, 0L, null, null, false, null, null, null, null, null, false, false, null, null, null, false, false, null, null, null, null, false, null, false, false, null, null, null, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, false, null, null, null, null, false, null, null, null, false, false, null, null, null, null, null, null, false, null, -1, -1, -1, -1, 511, null);
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant restaurant5 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant) cVar.transform(restaurantInfo);
        c cVar2 = this.analyticsTransformer;
        DishGroup dish_group2 = restaurantDishGroup.getDish_group();
        if (dish_group2 == null || (restaurant3 = dish_group2.getRestaurant()) == null || (analytics = restaurant3.getAnalytics()) == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
        try {
            widgetTypeValueOf = WidgetType.valueOf(g.D(restaurantDishGroup.getWidget_type()));
        } catch (Exception unused) {
            widgetTypeValueOf = WidgetType.INVALID;
        }
        WidgetType widgetType = widgetTypeValueOf;
        if (restaurant5 == null) {
            return null;
        }
        c cVar3 = this.ctaTransformer;
        DishGroup dish_group3 = restaurantDishGroup.getDish_group();
        if (dish_group3 == null || (restaurant2 = dish_group3.getRestaurant()) == null || (cta = restaurant2.getCta()) == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        restaurant5.redirectionCta = (CTA) cVar3.transform(cta);
        ArrayList arrayList = new ArrayList();
        DishGroup dish_group4 = restaurantDishGroup.getDish_group();
        if (dish_group4 == null || (dishes = dish_group4.getDishes()) == null) {
            z = false;
        } else {
            z = false;
            for (Dish dish : dishes) {
                c cVar4 = this.menuItemTransformer;
                DishInfo info = dish.getInfo();
                if (info == null) {
                    info = new DishInfo(null, null, null, null, null, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, 0, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, null, null, null, null, 0, null, false, false, null, null, null, null, false, null, null, null, false, null, null, null, null, null, null, false, null, null, null, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, -1, -1, 33554431, null);
                }
                MenuItem menuItem = (MenuItem) cVar4.transform(info);
                c cVar5 = this.analyticsTransformer;
                Analytics analytics2 = dish.getAnalytics();
                if (analytics2 == null) {
                    analytics2 = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                }
                AnalyticsData analyticsData2 = (AnalyticsData) cVar5.transform(analytics2);
                if (menuItem != null) {
                    arrayList.add(new ListingMenuItem(menuItem, restaurant5, analyticsData2, null, null, 24, null));
                }
                List<MenuSpecialItemCategoryTags> list = menuItem != null ? menuItem.newSpecialCategoryTags : null;
                if (list != null && !list.isEmpty()) {
                    z = true;
                }
            }
        }
        c cVar6 = this.ctaTransformer;
        DishGroup dish_group5 = restaurantDishGroup.getDish_group();
        if (dish_group5 == null || (restaurant = dish_group5.getRestaurant()) == null || (cta2 = restaurant.getCta()) == null) {
            cta2 = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta3 = (CTA) cVar6.transform(cta2);
        c cVar7 = this.headerActionTransformer;
        DishGroup dish_group6 = restaurantDishGroup.getDish_group();
        if (dish_group6 == null || (headerAction = dish_group6.getHeader_action()) == null) {
            headerAction = new HeaderAction(null, null, null, 7, null);
        }
        RIGItem rIGItem = new RIGItem(arrayList, restaurant5, cta3, analyticsData, null, false, null, null, null, new ExploreEntity("", EmptyList.f87280a, null), (in.swiggy.android.tejas.feature.listing.rig.model.HeaderAction) cVar7.transform(headerAction), z, 496);
        DishGroup dish_group7 = restaurantDishGroup.getDish_group();
        String id = dish_group7 != null ? dish_group7.getId() : null;
        return new in.swiggy.android.tejas.feature.listing.rdg.model.b(rIGItem, widgetType, id == null ? "" : id);
    }
}
