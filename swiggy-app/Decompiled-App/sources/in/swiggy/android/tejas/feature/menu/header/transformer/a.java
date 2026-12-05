package in.swiggy.android.tejas.feature.menu.header.transformer;

import com.swiggy.presentation.food.v2.ChinHeader;
import com.swiggy.presentation.food.v2.CompactMenuHeader;
import com.swiggy.presentation.food.v2.OfferInfoWithStyle;
import com.swiggy.presentation.food.v2.Restaurant;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.e;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0;
import in.swiggy.android.tejas.feature.menu.header.model.ViewType;
import in.swiggy.android.tejas.feature.menu.header.model.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c chinTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c loudOffersTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c viewTypeTransformer;

    public a(p0 p0Var, in.swiggy.android.tejas.feature.menu.offer.transformer.a aVar, e eVar, d dVar) {
        this.restaurantEntityTransformer = p0Var;
        this.loudOffersTransformer = aVar;
        this.chinTransformer = eVar;
        this.viewTypeTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CompactMenuHeader compactMenuHeader = (CompactMenuHeader) obj;
        compactMenuHeader.getClass();
        if (!Intrinsics.e(compactMenuHeader, new CompactMenuHeader(null, null, null, null, null, null, null, null, null, 511, null))) {
            Restaurant info = compactMenuHeader.getInfo();
            if ((info != null ? info.getInfo() : null) != null) {
                in.swiggy.android.tejas.commons.transformers.c cVar = this.restaurantEntityTransformer;
                Restaurant info2 = compactMenuHeader.getInfo();
                info2.getClass();
                RestaurantEntity restaurantEntity = (RestaurantEntity) cVar.transform(info2);
                if (restaurantEntity != null) {
                    in.swiggy.android.tejas.commons.transformers.c cVar2 = this.loudOffersTransformer;
                    OfferInfoWithStyle offers = compactMenuHeader.getOffers();
                    if (offers == null) {
                        offers = new OfferInfoWithStyle(null, null, null, null, null, 31, null);
                    }
                    in.swiggy.android.tejas.feature.menu.offer.model.a aVar = (in.swiggy.android.tejas.feature.menu.offer.model.a) cVar2.transform(offers);
                    in.swiggy.android.tejas.commons.transformers.c cVar3 = this.chinTransformer;
                    ChinHeader chin_header = compactMenuHeader.getChin_header();
                    if (chin_header == null) {
                        chin_header = new ChinHeader(null, null, null, null, null, 31, null);
                    }
                    in.swiggy.android.tejas.feature.menu.header.model.a aVar2 = (in.swiggy.android.tejas.feature.menu.header.model.a) cVar3.transform(chin_header);
                    in.swiggy.android.tejas.commons.transformers.c cVar4 = this.chinTransformer;
                    ChinHeader chin_header_secondary = compactMenuHeader.getChin_header_secondary();
                    if (chin_header_secondary == null) {
                        chin_header_secondary = new ChinHeader(null, null, null, null, null, 31, null);
                    }
                    return new f(new in.swiggy.android.tejas.feature.menu.header.model.e(restaurantEntity, aVar, aVar2, compactMenuHeader.getBackground_color(), (in.swiggy.android.tejas.feature.menu.header.model.a) cVar4.transform(chin_header_secondary), (ViewType) this.viewTypeTransformer.transform(compactMenuHeader.getView_type())), compactMenuHeader.getId());
                }
            }
        }
        return null;
    }
}
