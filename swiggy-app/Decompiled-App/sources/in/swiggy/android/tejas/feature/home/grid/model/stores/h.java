package in.swiggy.android.tejas.feature.home.grid.model.stores;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends ListingCardEntity {
    private final CTA cta;

    @NotNull
    private final g data;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(g gVar, AnalyticsData analyticsData, CTA cta, String str) {
        super(analyticsData, null, false, null, 14, null);
        str.getClass();
        this.data = gVar;
        this.cta = cta;
        this.widgetId = str;
    }

    public final g a() {
        return this.data;
    }

    public final CTA getCta() {
        return this.cta;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
