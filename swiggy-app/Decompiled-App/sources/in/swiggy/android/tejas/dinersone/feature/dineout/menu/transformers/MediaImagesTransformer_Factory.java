package in.swiggy.android.tejas.dinersone.feature.dineout.menu.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class MediaImagesTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e containerStyleV2TransformerProvider;
    private final e ctaTransformerProvider;
    private final e gridThemeTransformerProvider;
    private final e mediaTransformerProvider;

    private MediaImagesTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        this.mediaTransformerProvider = eVar;
        this.analyticsTransformerProvider = eVar2;
        this.gridThemeTransformerProvider = eVar3;
        this.containerStyleV2TransformerProvider = eVar4;
        this.ctaTransformerProvider = eVar5;
    }

    public static MediaImagesTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        return new MediaImagesTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5);
    }

    public static MediaImagesTransformer newInstance(c cVar, c cVar2, c cVar3, ContainerStyleV2Transformer containerStyleV2Transformer, c cVar4) {
        return new MediaImagesTransformer(cVar, cVar2, cVar3, containerStyleV2Transformer, cVar4);
    }

    @Override // javax.inject.a
    public MediaImagesTransformer get() {
        return newInstance((c) this.mediaTransformerProvider.get(), (c) this.analyticsTransformerProvider.get(), (c) this.gridThemeTransformerProvider.get(), (ContainerStyleV2Transformer) this.containerStyleV2TransformerProvider.get(), (c) this.ctaTransformerProvider.get());
    }
}
