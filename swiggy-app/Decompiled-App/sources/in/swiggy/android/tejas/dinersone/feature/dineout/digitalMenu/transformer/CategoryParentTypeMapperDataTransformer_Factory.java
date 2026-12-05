package in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class CategoryParentTypeMapperDataTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e containerStyleV2TransformerProvider;
    private final e ctaTransformerProvider;

    private CategoryParentTypeMapperDataTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.containerStyleV2TransformerProvider = eVar;
        this.ctaTransformerProvider = eVar2;
        this.analyticsTransformerProvider = eVar3;
    }

    public static CategoryParentTypeMapperDataTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new CategoryParentTypeMapperDataTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static CategoryParentTypeMapperDataTransformer newInstance(c cVar, c cVar2, AnalyticsTransformer analyticsTransformer) {
        return new CategoryParentTypeMapperDataTransformer(cVar, cVar2, analyticsTransformer);
    }

    @Override // javax.inject.a
    public CategoryParentTypeMapperDataTransformer get() {
        return newInstance((c) this.containerStyleV2TransformerProvider.get(), (c) this.ctaTransformerProvider.get(), (AnalyticsTransformer) this.analyticsTransformerProvider.get());
    }
}
