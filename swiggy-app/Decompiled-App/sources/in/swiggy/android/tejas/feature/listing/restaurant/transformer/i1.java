package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx;
import com.swiggy.rng.growth.offersfoodbusiness.v1.LoyaltyDiscoverPresentationInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class i1 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = (LoyaltyDiscoverPresentationInfo) obj;
        loyaltyDiscoverPresentationInfo.getClass();
        if (loyaltyDiscoverPresentationInfo.equals(new LoyaltyDiscoverPresentationInfo(null, null, null, null, null, null, null, null, 255, null)) || (StringsKt.T(loyaltyDiscoverPresentationInfo.getNon_swiggy_one_freedel_message()) && StringsKt.T(loyaltyDiscoverPresentationInfo.getOffer_sub_text()) && StringsKt.T(loyaltyDiscoverPresentationInfo.getFreedel_message()) && StringsKt.T(loyaltyDiscoverPresentationInfo.getExclusive_offer_message()))) {
            return null;
        }
        String freedel_message = loyaltyDiscoverPresentationInfo.getFreedel_message();
        String exclusive_offer_message = loyaltyDiscoverPresentationInfo.getExclusive_offer_message();
        String offer_sub_text = loyaltyDiscoverPresentationInfo.getOffer_sub_text();
        Integer numValueOf = Integer.valueOf(loyaltyDiscoverPresentationInfo.getBadge_type().getF27146a());
        LogoCtx logo_ctx = loyaltyDiscoverPresentationInfo.getLogo_ctx();
        String text = logo_ctx != null ? logo_ctx.getText() : null;
        if (text == null) {
            text = "";
        }
        LogoCtx logo_ctx2 = loyaltyDiscoverPresentationInfo.getLogo_ctx();
        String logo = logo_ctx2 != null ? logo_ctx2.getLogo() : null;
        return new SwiggyOneInfo(freedel_message, exclusive_offer_message, offer_sub_text, numValueOf, new SwiggyOneLogo(text, logo != null ? logo : ""), loyaltyDiscoverPresentationInfo.getNon_swiggy_one_freedel_message());
    }
}
