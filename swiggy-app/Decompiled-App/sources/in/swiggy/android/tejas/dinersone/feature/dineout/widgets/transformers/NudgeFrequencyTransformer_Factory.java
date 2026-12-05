package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class NudgeFrequencyTransformer_Factory implements e {
    private final e frequencyCappingTransformerProvider;

    private NudgeFrequencyTransformer_Factory(e eVar) {
        this.frequencyCappingTransformerProvider = eVar;
    }

    public static NudgeFrequencyTransformer_Factory create(e eVar) {
        return new NudgeFrequencyTransformer_Factory(eVar);
    }

    public static NudgeFrequencyTransformer newInstance(c cVar) {
        return new NudgeFrequencyTransformer(cVar);
    }

    @Override // javax.inject.a
    public NudgeFrequencyTransformer get() {
        return newInstance((c) this.frequencyCappingTransformerProvider.get());
    }
}
