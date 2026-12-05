package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class DayWiseOfferInfoTransformer_Factory implements e {
    private final e offerInfoTransformerProvider;
    private final e segmentInfoTransformerProvider;
    private final e tabsOfferInfoTransformerProvider;

    private DayWiseOfferInfoTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.segmentInfoTransformerProvider = eVar;
        this.tabsOfferInfoTransformerProvider = eVar2;
        this.offerInfoTransformerProvider = eVar3;
    }

    public static DayWiseOfferInfoTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new DayWiseOfferInfoTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static DayWiseOfferInfoTransformer newInstance(c cVar, c cVar2, c cVar3) {
        return new DayWiseOfferInfoTransformer(cVar, cVar2, cVar3);
    }

    @Override // javax.inject.a
    public DayWiseOfferInfoTransformer get() {
        return newInstance((c) this.segmentInfoTransformerProvider.get(), (c) this.tabsOfferInfoTransformerProvider.get(), (c) this.offerInfoTransformerProvider.get());
    }
}
