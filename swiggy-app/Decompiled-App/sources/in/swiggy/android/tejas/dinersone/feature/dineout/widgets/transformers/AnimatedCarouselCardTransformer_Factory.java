package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.meal.b;

/* JADX INFO: loaded from: classes7.dex */
public final class AnimatedCarouselCardTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e containerAnimationTransformerProvider;
    private final e containerStyleV2TransformerProvider;
    private final e dynamicWidgetTransformerProvider;
    private final e foodReelsTransformerProvider;
    private final e headerTransformerProvider;
    private final e layoutTransformerProvider;
    private final e mealTransformerProvider;

    private AnimatedCarouselCardTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8) {
        this.headerTransformerProvider = eVar;
        this.layoutTransformerProvider = eVar2;
        this.containerStyleV2TransformerProvider = eVar3;
        this.containerAnimationTransformerProvider = eVar4;
        this.dynamicWidgetTransformerProvider = eVar5;
        this.foodReelsTransformerProvider = eVar6;
        this.mealTransformerProvider = eVar7;
        this.analyticsTransformerProvider = eVar8;
    }

    public static AnimatedCarouselCardTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8) {
        return new AnimatedCarouselCardTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8);
    }

    public static AnimatedCarouselCardTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4, c cVar5, c cVar6, b bVar, c cVar7) {
        return new AnimatedCarouselCardTransformer(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, bVar, cVar7);
    }

    @Override // javax.inject.a
    public AnimatedCarouselCardTransformer get() {
        return newInstance((c) this.headerTransformerProvider.get(), (c) this.layoutTransformerProvider.get(), (c) this.containerStyleV2TransformerProvider.get(), (c) this.containerAnimationTransformerProvider.get(), (c) this.dynamicWidgetTransformerProvider.get(), (c) this.foodReelsTransformerProvider.get(), (b) this.mealTransformerProvider.get(), (c) this.analyticsTransformerProvider.get());
    }
}
