package in.swiggy.android.tejas.commons.feature.listing.grid.transformer.v2;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class CategoryCollectionCardTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e ctaTransformerProvider;
    private final e textStyleTransformerProvider;

    private CategoryCollectionCardTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.textStyleTransformerProvider = eVar;
        this.analyticsTransformerProvider = eVar2;
        this.ctaTransformerProvider = eVar3;
    }

    public static CategoryCollectionCardTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new CategoryCollectionCardTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static CategoryCollectionCardTransformer newInstance(c cVar, c cVar2, c cVar3) {
        return new CategoryCollectionCardTransformer(cVar, cVar2, cVar3);
    }

    @Override // javax.inject.a
    public CategoryCollectionCardTransformer get() {
        return newInstance((c) this.textStyleTransformerProvider.get(), (c) this.analyticsTransformerProvider.get(), (c) this.ctaTransformerProvider.get());
    }
}
