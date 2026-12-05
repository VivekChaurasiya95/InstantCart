package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.gradient.a;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class DealAndOfferInfoTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e dayWiseOfferInfoTransformerProvider;
    private final e gradientStyleTransformerProvider;
    private final e gridFooterTransformerProvider;
    private final e headerStylingTransformerProvider;

    private DealAndOfferInfoTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        this.dayWiseOfferInfoTransformerProvider = eVar;
        this.gradientStyleTransformerProvider = eVar2;
        this.headerStylingTransformerProvider = eVar3;
        this.gridFooterTransformerProvider = eVar4;
        this.analyticsTransformerProvider = eVar5;
    }

    public static DealAndOfferInfoTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        return new DealAndOfferInfoTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5);
    }

    public static DealAndOfferInfoTransformer newInstance(c cVar, a aVar, c cVar2, in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer.a aVar2, AnalyticsTransformer analyticsTransformer) {
        return new DealAndOfferInfoTransformer(cVar, aVar, cVar2, aVar2, analyticsTransformer);
    }

    @Override // javax.inject.a
    public DealAndOfferInfoTransformer get() {
        return newInstance((c) this.dayWiseOfferInfoTransformerProvider.get(), (a) this.gradientStyleTransformerProvider.get(), (c) this.headerStylingTransformerProvider.get(), (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer.a) this.gridFooterTransformerProvider.get(), (AnalyticsTransformer) this.analyticsTransformerProvider.get());
    }
}
