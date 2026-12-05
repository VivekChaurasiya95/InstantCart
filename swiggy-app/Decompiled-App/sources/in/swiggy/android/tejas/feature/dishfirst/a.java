package in.swiggy.android.tejas.feature.dishfirst;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.AddButtonConfiguration;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.DishCollection;
import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import com.swiggy.presentation.food.v2.Style;
import com.swiggy.presentation.food.v2.WidgetType;
import in.swiggy.android.swiggylynx.plugin.cart.h;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.utils.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c addButtonConfigurationTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c styleTransformer;

    public a(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.feature.menu.add_button.a aVar, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.tejas.commons.transformers.c cVar4, in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a aVar2) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.menuItemTransformer = cVar;
        this.restaurantTransformer = cVar2;
        this.addButtonConfigurationTransformer = aVar;
        this.analyticsTransformer = cVar3;
        this.ctaTransformer = cVar4;
        this.styleTransformer = aVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final GridDishFirstSection transform(DishCollection dishCollection) {
        boolean z;
        RestaurantInfo restaurantInfo;
        Analytics analytics;
        Cta cta;
        dishCollection.getClass();
        j jVar = j.INSTANCE;
        WidgetType widget_type = dishCollection.getWidget_type();
        in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetType = in.swiggy.android.tejas.commons.listing.grid.model.WidgetType.WIDGET_TYPE_DISH_FIRST;
        jVar.getClass();
        in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetTypeA = j.a(widget_type, widgetType);
        ArrayList<in.swiggy.android.tejas.commons.feature.dishfirst.a> arrayList = new ArrayList();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.styleTransformer;
        Style style = dishCollection.getStyle();
        if (style == null) {
            style = new Style(null, null, null, false, null, null, null, null, 255, null);
        }
        FavouriteItemStyle favouriteItemStyle = (FavouriteItemStyle) cVar.transform(style);
        Iterator<T> it = dishCollection.getDishes().iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Dish dish = (Dish) it.next();
            boolean hide_restaurant_details = dish.getHide_restaurant_details();
            in.swiggy.android.tejas.commons.transformers.c cVar2 = this.menuItemTransformer;
            DishInfo info = dish.getInfo();
            if (info == null) {
                info = new DishInfo(null, null, null, null, null, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, 0, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, null, null, null, null, 0, null, false, false, null, null, null, null, false, null, null, null, false, null, null, null, null, null, null, false, null, null, null, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, -1, -1, 33554431, null);
            }
            MenuItem menuItem = (MenuItem) cVar2.transform(info);
            in.swiggy.android.tejas.commons.transformers.c cVar3 = this.analyticsTransformer;
            Analytics analytics2 = dish.getAnalytics();
            if (analytics2 == null) {
                analytics2 = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            AnalyticsData analyticsData = (AnalyticsData) cVar3.transform(analytics2);
            in.swiggy.android.tejas.commons.transformers.c cVar4 = this.restaurantTransformer;
            Restaurant restaurant = dish.getRestaurant();
            if (restaurant == null || (restaurantInfo = restaurant.getInfo()) == null) {
                restaurantInfo = new RestaurantInfo(null, null, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, null, 0L, null, null, false, null, null, null, null, null, false, false, null, null, null, false, false, null, null, null, null, false, null, false, false, null, null, null, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, false, null, null, null, null, false, null, null, null, false, false, null, null, null, null, null, null, false, null, -1, -1, -1, -1, 511, null);
            }
            in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant restaurant2 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant) cVar4.transform(restaurantInfo);
            in.swiggy.android.tejas.commons.transformers.c cVar5 = this.analyticsTransformer;
            Restaurant restaurant3 = dish.getRestaurant();
            if (restaurant3 == null || (analytics = restaurant3.getAnalytics()) == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            AnalyticsData analyticsData2 = (AnalyticsData) cVar5.transform(analytics);
            in.swiggy.android.tejas.commons.transformers.c cVar6 = this.ctaTransformer;
            Restaurant restaurant4 = dish.getRestaurant();
            if (restaurant4 == null || (cta = restaurant4.getCta()) == null) {
                cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            CTA cta2 = (CTA) cVar6.transform(cta);
            in.swiggy.android.tejas.commons.transformers.c cVar7 = this.addButtonConfigurationTransformer;
            AddButtonConfiguration add_button_configuration = dish.getAdd_button_configuration();
            if (add_button_configuration == null) {
                add_button_configuration = new AddButtonConfiguration(null, null, false, null, null, 31, null);
            }
            in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration addButtonConfiguration = (in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration) cVar7.transform(add_button_configuration);
            z = dishCollection.getType() != null;
            if (restaurant2 != null && menuItem != null) {
                arrayList.add(new in.swiggy.android.tejas.commons.feature.dishfirst.a(new ListingMenuItem(menuItem, restaurant2, analyticsData, null, addButtonConfiguration, 8, null), cta2, restaurant2.redirectionCta, analyticsData2, hide_restaurant_details, null, !z, 8016));
            }
        }
        c.INSTANCE.getClass();
        GridDishFirstSection.DishFirstMetaInfo dishFirstMetaInfoB = c.b(arrayList, new h(21), new h(22), new h(23), new h(24), new h(25));
        if (!arrayList.isEmpty()) {
            for (in.swiggy.android.tejas.commons.feature.dishfirst.a aVar : arrayList) {
                c cVar8 = c.INSTANCE;
                aVar.getClass();
                List<MenuSpecialItemCategoryTags> list = aVar.getMenuItem().getMenuItem().newSpecialCategoryTags;
                if (list != null && !list.isEmpty()) {
                    z = true;
                    break;
                }
            }
        }
        return new GridDishFirstSection(arrayList, widgetTypeA, z, dishCollection.getTheme(), dishCollection.getCollection_id(), favouriteItemStyle, dishCollection.getType(), null, false, 0, dishCollection.getScroll_identifier(), dishFirstMetaInfoB, null, 4992, null);
    }
}
