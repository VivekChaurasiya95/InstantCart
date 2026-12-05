package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.discoverycarts;

import com.google.type.Money;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.presentation.food.v2.Cart;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.MarkerComms;
import com.swiggy.presentation.food.v2.SimilarCartCollection;
import com.swiggy.presentation.food.v2.TextMessage;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDiscoveryCartSection;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.dish.transformer.j;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c accessibilityTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c markerCommsTransformer;

    @NotNull
    private final j menuEntityTransformer;

    @NotNull
    private final c moneyTransformer;

    @NotNull
    private final p0 restaurantEntityTransformer;

    public a(j jVar, p0 p0Var, in.swiggy.android.tejas.feature.discovery.guidedshopping.transformer.a aVar, c cVar, c cVar2, in.swiggy.android.tejas.generic.a aVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.menuEntityTransformer = jVar;
        this.restaurantEntityTransformer = p0Var;
        this.markerCommsTransformer = aVar;
        this.ctaTransformer = cVar;
        this.accessibilityTransformer = cVar2;
        this.moneyTransformer = aVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        WidgetType widgetType;
        Restaurant restaurant;
        MenuItem menuItem;
        ListingMenuItem data;
        SimilarCartCollection similarCartCollection = (SimilarCartCollection) obj;
        similarCartCollection.getClass();
        if (Intrinsics.e(similarCartCollection, new SimilarCartCollection(null, null, null, null, null, null, null, null, 255, null))) {
            return null;
        }
        List<Cart> similar_cart = similarCartCollection.getSimilar_cart();
        ArrayList arrayList = new ArrayList(b0.q(similar_cart, 10));
        for (Cart cart : similar_cart) {
            List<Dish> dishes = cart.getDishes();
            ArrayList arrayList2 = new ArrayList(b0.q(dishes, 10));
            Iterator<T> it = dishes.iterator();
            while (it.hasNext()) {
                MenuItemV2Entity menuItemV2EntityTransform = this.menuEntityTransformer.transform((Dish) it.next());
                if (menuItemV2EntityTransform == null || (data = menuItemV2EntityTransform.getData()) == null || (menuItem = data.getMenuItem()) == null) {
                    menuItem = new MenuItem();
                }
                arrayList2.add(menuItem);
            }
            c cVar = this.markerCommsTransformer;
            MarkerComms explanation = cart.getExplanation();
            if (explanation == null) {
                explanation = new MarkerComms(null, null, null, null, 15, null);
            }
            in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MarkerComms markerComms = (in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MarkerComms) cVar.transform(explanation);
            in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MarkerComms markerComms2 = markerComms == null ? new in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MarkerComms("", "", "", "", "", "") : markerComms;
            p0 p0Var = this.restaurantEntityTransformer;
            com.swiggy.presentation.food.v2.Restaurant restaurant2 = cart.getRestaurant();
            if (restaurant2 == null) {
                restaurant2 = new com.swiggy.presentation.food.v2.Restaurant(null, null, null, null, null, null, null, null, null, 511, null);
            }
            RestaurantEntity restaurantEntityTransform = p0Var.transform(restaurant2);
            if (restaurantEntityTransform == null || (restaurant = restaurantEntityTransform.getData()) == null) {
                restaurant = new Restaurant();
            }
            AnalyticsData analyticsData = restaurantEntityTransform != null ? restaurantEntityTransform.getAnalyticsData() : null;
            Integer numValueOf = Integer.valueOf(cart.getItems_count());
            c cVar2 = this.moneyTransformer;
            Money items_total_price = cart.getItems_total_price();
            if (items_total_price == null) {
                items_total_price = new Money(null, 0L, 0, null, 15, null);
            }
            in.swiggy.android.tejas.generic.datamodel.a aVar = (in.swiggy.android.tejas.generic.datamodel.a) cVar2.transform(items_total_price);
            Long lValueOf = aVar != null ? Long.valueOf(aVar.a()) : null;
            c cVar3 = this.accessibilityTransformer;
            ImageInfoLayoutCard.Accessibility accessibility = cart.getAccessibility();
            if (accessibility == null) {
                accessibility = new ImageInfoLayoutCard.Accessibility(null, null, null, 7, null);
            }
            arrayList.add(new ItemCollectionModel(restaurant, arrayList2, markerComms2, analyticsData, numValueOf, lValueOf, (AccessibilityData) cVar3.transform(accessibility), null, null, null, null, 1920, null));
        }
        com.swiggy.presentation.food.v2.WidgetType widget_type = similarCartCollection.getWidget_type();
        if (Intrinsics.e(widget_type, com.swiggy.presentation.food.v2.WidgetType.WIDGET_TYPE_CART_COMPARISON.INSTANCE)) {
            widgetType = WidgetType.WIDGET_TYPE_RECOMMENDED_CARTS;
        } else if (Intrinsics.e(widget_type, com.swiggy.presentation.food.v2.WidgetType.WIDGET_TYPE_DISCOVERY_CART.INSTANCE)) {
            widgetType = WidgetType.WIDGET_TYPE_DISCOVERY_CARTS;
        } else if (Intrinsics.e(widget_type, com.swiggy.presentation.food.v2.WidgetType.WIDGET_TYPE_DISH_FIRST.INSTANCE)) {
            widgetType = WidgetType.WIDGET_TYPE_DISH_FIRST;
        } else {
            widgetType = Intrinsics.e(widget_type, com.swiggy.presentation.food.v2.WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE.INSTANCE) ? WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE : WidgetType.INVALID;
        }
        WidgetType widgetType2 = widgetType;
        String collection_id = similarCartCollection.getCollection_id();
        String theme = similarCartCollection.getTheme();
        c cVar4 = this.ctaTransformer;
        Cta cta = similarCartCollection.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar4.transform(cta);
        TextMessage cart_comms = similarCartCollection.getCart_comms();
        String text = cart_comms != null ? cart_comms.getText() : null;
        if (text == null) {
            text = "";
        }
        GridDiscoveryCartSection gridDiscoveryCartSection = new GridDiscoveryCartSection(arrayList, theme, collection_id, widgetType2, text, cta2);
        gridDiscoveryCartSection.setTitle(similarCartCollection.getTitle());
        return gridDiscoveryCartSection;
    }
}
