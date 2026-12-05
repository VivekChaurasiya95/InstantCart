package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.rng.growth.offersfoodbusiness.v1.MovComputationType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MovComputationType movComputationType = (MovComputationType) obj;
        movComputationType.getClass();
        return Intrinsics.e(movComputationType, MovComputationType.MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL.INSTANCE) ? in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType.MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL : in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType.MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE;
    }
}
