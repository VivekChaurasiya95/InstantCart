package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class NudgeTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e ctaTransformerProvider;
    private final e nudgeContentTransformerProvider;
    private final e nudgeFrequencyTransformerProvider;

    private NudgeTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.nudgeContentTransformerProvider = eVar;
        this.analyticsTransformerProvider = eVar2;
        this.ctaTransformerProvider = eVar3;
        this.nudgeFrequencyTransformerProvider = eVar4;
    }

    public static NudgeTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new NudgeTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static NudgeTransformer newInstance(NudgeContentTransformer nudgeContentTransformer, AnalyticsTransformer analyticsTransformer, c cVar, NudgeFrequencyTransformer nudgeFrequencyTransformer) {
        return new NudgeTransformer(nudgeContentTransformer, analyticsTransformer, cVar, nudgeFrequencyTransformer);
    }

    @Override // javax.inject.a
    public NudgeTransformer get() {
        return newInstance((NudgeContentTransformer) this.nudgeContentTransformerProvider.get(), (AnalyticsTransformer) this.analyticsTransformerProvider.get(), (c) this.ctaTransformerProvider.get(), (NudgeFrequencyTransformer) this.nudgeFrequencyTransformerProvider.get());
    }
}
