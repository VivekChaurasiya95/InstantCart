package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.DishPersonalizedMarker;
import com.swiggy.presentation.food.v2.OrderedCount;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishOrderedCount;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishPersonalisationMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DishPersonalizedMarker dishPersonalizedMarker = (DishPersonalizedMarker) obj;
        dishPersonalizedMarker.getClass();
        String rating_text = dishPersonalizedMarker.getRating_text();
        OrderedCount ordered_count = dishPersonalizedMarker.getOrdered_count();
        for (DishOrderedCount dishOrderedCount : DishOrderedCount.getEntries()) {
            ordered_count.getClass();
            if (Intrinsics.e(ordered_count instanceof OrderedCount.Unrecognized ? "UNRECOGNIZED" : ordered_count.toString(), dishOrderedCount.name())) {
                return new DishPersonalisationMarker(rating_text, dishOrderedCount);
            }
        }
        dishOrderedCount = DishOrderedCount.ORDERED_COUNT_INVALID;
        return new DishPersonalisationMarker(rating_text, dishOrderedCount);
    }
}
