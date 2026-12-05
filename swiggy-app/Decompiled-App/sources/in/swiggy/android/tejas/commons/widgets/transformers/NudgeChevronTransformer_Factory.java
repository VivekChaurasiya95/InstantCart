package in.swiggy.android.tejas.commons.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.reminderWidgetV2.transformer.CreativePositionTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class NudgeChevronTransformer_Factory implements e {
    private final e chevronTypeTransformerProvider;
    private final e creativePositionTransformerProvider;

    private NudgeChevronTransformer_Factory(e eVar, e eVar2) {
        this.chevronTypeTransformerProvider = eVar;
        this.creativePositionTransformerProvider = eVar2;
    }

    public static NudgeChevronTransformer_Factory create(e eVar, e eVar2) {
        return new NudgeChevronTransformer_Factory(eVar, eVar2);
    }

    public static NudgeChevronTransformer newInstance(ChevronTypeTransformer chevronTypeTransformer, CreativePositionTransformer creativePositionTransformer) {
        return new NudgeChevronTransformer(chevronTypeTransformer, creativePositionTransformer);
    }

    @Override // javax.inject.a
    public NudgeChevronTransformer get() {
        return newInstance((ChevronTypeTransformer) this.chevronTypeTransformerProvider.get(), (CreativePositionTransformer) this.creativePositionTransformerProvider.get());
    }
}
