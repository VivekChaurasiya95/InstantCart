package in.swiggy.android.tejas.feature.discovery;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.ItemCollection;
import com.swiggy.presentation.food.v2.ItemCollectionWidget;
import com.swiggy.presentation.food.v2.ItemsSection;
import com.swiggy.presentation.food.v2.MarkerComms;
import com.swiggy.presentation.food.v2.TextMessage;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MenuItemsWithSectionTitle;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.dish.transformer.j;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.multicreative.a itemStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c markerCommsTransformer;

    @NotNull
    private final j menuEntityTransformer;

    @NotNull
    private final p0 restaurantEntityTransformer;

    public d(j jVar, p0 p0Var, in.swiggy.android.tejas.feature.discovery.guidedshopping.transformer.a aVar, in.swiggy.android.tejas.feature.home.transformers.multicreative.a aVar2) {
        this.menuEntityTransformer = jVar;
        this.restaurantEntityTransformer = p0Var;
        this.markerCommsTransformer = aVar;
        this.itemStyleTransformer = aVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.ArrayList] */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final c transform(ItemCollectionWidget itemCollectionWidget) {
        WidgetType widgetType;
        ?? arrayList;
        Restaurant restaurant;
        TextMessage title;
        List<Dish> dishes;
        MenuItem menuItem;
        ListingMenuItem data;
        MenuItem menuItem2;
        ListingMenuItem data2;
        itemCollectionWidget.getClass();
        c cVar = null;
        ItemCollectionModel itemCollectionModel = null;
        for (ItemCollection itemCollection : itemCollectionWidget.getItem_collection()) {
            List<Dish> dishes2 = itemCollection.getDishes();
            ArrayList arrayList2 = new ArrayList(b0.q(dishes2, 10));
            Iterator it = dishes2.iterator();
            while (it.hasNext()) {
                MenuItemV2Entity menuItemV2EntityTransform = this.menuEntityTransformer.transform((Dish) it.next());
                if (menuItemV2EntityTransform == null || (data2 = menuItemV2EntityTransform.getData()) == null || (menuItem2 = data2.getMenuItem()) == null) {
                    menuItem2 = new MenuItem();
                }
                arrayList2.add(menuItem2);
            }
            in.swiggy.android.tejas.commons.transformers.c cVar2 = this.markerCommsTransformer;
            MarkerComms explanation = itemCollection.getExplanation();
            if (explanation == null) {
                explanation = new MarkerComms(null, null, null, null, 15, null);
            }
            in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MarkerComms markerComms = (in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MarkerComms) cVar2.transform(explanation);
            in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MarkerComms markerComms2 = markerComms == null ? new in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MarkerComms("", "", "", "", "", "") : markerComms;
            p0 p0Var = this.restaurantEntityTransformer;
            com.swiggy.presentation.food.v2.Restaurant restaurant2 = itemCollection.getRestaurant();
            if (restaurant2 == null) {
                restaurant2 = new com.swiggy.presentation.food.v2.Restaurant(null, null, null, null, null, null, null, null, null, 511, null);
            }
            RestaurantEntity restaurantEntityTransform = p0Var.transform(restaurant2);
            ItemsSection unavailable_dishes = itemCollection.getUnavailable_dishes();
            if (unavailable_dishes == null || (dishes = unavailable_dishes.getDishes()) == null) {
                arrayList = 0;
            } else {
                List<Dish> list = dishes;
                arrayList = new ArrayList(b0.q(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    MenuItemV2Entity menuItemV2EntityTransform2 = this.menuEntityTransformer.transform((Dish) it2.next());
                    if (menuItemV2EntityTransform2 == null || (data = menuItemV2EntityTransform2.getData()) == null || (menuItem = data.getMenuItem()) == null) {
                        menuItem = new MenuItem();
                    }
                    arrayList.add(menuItem);
                }
            }
            ItemsSection unavailable_dishes2 = itemCollection.getUnavailable_dishes();
            String text = (unavailable_dishes2 == null || (title = unavailable_dishes2.getTitle()) == null) ? null : title.getText();
            if (text == null) {
                text = "";
            }
            if (arrayList == 0) {
                arrayList = EmptyList.f87280a;
            }
            MenuItemsWithSectionTitle menuItemsWithSectionTitle = new MenuItemsWithSectionTitle(text, arrayList);
            if (restaurantEntityTransform == null || (restaurant = restaurantEntityTransform.getData()) == null) {
                restaurant = new Restaurant();
            }
            itemCollectionModel = new ItemCollectionModel(restaurant, arrayList2, markerComms2, null, null, null, null, menuItemsWithSectionTitle, Integer.valueOf(itemCollectionWidget.getCollapse_threshold()), restaurantEntityTransform != null ? restaurantEntityTransform.getCta() : null, itemCollectionWidget.getWidget_id(), 120, null);
        }
        if (itemCollectionModel != null) {
            com.swiggy.presentation.food.v2.WidgetType widget_type = itemCollectionWidget.getWidget_type();
            if (Intrinsics.e(widget_type, com.swiggy.presentation.food.v2.WidgetType.WIDGET_TYPE_QUICKS_ITEM_COLLECTION.INSTANCE)) {
                widgetType = WidgetType.WIDGET_TYPE_QUICKS;
            } else if (Intrinsics.e(widget_type, com.swiggy.presentation.food.v2.WidgetType.WIDGET_TYPE_DISH_FIRST.INSTANCE)) {
                widgetType = WidgetType.WIDGET_TYPE_DISH_FIRST;
            } else {
                widgetType = Intrinsics.e(widget_type, com.swiggy.presentation.food.v2.WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE.INSTANCE) ? WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE : WidgetType.INVALID;
            }
            in.swiggy.android.tejas.feature.home.transformers.multicreative.a aVar = this.itemStyleTransformer;
            ImageInfoLayoutCard.ItemStyle style = itemCollectionWidget.getStyle();
            if (style == null) {
                style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
            }
            aVar.getClass();
            cVar = new c(itemCollectionModel, widgetType, in.swiggy.android.tejas.feature.home.transformers.multicreative.a.a(style));
        }
        return cVar;
    }
}
