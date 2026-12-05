package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.presentation.food.v2.DineoutRestaurant;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final t smallTileTransformer;

    public r(t tVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.smallTileTransformer = tVar;
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DineoutRestaurant dineoutRestaurant = (DineoutRestaurant) obj;
        dineoutRestaurant.getClass();
        DineoutRestaurantSmallTileData dineoutRestaurantSmallTileDataTransform = this.smallTileTransformer.transform(dineoutRestaurant);
        if (dineoutRestaurantSmallTileDataTransform == null) {
            return null;
        }
        Analytics analytics = dineoutRestaurant.getAnalytics();
        return new DineoutRestaurantSmallTileEntity(dineoutRestaurantSmallTileDataTransform, analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null);
    }
}
