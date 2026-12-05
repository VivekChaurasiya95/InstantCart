package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class DealTransformer_Factory implements e {
    private final e ctaTransformerProvider;
    private final e nudgeTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private DealTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.ctaTransformerProvider = eVar;
        this.textInfoV2TransformerProvider = eVar2;
        this.nudgeTransformerProvider = eVar3;
    }

    public static DealTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new DealTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static DealTransformer newInstance(c cVar, g gVar, NudgeTransformer nudgeTransformer) {
        return new DealTransformer(cVar, gVar, nudgeTransformer);
    }

    @Override // javax.inject.a
    public DealTransformer get() {
        return newInstance((c) this.ctaTransformerProvider.get(), (g) this.textInfoV2TransformerProvider.get(), (NudgeTransformer) this.nudgeTransformerProvider.get());
    }
}
