package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridScrollDotIndicatorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NudgeTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class OffersInfoTransformer_Factory implements e {
    private final e autoscrollTransformerProvider;
    private final e dineoutOfferTransformerProvider;
    private final e gridScrollDotIndicatorTransformerProvider;
    private final e nudgeTransformerProvider;

    private OffersInfoTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.gridScrollDotIndicatorTransformerProvider = eVar;
        this.autoscrollTransformerProvider = eVar2;
        this.dineoutOfferTransformerProvider = eVar3;
        this.nudgeTransformerProvider = eVar4;
    }

    public static OffersInfoTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new OffersInfoTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static OffersInfoTransformer newInstance(GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer, c cVar, c cVar2, NudgeTransformer nudgeTransformer) {
        return new OffersInfoTransformer(gridScrollDotIndicatorTransformer, cVar, cVar2, nudgeTransformer);
    }

    @Override // javax.inject.a
    public OffersInfoTransformer get() {
        return newInstance((GridScrollDotIndicatorTransformer) this.gridScrollDotIndicatorTransformerProvider.get(), (c) this.autoscrollTransformerProvider.get(), (c) this.dineoutOfferTransformerProvider.get(), (NudgeTransformer) this.nudgeTransformerProvider.get());
    }
}
