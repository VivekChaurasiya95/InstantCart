package in.swiggy.android.tejas.commons.feature.dineout.widgets.transformers.bot;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class AIReviewSummaryTransformer_Factory implements e {
    private final e ctaTransformerProvider;
    private final e itemStyleTransformerProvider;
    private final e linearGradientTransformerProvider;
    private final e mediaCardEntityTransformerProvider;
    private final e scrollAnchorTransformerProvider;

    private AIReviewSummaryTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        this.mediaCardEntityTransformerProvider = eVar;
        this.ctaTransformerProvider = eVar2;
        this.linearGradientTransformerProvider = eVar3;
        this.itemStyleTransformerProvider = eVar4;
        this.scrollAnchorTransformerProvider = eVar5;
    }

    public static AIReviewSummaryTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        return new AIReviewSummaryTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5);
    }

    public static AIReviewSummaryTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4, ScrollAnchorTransformer scrollAnchorTransformer) {
        return new AIReviewSummaryTransformer(cVar, cVar2, cVar3, cVar4, scrollAnchorTransformer);
    }

    @Override // javax.inject.a
    public AIReviewSummaryTransformer get() {
        return newInstance((c) this.mediaCardEntityTransformerProvider.get(), (c) this.ctaTransformerProvider.get(), (c) this.linearGradientTransformerProvider.get(), (c) this.itemStyleTransformerProvider.get(), (ScrollAnchorTransformer) this.scrollAnchorTransformerProvider.get());
    }
}
