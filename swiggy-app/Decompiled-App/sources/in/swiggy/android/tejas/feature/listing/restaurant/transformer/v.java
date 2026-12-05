package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.Fee;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;

/* JADX INFO: loaded from: classes7.dex */
public final class v implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Fee fee = (Fee) obj;
        fee.getClass();
        FeeDetail feeDetail = new FeeDetail();
        feeDetail.mType = fee.getName();
        feeDetail.mFeeCost = fee.getFee();
        return feeDetail;
    }
}
