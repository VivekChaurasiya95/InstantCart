package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.rng.growth.offersfoodbusiness.v1.HeaderTypeV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class z implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        HeaderTypeV2 headerTypeV2 = (HeaderTypeV2) obj;
        headerTypeV2.getClass();
        if (Intrinsics.e(headerTypeV2, HeaderTypeV2.HEADER_TYPE_V2_INVALID.INSTANCE)) {
            return in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2.HEADER_TYPE_V2_INVALID;
        }
        if (Intrinsics.e(headerTypeV2, HeaderTypeV2.HEADER_TYPE_V2_TOP_UP.INSTANCE)) {
            return in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2.HEADER_TYPE_V2_TOP_UP;
        }
        if (Intrinsics.e(headerTypeV2, HeaderTypeV2.HEADER_TYPE_V2_FINAL_PRICE.INSTANCE)) {
            return in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2.HEADER_TYPE_V2_FINAL_PRICE;
        }
        if (Intrinsics.e(headerTypeV2, HeaderTypeV2.HEADER_TYPE_V2_FREEBIE.INSTANCE)) {
            return in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2.HEADER_TYPE_V2_FREEBIE;
        }
        if (Intrinsics.e(headerTypeV2, HeaderTypeV2.HEADER_TYPE_V2_FREE_DELIVERY.INSTANCE)) {
            return in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2.HEADER_TYPE_V2_FREE_DELIVERY;
        }
        if (Intrinsics.e(headerTypeV2, HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO.INSTANCE)) {
            return in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO;
        }
        return Intrinsics.e(headerTypeV2, HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT.INSTANCE) ? in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT : in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2.HEADER_TYPE_V2_INVALID;
    }
}
