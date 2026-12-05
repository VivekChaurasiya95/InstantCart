package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.presentation.food.v2.DineoutRestaurant;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionCardData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionItemData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionStyle;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallFlatTileData;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.x;
import kotlin.collections.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final f bigTileTransformer;

    @NotNull
    private final q flatTileTransformer;

    @NotNull
    private final j styleTransformer;

    public l(q qVar, f fVar, j jVar) {
        this.flatTileTransformer = qVar;
        this.bigTileTransformer = fVar;
        this.styleTransformer = jVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DineoutRestaurant dineoutRestaurant = (DineoutRestaurant) obj;
        dineoutRestaurant.getClass();
        DineoutRestaurantSmallFlatTileData dineoutRestaurantSmallFlatTileDataTransform = this.flatTileTransformer.transform(dineoutRestaurant);
        DineoutRestaurantBigTileData dineoutRestaurantBigTileDataTransform = this.bigTileTransformer.transform(dineoutRestaurant);
        if (dineoutRestaurantSmallFlatTileDataTransform == null && dineoutRestaurantBigTileDataTransform == null) {
            return null;
        }
        j jVar = this.styleTransformer;
        jVar.getClass();
        DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyleA = jVar.a(dineoutRestaurant.getStyle());
        List listV = x.v(new DineoutRestaurantCollectionItemData[]{dineoutRestaurantSmallFlatTileDataTransform != null ? new DineoutRestaurantCollectionItemData.SmallFlat(dineoutRestaurantSmallFlatTileDataTransform, dineoutRestaurantCollectionStyleA) : null, dineoutRestaurantBigTileDataTransform != null ? new DineoutRestaurantCollectionItemData.Large(dineoutRestaurantBigTileDataTransform, dineoutRestaurantCollectionStyleA) : null});
        return new DineoutRestaurantCollectionEntity(new DineoutRestaurantCollectionData(null, false, null, null, listV, a0.k(dineoutRestaurantSmallFlatTileDataTransform), a0.k(dineoutRestaurantBigTileDataTransform), null, null, z.c(new DineoutRestaurantCollectionCardData(null, null, null, listV, a0.k(dineoutRestaurantSmallFlatTileDataTransform), a0.k(dineoutRestaurantBigTileDataTransform), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 1991, null)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3471, null), null, 2, null);
    }
}
