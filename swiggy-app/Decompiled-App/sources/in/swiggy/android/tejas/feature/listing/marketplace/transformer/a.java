package in.swiggy.android.tejas.feature.listing.marketplace.transformer;

import com.swiggy.platform.shared.marketplace.v2.MarketPlaceContext;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MarketPlaceContext marketPlaceContext = (MarketPlaceContext) obj;
        marketPlaceContext.getClass();
        if (Intrinsics.e(marketPlaceContext, new MarketPlaceContext(null, null, null, 7, null))) {
            return null;
        }
        return new MarketPlace(marketPlaceContext.getMarketplace_id(), marketPlaceContext.getBusiness_line_id());
    }
}
