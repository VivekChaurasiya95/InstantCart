package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class NudgeContentTransformer_Factory implements e {
    private final e contentStyleV2TransformerProvider;
    private final e mediaTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private NudgeContentTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.textInfoV2TransformerProvider = eVar;
        this.mediaTransformerProvider = eVar2;
        this.contentStyleV2TransformerProvider = eVar3;
    }

    public static NudgeContentTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new NudgeContentTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static NudgeContentTransformer newInstance(g gVar, MediaTransformer mediaTransformer, ContainerStyleV2Transformer containerStyleV2Transformer) {
        return new NudgeContentTransformer(gVar, mediaTransformer, containerStyleV2Transformer);
    }

    @Override // javax.inject.a
    public NudgeContentTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get(), (MediaTransformer) this.mediaTransformerProvider.get(), (ContainerStyleV2Transformer) this.contentStyleV2TransformerProvider.get());
    }
}
