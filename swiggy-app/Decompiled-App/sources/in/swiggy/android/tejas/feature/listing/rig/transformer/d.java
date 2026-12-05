package in.swiggy.android.tejas.feature.listing.rig.transformer;

import com.swiggy.presentation.food.v2.DishSRPOfferVariantType;
import in.swiggy.android.tejas.feature.listing.rig.model.SRPOfferVariantType;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SRPOfferVariantType sRPOfferVariantTypeValueOf;
        DishSRPOfferVariantType dishSRPOfferVariantType = (DishSRPOfferVariantType) obj;
        dishSRPOfferVariantType.getClass();
        try {
            sRPOfferVariantTypeValueOf = SRPOfferVariantType.valueOf(dishSRPOfferVariantType instanceof DishSRPOfferVariantType.Unrecognized ? "UNRECOGNIZED" : dishSRPOfferVariantType.toString());
        } catch (Exception unused) {
            sRPOfferVariantTypeValueOf = SRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_INVALID;
        }
        return sRPOfferVariantTypeValueOf == SRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_INVALID ? SRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT : sRPOfferVariantTypeValueOf;
    }
}
