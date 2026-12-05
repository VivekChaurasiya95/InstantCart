package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class DealInformationTransformer_Factory implements e {
    private final e badgeTransformerProvider;
    private final e ctaTransformerProvider;
    private final e dineCashPriceTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private DealInformationTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.badgeTransformerProvider = eVar;
        this.ctaTransformerProvider = eVar2;
        this.textInfoV2TransformerProvider = eVar3;
        this.dineCashPriceTransformerProvider = eVar4;
    }

    public static DealInformationTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new DealInformationTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static DealInformationTransformer newInstance(BadgeDataTransformer badgeDataTransformer, c cVar, g gVar, c cVar2) {
        return new DealInformationTransformer(badgeDataTransformer, cVar, gVar, cVar2);
    }

    @Override // javax.inject.a
    public DealInformationTransformer get() {
        return newInstance((BadgeDataTransformer) this.badgeTransformerProvider.get(), (c) this.ctaTransformerProvider.get(), (g) this.textInfoV2TransformerProvider.get(), (c) this.dineCashPriceTransformerProvider.get());
    }
}
