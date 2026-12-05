package in.swiggy.android.tejas.feature.menu.virtualcombos.tranformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.presentation.food.v2.ComboEntity;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c menuItemTransformer;

    @NotNull
    private final c restaurantTransformer;

    public a(c cVar, c cVar2, c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.menuItemTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.restaurantTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantInfo restaurantInfo;
        ComboEntity comboEntity = (ComboEntity) obj;
        comboEntity.getClass();
        if (Intrinsics.e(comboEntity, new ComboEntity(null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 1023, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Dish dish : comboEntity.getCombo_items()) {
            c cVar = this.menuItemTransformer;
            DishInfo info = dish.getInfo();
            if (info == null) {
                info = new DishInfo(null, null, null, null, null, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, 0, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, null, null, null, null, 0, null, false, false, null, null, null, null, false, null, null, null, false, null, null, null, null, null, null, false, null, null, null, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, -1, -1, 33554431, null);
            }
            MenuItem menuItem = (MenuItem) cVar.transform(info);
            c cVar2 = this.analyticsTransformer;
            Analytics analytics = dish.getAnalytics();
            if (analytics == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
            c cVar3 = this.restaurantTransformer;
            Restaurant restaurant = dish.getRestaurant();
            if (restaurant == null || (restaurantInfo = restaurant.getInfo()) == null) {
                restaurantInfo = new RestaurantInfo(null, null, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, null, 0L, null, null, false, null, null, null, null, null, false, false, null, null, null, false, false, null, null, null, null, false, null, false, false, null, null, null, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, false, null, null, null, null, false, null, null, null, false, false, null, null, null, null, null, null, false, null, -1, -1, -1, -1, 511, null);
            }
            in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant restaurant2 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant) cVar3.transform(restaurantInfo);
            if (menuItem != null && restaurant2 != null) {
                arrayList.add(new ListingMenuItem(menuItem, restaurant2, analyticsData, null, null, 24, null));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = comboEntity.getMenu_filter_ids().iterator();
        while (it.hasNext()) {
            arrayList2.add((String) it.next());
        }
        String name = comboEntity.getName();
        String id = comboEntity.getId();
        String veg_classifier = comboEntity.getVeg_classifier();
        double price = comboEntity.getPrice();
        double final_price = comboEntity.getFinal_price();
        String saving_text = comboEntity.getSaving_text();
        float potential_discounted_price = comboEntity.getPotential_discounted_price();
        Float fValueOf = Float.valueOf(potential_discounted_price);
        if (potential_discounted_price == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fValueOf = null;
        }
        MenuComboItem menuComboItem = new MenuComboItem(name, id, veg_classifier, arrayList, price, final_price, saving_text, fValueOf != null ? Double.valueOf(fValueOf.floatValue()) : null, arrayList2);
        menuComboItem.setNewVegClassifier();
        return new MenuComboEntity(menuComboItem, null, 2, null);
    }
}
