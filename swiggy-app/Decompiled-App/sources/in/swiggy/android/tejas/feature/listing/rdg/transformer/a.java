package in.swiggy.android.tejas.feature.listing.rdg.transformer;

import com.swiggy.presentation.food.v2.RestaurantDishGroup;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c transformer;

    public a(b bVar) {
        this.transformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantDishGroup restaurantDishGroup = (RestaurantDishGroup) obj;
        restaurantDishGroup.getClass();
        in.swiggy.android.tejas.feature.listing.rdg.model.b bVar = (in.swiggy.android.tejas.feature.listing.rdg.model.b) this.transformer.transform(restaurantDishGroup);
        if (bVar != null) {
            return new in.swiggy.android.tejas.feature.listing.rdg.model.a(bVar, bVar.b());
        }
        return null;
    }
}
