package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class AdditionalInfoDataTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e contentBlockTransformerProvider;
    private final e ctaTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private AdditionalInfoDataTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.ctaTransformerProvider = eVar;
        this.textInfoV2TransformerProvider = eVar2;
        this.analyticsTransformerProvider = eVar3;
        this.contentBlockTransformerProvider = eVar4;
    }

    public static AdditionalInfoDataTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new AdditionalInfoDataTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static AdditionalInfoDataTransformer newInstance(CtaTransformer ctaTransformer, g gVar, AnalyticsTransformer analyticsTransformer, ContentBlockV2Transformer contentBlockV2Transformer) {
        return new AdditionalInfoDataTransformer(ctaTransformer, gVar, analyticsTransformer, contentBlockV2Transformer);
    }

    @Override // javax.inject.a
    public AdditionalInfoDataTransformer get() {
        return newInstance((CtaTransformer) this.ctaTransformerProvider.get(), (g) this.textInfoV2TransformerProvider.get(), (AnalyticsTransformer) this.analyticsTransformerProvider.get(), (ContentBlockV2Transformer) this.contentBlockTransformerProvider.get());
    }
}
