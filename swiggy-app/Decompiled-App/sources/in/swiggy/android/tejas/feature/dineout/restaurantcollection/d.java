package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.presentation.food.v2.DineoutRestaurant;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final f bigTileTransformer;

    public d(f fVar) {
        this.bigTileTransformer = fVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DineoutRestaurant dineoutRestaurant = (DineoutRestaurant) obj;
        dineoutRestaurant.getClass();
        DineoutRestaurantBigTileData dineoutRestaurantBigTileDataTransform = this.bigTileTransformer.transform(dineoutRestaurant);
        if (dineoutRestaurantBigTileDataTransform == null) {
            return null;
        }
        return new DineoutRestaurantBigTileEntity(dineoutRestaurantBigTileDataTransform, dineoutRestaurantBigTileDataTransform.getAnalyticsData());
    }
}
