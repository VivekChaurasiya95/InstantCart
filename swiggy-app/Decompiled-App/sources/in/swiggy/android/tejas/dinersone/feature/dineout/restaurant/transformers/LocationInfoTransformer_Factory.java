package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class LocationInfoTransformer_Factory implements e {
    private final e additionalInfoTransformerProvider;
    private final e analyticsTransformerProvider;
    private final e cityTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private LocationInfoTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.cityTransformerProvider = eVar;
        this.textInfoV2TransformerProvider = eVar2;
        this.additionalInfoTransformerProvider = eVar3;
        this.analyticsTransformerProvider = eVar4;
    }

    public static LocationInfoTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new LocationInfoTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static LocationInfoTransformer newInstance(c cVar, g gVar, AdditionalInfoDataTransformer additionalInfoDataTransformer, AnalyticsTransformer analyticsTransformer) {
        return new LocationInfoTransformer(cVar, gVar, additionalInfoDataTransformer, analyticsTransformer);
    }

    @Override // javax.inject.a
    public LocationInfoTransformer get() {
        return newInstance((c) this.cityTransformerProvider.get(), (g) this.textInfoV2TransformerProvider.get(), (AdditionalInfoDataTransformer) this.additionalInfoTransformerProvider.get(), (AnalyticsTransformer) this.analyticsTransformerProvider.get());
    }
}
