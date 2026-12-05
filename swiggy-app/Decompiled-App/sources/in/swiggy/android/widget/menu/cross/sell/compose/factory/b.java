package in.swiggy.android.widget.menu.cross.sell.compose.factory;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantHighlightsEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantHighlightsType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75065a = 1;
    public final Object b;

    public b(d dVar) {
        dVar.getClass();
        this.b = dVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        switch (this.f75065a) {
            case 0:
                return x0.b(q.a(in.swiggy.android.tejas.feature.menu.crossSell.model.a.class));
            default:
                return x0.b(q.a(RestaurantHighlightsEntity.class));
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        int i2 = this.f75065a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                d dVar = (d) obj;
                listingCardEntity.getClass();
                in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.crossSell.model.a ? (in.swiggy.android.tejas.feature.menu.crossSell.model.a) listingCardEntity : null;
                if (aVar == null) {
                    return null;
                }
                dVar.getClass();
                if (!dVar.u) {
                    dVar.o(aVar, hVar);
                }
                return dVar.f75078l;
            default:
                listingCardEntity.getClass();
                RestaurantHighlightsEntity restaurantHighlightsEntity = listingCardEntity instanceof RestaurantHighlightsEntity ? (RestaurantHighlightsEntity) listingCardEntity : null;
                if (restaurantHighlightsEntity == null) {
                    return null;
                }
                RestaurantHighlightsType restaurantHighlightsType = restaurantHighlightsEntity.getData().getRestaurantHighlightsType();
                int i3 = hVar.f69877a;
                String scrollAnchorId = restaurantHighlightsEntity.getScrollAnchorId();
                if (scrollAnchorId == null) {
                    scrollAnchorId = "";
                }
                RequestContextMetadata contextMetadata = restaurantHighlightsEntity.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String str = requestId != null ? requestId : "";
                StringBuilder sbN = androidx.compose.ui.unit.a.n(i3, "do_restaurant_highlights_", "_", scrollAnchorId, "_");
                sbN.append(str);
                String string = sbN.toString();
                RestaurantHighlightsType restaurantHighlightsType2 = RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_EVENT;
                ThemeColorMode themeColorMode = ((d0) obj).e(restaurantHighlightsType == restaurantHighlightsType2 ? BusinessLine.Events : BusinessLine.Dineout, null, hVar.f69878c) == ThemeType.DARK ? ThemeColorMode.Dark : ThemeColorMode.Light;
                return new h0((restaurantHighlightsType == restaurantHighlightsType2 ? new in.swiggy.android.widget.restaurant.highlights.compose.factory.a(string, restaurantHighlightsEntity.getData(), themeColorMode, 1) : new in.swiggy.android.widget.restaurant.highlights.compose.factory.a(string, restaurantHighlightsEntity.getData(), themeColorMode, 0)).b(), null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65534);
        }
    }

    public b(d0 d0Var) {
        d0Var.getClass();
        this.b = d0Var;
    }
}
