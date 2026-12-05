package in.swiggy.android.tejas.feature.listing.navigation.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.CategorySelection;
import com.swiggy.platform.shared.marketplace.v2.MarketPlaceContext;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c marketPlaceTransformer;

    public a(c cVar, in.swiggy.android.tejas.feature.listing.marketplace.transformer.a aVar) {
        cVar.getClass();
        this.analyticsTransformer = cVar;
        this.marketPlaceTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CategorySelection categorySelection = (CategorySelection) obj;
        categorySelection.getClass();
        String id = categorySelection.getId();
        String title = categorySelection.getTitle();
        String subtitle = categorySelection.getSubtitle();
        String image_id = categorySelection.getImage_id();
        boolean selected = categorySelection.getSelected();
        String item_count = categorySelection.getItem_count();
        c cVar = this.marketPlaceTransformer;
        MarketPlaceContext marketplace_context = categorySelection.getMarketplace_context();
        if (marketplace_context == null) {
            marketplace_context = new MarketPlaceContext(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = new in.swiggy.android.tejas.feature.listing.navigation.model.a(id, title, subtitle, image_id, selected, item_count, (MarketPlace) cVar.transform(marketplace_context));
        c cVar2 = this.analyticsTransformer;
        Analytics analytics = categorySelection.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.feature.listing.navigation.model.b(aVar, (AnalyticsData) cVar2.transform(analytics), categorySelection.getId());
    }
}
