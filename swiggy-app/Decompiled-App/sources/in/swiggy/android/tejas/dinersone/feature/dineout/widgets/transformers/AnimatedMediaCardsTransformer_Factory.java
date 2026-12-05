package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.f0;

/* JADX INFO: loaded from: classes7.dex */
public final class AnimatedMediaCardsTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e containerAnimationTransformerProvider;
    private final e ctaTransformerProvider;
    private final e mediaTransformerProvider;
    private final e overlayIconTransformerProvider;
    private final e styleTransformerProvider;
    private final e textInfoTransformerProvider;

    private AnimatedMediaCardsTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7) {
        this.textInfoTransformerProvider = eVar;
        this.ctaTransformerProvider = eVar2;
        this.mediaTransformerProvider = eVar3;
        this.overlayIconTransformerProvider = eVar4;
        this.analyticsTransformerProvider = eVar5;
        this.containerAnimationTransformerProvider = eVar6;
        this.styleTransformerProvider = eVar7;
    }

    public static AnimatedMediaCardsTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7) {
        return new AnimatedMediaCardsTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7);
    }

    public static AnimatedMediaCardsTransformer newInstance(c cVar, c cVar2, MediaTransformer mediaTransformer, f0 f0Var, c cVar3, c cVar4, c cVar5) {
        return new AnimatedMediaCardsTransformer(cVar, cVar2, mediaTransformer, f0Var, cVar3, cVar4, cVar5);
    }

    @Override // javax.inject.a
    public AnimatedMediaCardsTransformer get() {
        return newInstance((c) this.textInfoTransformerProvider.get(), (c) this.ctaTransformerProvider.get(), (MediaTransformer) this.mediaTransformerProvider.get(), (f0) this.overlayIconTransformerProvider.get(), (c) this.analyticsTransformerProvider.get(), (c) this.containerAnimationTransformerProvider.get(), (c) this.styleTransformerProvider.get());
    }
}
