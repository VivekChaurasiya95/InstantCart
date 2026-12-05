package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.RatingTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class SkuInfoTransformer_Factory implements e {
    private final e categoryTypeTransformerProvider;
    private final e dealInformationTransformerProvider;
    private final e mediaTransformerProvider;
    private final e ratingTransformerProvider;
    private final e textInfoV2TransformerProvider;
    private final e vendorInfoTransformerProvider;

    private SkuInfoTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6) {
        this.textInfoV2TransformerProvider = eVar;
        this.mediaTransformerProvider = eVar2;
        this.dealInformationTransformerProvider = eVar3;
        this.vendorInfoTransformerProvider = eVar4;
        this.categoryTypeTransformerProvider = eVar5;
        this.ratingTransformerProvider = eVar6;
    }

    public static SkuInfoTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6) {
        return new SkuInfoTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6);
    }

    public static SkuInfoTransformer newInstance(g gVar, MediaTransformer mediaTransformer, DealInformationTransformer dealInformationTransformer, VendorInfoTransformer vendorInfoTransformer, CategoryTransformer categoryTransformer, RatingTransformer ratingTransformer) {
        return new SkuInfoTransformer(gVar, mediaTransformer, dealInformationTransformer, vendorInfoTransformer, categoryTransformer, ratingTransformer);
    }

    @Override // javax.inject.a
    public SkuInfoTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get(), (MediaTransformer) this.mediaTransformerProvider.get(), (DealInformationTransformer) this.dealInformationTransformerProvider.get(), (VendorInfoTransformer) this.vendorInfoTransformerProvider.get(), (CategoryTransformer) this.categoryTypeTransformerProvider.get(), (RatingTransformer) this.ratingTransformerProvider.get());
    }
}
