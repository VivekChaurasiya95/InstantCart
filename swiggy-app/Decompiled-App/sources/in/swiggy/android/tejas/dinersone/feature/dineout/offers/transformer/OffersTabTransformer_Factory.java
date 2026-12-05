package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class OffersTabTransformer_Factory implements e {
    private final e offersInfoTransformerProvider;
    private final e segmentInfoTransformerProvider;

    private OffersTabTransformer_Factory(e eVar, e eVar2) {
        this.segmentInfoTransformerProvider = eVar;
        this.offersInfoTransformerProvider = eVar2;
    }

    public static OffersTabTransformer_Factory create(e eVar, e eVar2) {
        return new OffersTabTransformer_Factory(eVar, eVar2);
    }

    public static OffersTabTransformer newInstance(c cVar, c cVar2) {
        return new OffersTabTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public OffersTabTransformer get() {
        return newInstance((c) this.segmentInfoTransformerProvider.get(), (c) this.offersInfoTransformerProvider.get());
    }
}
