package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class SkuTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e ctaTransformerProvider;
    private final e skuInfoTransformerProvider;

    private SkuTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.skuInfoTransformerProvider = eVar;
        this.analyticsTransformerProvider = eVar2;
        this.ctaTransformerProvider = eVar3;
    }

    public static SkuTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new SkuTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static SkuTransformer newInstance(SkuInfoTransformer skuInfoTransformer, AnalyticsTransformer analyticsTransformer, c cVar) {
        return new SkuTransformer(skuInfoTransformer, analyticsTransformer, cVar);
    }

    @Override // javax.inject.a
    public SkuTransformer get() {
        return newInstance((SkuInfoTransformer) this.skuInfoTransformerProvider.get(), (AnalyticsTransformer) this.analyticsTransformerProvider.get(), (c) this.ctaTransformerProvider.get());
    }
}
