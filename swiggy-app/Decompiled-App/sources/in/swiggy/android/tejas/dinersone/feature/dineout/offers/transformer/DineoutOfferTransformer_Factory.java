package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.b;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class DineoutOfferTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e ctaTransformerProvider;
    private final e dynamicTooltipTransformerProvider;
    private final e fontTransformerProvider;
    private final e logoCtxTransformerProvider;
    private final e textInfoTransformerProvider;
    private final e textInfoV2TransformerProvider;
    private final e tncTransformerProvider;

    private DineoutOfferTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8) {
        this.analyticsTransformerProvider = eVar;
        this.logoCtxTransformerProvider = eVar2;
        this.ctaTransformerProvider = eVar3;
        this.tncTransformerProvider = eVar4;
        this.textInfoTransformerProvider = eVar5;
        this.textInfoV2TransformerProvider = eVar6;
        this.dynamicTooltipTransformerProvider = eVar7;
        this.fontTransformerProvider = eVar8;
    }

    public static DineoutOfferTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8) {
        return new DineoutOfferTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8);
    }

    public static DineoutOfferTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4, c cVar5, g gVar, b bVar, c cVar6) {
        return new DineoutOfferTransformer(cVar, cVar2, cVar3, cVar4, cVar5, gVar, bVar, cVar6);
    }

    @Override // javax.inject.a
    public DineoutOfferTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get(), (c) this.logoCtxTransformerProvider.get(), (c) this.ctaTransformerProvider.get(), (c) this.tncTransformerProvider.get(), (c) this.textInfoTransformerProvider.get(), (g) this.textInfoV2TransformerProvider.get(), (b) this.dynamicTooltipTransformerProvider.get(), (c) this.fontTransformerProvider.get());
    }
}
