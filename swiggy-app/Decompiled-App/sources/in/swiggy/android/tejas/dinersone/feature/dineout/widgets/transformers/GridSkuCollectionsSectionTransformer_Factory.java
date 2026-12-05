package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class GridSkuCollectionsSectionTransformer_Factory implements e {
    private final e skuTransformerProvider;
    private final e styleTransformerProvider;
    private final e vendorInfoTransformerProvider;

    private GridSkuCollectionsSectionTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.skuTransformerProvider = eVar;
        this.styleTransformerProvider = eVar2;
        this.vendorInfoTransformerProvider = eVar3;
    }

    public static GridSkuCollectionsSectionTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new GridSkuCollectionsSectionTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static GridSkuCollectionsSectionTransformer newInstance(SkuTransformer skuTransformer, c cVar, VendorInfoTransformer vendorInfoTransformer) {
        return new GridSkuCollectionsSectionTransformer(skuTransformer, cVar, vendorInfoTransformer);
    }

    @Override // javax.inject.a
    public GridSkuCollectionsSectionTransformer get() {
        return newInstance((SkuTransformer) this.skuTransformerProvider.get(), (c) this.styleTransformerProvider.get(), (VendorInfoTransformer) this.vendorInfoTransformerProvider.get());
    }
}
