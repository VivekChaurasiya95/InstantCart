package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.TradeCampaignHeader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j1 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TradeCampaignHeader tradeCampaignHeader = (TradeCampaignHeader) obj;
        tradeCampaignHeader.getClass();
        if (Intrinsics.e(tradeCampaignHeader, new TradeCampaignHeader(null, null, null, null, null, 31, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.TradeCampaignHeader tradeCampaignHeader2 = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.TradeCampaignHeader();
        tradeCampaignHeader2.mHeader = tradeCampaignHeader.getHeader_();
        tradeCampaignHeader2.mDescription = tradeCampaignHeader.getDescription();
        tradeCampaignHeader2.mDiscountType = tradeCampaignHeader.getDiscount_type();
        return tradeCampaignHeader2;
    }
}
