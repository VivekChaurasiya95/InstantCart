package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.model.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class TextBannerTransformer_Factory implements e {
    private final e accessibilityTransformerProvider;
    private final e analyticsTransformerProvider;
    private final e fontTransformerProvider;

    private TextBannerTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.accessibilityTransformerProvider = eVar;
        this.fontTransformerProvider = eVar2;
        this.analyticsTransformerProvider = eVar3;
    }

    public static TextBannerTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new TextBannerTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static TextBannerTransformer newInstance(c cVar, c cVar2, AnalyticsTransformer analyticsTransformer) {
        return new TextBannerTransformer(cVar, cVar2, analyticsTransformer);
    }

    @Override // javax.inject.a
    public TextBannerTransformer get() {
        return newInstance((c) this.accessibilityTransformerProvider.get(), (c) this.fontTransformerProvider.get(), (AnalyticsTransformer) this.analyticsTransformerProvider.get());
    }
}
