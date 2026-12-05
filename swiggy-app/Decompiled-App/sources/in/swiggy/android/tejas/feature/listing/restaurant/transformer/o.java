package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.rng.growth.offersfoodbusiness.v1.DiscountCalloutInfo;
import com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx;
import in.swiggy.android.tejas.commons.feature.freedel.FreeDeliveryLogo;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DiscountCalloutInfo discountCalloutInfo = (DiscountCalloutInfo) obj;
        discountCalloutInfo.getClass();
        if (discountCalloutInfo.equals(new DiscountCalloutInfo(null, null, null, 7, null)) || (StringsKt.T(discountCalloutInfo.getMessage()) && discountCalloutInfo.getLogo_ctx() == null)) {
            return null;
        }
        String message = discountCalloutInfo.getMessage();
        LogoCtx logo_ctx = discountCalloutInfo.getLogo_ctx();
        String text = logo_ctx != null ? logo_ctx.getText() : null;
        if (text == null) {
            text = "";
        }
        LogoCtx logo_ctx2 = discountCalloutInfo.getLogo_ctx();
        String logo = logo_ctx2 != null ? logo_ctx2.getLogo() : null;
        return new in.swiggy.android.tejas.commons.feature.freedel.DiscountCalloutInfo(message, new FreeDeliveryLogo(text, logo != null ? logo : ""));
    }
}
