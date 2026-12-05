package in.swiggy.android.tejas.feature.listing.collection.transformers;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.Collection;
import com.swiggy.gandalf.widgets.v2.GroupingInfo;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.ItemCategory;
import com.swiggy.presentation.food.v2.NestedItemCategory;
import com.swiggy.presentation.food.v2.Restaurant;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemCategoryTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuEntityV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c nestedItemCategoryTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantEntityTransformer;

    @NotNull
    private final dagger.a searchResultEntityFactory;

    public d(dagger.a aVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, p0 p0Var, in.swiggy.android.tejas.feature.listing.dish.transformer.j jVar) {
        aVar.getClass();
        cVar.getClass();
        cVar2.getClass();
        this.searchResultEntityFactory = aVar;
        this.itemCategoryTransformer = cVar;
        this.nestedItemCategoryTransformer = cVar2;
        this.restaurantEntityTransformer = p0Var;
        this.menuEntityV2Transformer = jVar;
    }

    public static Restaurant b(Collection collection) {
        Card card;
        GroupingInfo group_by = collection.getGroup_by();
        AnyMessage card2 = (group_by == null || (card = group_by.getCard()) == null) ? null : card.getCard();
        if ((card2 != null ? (Restaurant) card2.unpackOrNull(Restaurant.ADAPTER) : null) != null) {
            return (Restaurant) card2.unpack(Restaurant.ADAPTER);
        }
        return null;
    }

    public final void a(List list, Collection collection) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
                in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVarB = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity).b();
                Restaurant restaurantB = b(collection);
                cVarB.l(restaurantB != null ? (RestaurantEntity) this.restaurantEntityTransformer.transform(restaurantB) : null);
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
                in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVarC = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity).c();
                Restaurant restaurantB2 = b(collection);
                cVarC.l(restaurantB2 != null ? (RestaurantEntity) this.restaurantEntityTransformer.transform(restaurantB2) : null);
            }
        }
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ItemCategory itemCategory;
        List list;
        NestedItemCategory nestedItemCategory;
        List list2;
        Dish dish;
        Card card;
        Collection collection = (Collection) obj;
        collection.getClass();
        ArrayList arrayList = new ArrayList();
        if (collection.getTitle().length() > 0 && !collection.getCards().isEmpty()) {
            arrayList.add(new in.swiggy.android.tejas.feature.listing.collection.model.b(new in.swiggy.android.tejas.feature.listing.collection.model.a(collection.getTitle(), collection.getHighlight_pre_string(), collection.getHighlight_post_string()), collection.getId()));
        }
        for (Card card2 : collection.getCards()) {
            AnyMessage card3 = card2.getCard();
            if ((card3 != null ? (ItemCategory) card3.unpackOrNull(ItemCategory.ADAPTER) : null) != null) {
                AnyMessage card4 = card2.getCard();
                if (card4 != null && (itemCategory = (ItemCategory) card4.unpackOrNull(ItemCategory.ADAPTER)) != null && (list = (List) this.itemCategoryTransformer.transform(itemCategory)) != null) {
                    a(list, collection);
                    arrayList.addAll(list);
                }
            } else {
                AnyMessage card5 = card2.getCard();
                if ((card5 != null ? (NestedItemCategory) card5.unpackOrNull(NestedItemCategory.ADAPTER) : null) != null) {
                    AnyMessage card6 = card2.getCard();
                    if (card6 != null && (nestedItemCategory = (NestedItemCategory) card6.unpack(NestedItemCategory.ADAPTER)) != null && (list2 = (List) this.nestedItemCategoryTransformer.transform(nestedItemCategory)) != null) {
                        a(list2, collection);
                        arrayList.addAll(list2);
                    }
                } else {
                    AnyMessage card7 = card2.getCard();
                    if ((card7 != null ? (Dish) card7.unpackOrNull(Dish.ADAPTER) : null) != null) {
                        AnyMessage card8 = card2.getCard();
                        if (card8 == null || (dish = (Dish) card8.unpack(Dish.ADAPTER)) == null) {
                            dish = new Dish(null, null, null, false, false, false, null, null, null, null, 1023, null);
                        }
                        GroupingInfo group_by = collection.getGroup_by();
                        AnyMessage card9 = (group_by == null || (card = group_by.getCard()) == null) ? null : card.getCard();
                        if ((card9 != null ? (Restaurant) card9.unpackOrNull(Restaurant.ADAPTER) : null) != null) {
                            Restaurant restaurant = (Restaurant) card9.unpack(Restaurant.ADAPTER);
                            DishInfo info = dish.getInfo();
                            Analytics analytics = dish.getAnalytics();
                            dish = new Dish(info, analytics == null ? new Analytics(null, null, null, null, null, null, null, 0, null, 511, null) : analytics, restaurant, dish.getHide_restaurant_details(), false, false, null, null, null, null, 1008, null);
                        }
                        MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) this.menuEntityV2Transformer.transform(dish);
                        if (menuItemV2Entity != null) {
                            arrayList.add(menuItemV2Entity);
                        }
                    } else {
                        List list3 = (List) ((in.swiggy.android.tejas.commons.transformers.c) this.searchResultEntityFactory.get()).transform(card2);
                        if (list3 != null) {
                            arrayList.addAll(list3);
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
