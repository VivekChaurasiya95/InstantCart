package in.swiggy.android.tejas.feature.menu.vegfilter.transformer;

import com.swiggy.presentation.food.v2.RestaurantAttributeDescription;
import in.swiggy.android.tejas.feature.menu.vegfilter.model.e;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantAttributeDescription restaurantAttributeDescription = (RestaurantAttributeDescription) obj;
        restaurantAttributeDescription.getClass();
        if (restaurantAttributeDescription.equals(new RestaurantAttributeDescription(null, null, null, null, 15, null))) {
            return null;
        }
        return new e(restaurantAttributeDescription.getIcon(), restaurantAttributeDescription.getTitle(), restaurantAttributeDescription.getText());
    }
}
