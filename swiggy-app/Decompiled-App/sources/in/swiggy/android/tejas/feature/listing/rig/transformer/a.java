package in.swiggy.android.tejas.feature.listing.rig.transformer;

import com.swiggy.presentation.food.v2.DishGroupViewType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DishGroupViewType dishGroupViewType = (DishGroupViewType) obj;
        dishGroupViewType.getClass();
        if (Intrinsics.e(dishGroupViewType, DishGroupViewType.DISH_GROUP_VIEW_TYPE_INVALID.INSTANCE) || Intrinsics.e(dishGroupViewType, DishGroupViewType.DISH_GROUP_VIEW_TYPE_DEFAULT.INSTANCE)) {
            return in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType.DISH_GROUP_VIEW_TYPE_DEFAULT;
        }
        if (Intrinsics.e(dishGroupViewType, DishGroupViewType.DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL.INSTANCE)) {
            return in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType.DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL;
        }
        if (Intrinsics.e(dishGroupViewType, DishGroupViewType.DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL.INSTANCE)) {
            return in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType.DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL;
        }
        if (Intrinsics.e(dishGroupViewType, DishGroupViewType.DISH_GROUP_VIEW_TYPE_TOING.INSTANCE)) {
            return in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType.DISH_GROUP_VIEW_TYPE_TOING;
        }
        if (Intrinsics.e(dishGroupViewType, DishGroupViewType.DISH_GROUP_VIEW_TYPE_TOING_V2.INSTANCE)) {
            return in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType.DISH_GROUP_VIEW_TYPE_TOING_V2;
        }
        if (Intrinsics.e(dishGroupViewType, DishGroupViewType.DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL.INSTANCE)) {
            return in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType.DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL;
        }
        if (Intrinsics.e(dishGroupViewType, DishGroupViewType.DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL.INSTANCE)) {
            return in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType.DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL;
        }
        if (Intrinsics.e(dishGroupViewType, DishGroupViewType.DISH_GROUP_VIEW_TYPE_REVAMPED.INSTANCE)) {
            return in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType.DISH_GROUP_VIEW_TYPE_REVAMPED;
        }
        return Intrinsics.e(dishGroupViewType, DishGroupViewType.DISH_GROUP_VIEW_TYPE_BIG_RESTAURANT_CARD.INSTANCE) ? in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType.DISH_GROUP_VIEW_TYPE_BIG_CARD : in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType.DISH_GROUP_VIEW_TYPE_DEFAULT;
    }
}
