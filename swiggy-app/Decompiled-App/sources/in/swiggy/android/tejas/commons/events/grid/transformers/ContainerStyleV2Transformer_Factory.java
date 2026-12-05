package in.swiggy.android.tejas.commons.events.grid.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.gradient.a;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.widgets.transformers.NudgeChevronTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class ContainerStyleV2Transformer_Factory implements e {
    private final e backgroundTransformerProvider;
    private final e favouriteItemStyleTransformerProvider;
    private final e gradientStyleTransformerProvider;
    private final e marginTransformerProvider;
    private final e nudgeChevronTransformerProvider;
    private final e paddingTransformerProvider;

    private ContainerStyleV2Transformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6) {
        this.paddingTransformerProvider = eVar;
        this.marginTransformerProvider = eVar2;
        this.backgroundTransformerProvider = eVar3;
        this.favouriteItemStyleTransformerProvider = eVar4;
        this.nudgeChevronTransformerProvider = eVar5;
        this.gradientStyleTransformerProvider = eVar6;
    }

    public static ContainerStyleV2Transformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6) {
        return new ContainerStyleV2Transformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6);
    }

    public static ContainerStyleV2Transformer newInstance(GridPaddingTransformer gridPaddingTransformer, c cVar, c cVar2, c cVar3, NudgeChevronTransformer nudgeChevronTransformer, a aVar) {
        return new ContainerStyleV2Transformer(gridPaddingTransformer, cVar, cVar2, cVar3, nudgeChevronTransformer, aVar);
    }

    @Override // javax.inject.a
    public ContainerStyleV2Transformer get() {
        return newInstance((GridPaddingTransformer) this.paddingTransformerProvider.get(), (c) this.marginTransformerProvider.get(), (c) this.backgroundTransformerProvider.get(), (c) this.favouriteItemStyleTransformerProvider.get(), (NudgeChevronTransformer) this.nudgeChevronTransformerProvider.get(), (a) this.gradientStyleTransformerProvider.get());
    }
}
