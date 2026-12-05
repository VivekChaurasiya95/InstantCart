package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.AdditionalInfoDataTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class TimingsInfoTransformer_Factory implements e {
    private final e additionalInfoTransformerProvider;
    private final e analyticsTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private TimingsInfoTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.textInfoV2TransformerProvider = eVar;
        this.additionalInfoTransformerProvider = eVar2;
        this.analyticsTransformerProvider = eVar3;
    }

    public static TimingsInfoTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new TimingsInfoTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static TimingsInfoTransformer newInstance(g gVar, AdditionalInfoDataTransformer additionalInfoDataTransformer, AnalyticsTransformer analyticsTransformer) {
        return new TimingsInfoTransformer(gVar, additionalInfoDataTransformer, analyticsTransformer);
    }

    @Override // javax.inject.a
    public TimingsInfoTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get(), (AdditionalInfoDataTransformer) this.additionalInfoTransformerProvider.get(), (AnalyticsTransformer) this.analyticsTransformerProvider.get());
    }
}
