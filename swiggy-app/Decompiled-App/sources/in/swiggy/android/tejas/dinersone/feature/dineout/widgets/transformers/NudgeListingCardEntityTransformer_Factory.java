package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class NudgeListingCardEntityTransformer_Factory implements e {
    private final e nudgeTransformerProvider;

    private NudgeListingCardEntityTransformer_Factory(e eVar) {
        this.nudgeTransformerProvider = eVar;
    }

    public static NudgeListingCardEntityTransformer_Factory create(e eVar) {
        return new NudgeListingCardEntityTransformer_Factory(eVar);
    }

    public static NudgeListingCardEntityTransformer newInstance(NudgeTransformer nudgeTransformer) {
        return new NudgeListingCardEntityTransformer(nudgeTransformer);
    }

    @Override // javax.inject.a
    public NudgeListingCardEntityTransformer get() {
        return newInstance((NudgeTransformer) this.nudgeTransformerProvider.get());
    }
}
