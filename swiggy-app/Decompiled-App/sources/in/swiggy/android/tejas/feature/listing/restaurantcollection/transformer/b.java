package in.swiggy.android.tejas.feature.listing.restaurantcollection.transformer;

import com.swiggy.presentation.food.v2.DishGroupCollectionWithCTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.restaurantcollection.model.RestaurantCollectionCtaItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c transformer;

    public b(a aVar) {
        this.transformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DishGroupCollectionWithCTA dishGroupCollectionWithCTA = (DishGroupCollectionWithCTA) obj;
        dishGroupCollectionWithCTA.getClass();
        RestaurantCollectionCtaItem restaurantCollectionCtaItem = (RestaurantCollectionCtaItem) this.transformer.transform(dishGroupCollectionWithCTA);
        if (restaurantCollectionCtaItem != null) {
            return new in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a(restaurantCollectionCtaItem, restaurantCollectionCtaItem.getAnalyticsData());
        }
        return null;
    }
}
