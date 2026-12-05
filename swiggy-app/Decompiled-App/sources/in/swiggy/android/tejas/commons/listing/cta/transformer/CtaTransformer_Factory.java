package in.swiggy.android.tejas.commons.listing.cta.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.feature.listing.cta.transformer.ToolTipInfoTransformer;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class CtaTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e dimensionTransformerProvider;
    private final e fontTransformerProvider;
    private final e toolTipInfoTransformerProvider;

    private CtaTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.toolTipInfoTransformerProvider = eVar;
        this.analyticsTransformerProvider = eVar2;
        this.fontTransformerProvider = eVar3;
        this.dimensionTransformerProvider = eVar4;
    }

    public static CtaTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new CtaTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static CtaTransformer newInstance(ToolTipInfoTransformer toolTipInfoTransformer, AnalyticsTransformer analyticsTransformer, c cVar, DimensionTransformer dimensionTransformer) {
        return new CtaTransformer(toolTipInfoTransformer, analyticsTransformer, cVar, dimensionTransformer);
    }

    @Override // javax.inject.a
    public CtaTransformer get() {
        return newInstance((ToolTipInfoTransformer) this.toolTipInfoTransformerProvider.get(), (AnalyticsTransformer) this.analyticsTransformerProvider.get(), (c) this.fontTransformerProvider.get(), (DimensionTransformer) this.dimensionTransformerProvider.get());
    }
}
