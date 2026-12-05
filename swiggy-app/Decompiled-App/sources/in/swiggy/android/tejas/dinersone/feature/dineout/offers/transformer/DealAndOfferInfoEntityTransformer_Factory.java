package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class DealAndOfferInfoEntityTransformer_Factory implements e {
    private final e dealAndOfferInfoTransformerProvider;
    private final e scrollAnchorTransformerProvider;

    private DealAndOfferInfoEntityTransformer_Factory(e eVar, e eVar2) {
        this.dealAndOfferInfoTransformerProvider = eVar;
        this.scrollAnchorTransformerProvider = eVar2;
    }

    public static DealAndOfferInfoEntityTransformer_Factory create(e eVar, e eVar2) {
        return new DealAndOfferInfoEntityTransformer_Factory(eVar, eVar2);
    }

    public static DealAndOfferInfoEntityTransformer newInstance(c cVar, ScrollAnchorTransformer scrollAnchorTransformer) {
        return new DealAndOfferInfoEntityTransformer(cVar, scrollAnchorTransformer);
    }

    @Override // javax.inject.a
    public DealAndOfferInfoEntityTransformer get() {
        return newInstance((c) this.dealAndOfferInfoTransformerProvider.get(), (ScrollAnchorTransformer) this.scrollAnchorTransformerProvider.get());
    }
}
