package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NudgeTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class CtaListEntityTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e ctaInfoTransformerProvider;
    private final e ctaListStateTransformerProvider;
    private final e ctaListTypeTransformerProvider;
    private final e gridThemeTransformerProvider;
    private final e nudgeTransformerProvider;
    private final e scrollAnchorTransformerProvider;
    private final e textInfoTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private CtaListEntityTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8, e eVar9) {
        this.ctaInfoTransformerProvider = eVar;
        this.textInfoTransformerProvider = eVar2;
        this.textInfoV2TransformerProvider = eVar3;
        this.analyticsTransformerProvider = eVar4;
        this.gridThemeTransformerProvider = eVar5;
        this.scrollAnchorTransformerProvider = eVar6;
        this.nudgeTransformerProvider = eVar7;
        this.ctaListTypeTransformerProvider = eVar8;
        this.ctaListStateTransformerProvider = eVar9;
    }

    public static CtaListEntityTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8, e eVar9) {
        return new CtaListEntityTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9);
    }

    public static CtaListEntityTransformer newInstance(CtaTransformer ctaTransformer, c cVar, c cVar2, c cVar3, c cVar4, ScrollAnchorTransformer scrollAnchorTransformer, NudgeTransformer nudgeTransformer, c cVar5, c cVar6) {
        return new CtaListEntityTransformer(ctaTransformer, cVar, cVar2, cVar3, cVar4, scrollAnchorTransformer, nudgeTransformer, cVar5, cVar6);
    }

    @Override // javax.inject.a
    public CtaListEntityTransformer get() {
        return newInstance((CtaTransformer) this.ctaInfoTransformerProvider.get(), (c) this.textInfoTransformerProvider.get(), (c) this.textInfoV2TransformerProvider.get(), (c) this.analyticsTransformerProvider.get(), (c) this.gridThemeTransformerProvider.get(), (ScrollAnchorTransformer) this.scrollAnchorTransformerProvider.get(), (NudgeTransformer) this.nudgeTransformerProvider.get(), (c) this.ctaListTypeTransformerProvider.get(), (c) this.ctaListStateTransformerProvider.get());
    }
}
