package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.AdditionalInfoDataTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class TextInfoWidgetTransformer_Factory implements e {
    private final e additionalInfoTransformerProvider;
    private final e analyticsTransformerProvider;
    private final e ctaTransformerProvider;
    private final e gridThemeTransformerProvider;
    private final e paddingTransformerProvider;
    private final e textInfoV2TransformerProvider;
    private final e textWithLimiterTransformerProvider;

    private TextInfoWidgetTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7) {
        this.ctaTransformerProvider = eVar;
        this.textInfoV2TransformerProvider = eVar2;
        this.textWithLimiterTransformerProvider = eVar3;
        this.gridThemeTransformerProvider = eVar4;
        this.analyticsTransformerProvider = eVar5;
        this.additionalInfoTransformerProvider = eVar6;
        this.paddingTransformerProvider = eVar7;
    }

    public static TextInfoWidgetTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7) {
        return new TextInfoWidgetTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7);
    }

    public static TextInfoWidgetTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4, c cVar5, AdditionalInfoDataTransformer additionalInfoDataTransformer, c cVar6) {
        return new TextInfoWidgetTransformer(cVar, cVar2, cVar3, cVar4, cVar5, additionalInfoDataTransformer, cVar6);
    }

    @Override // javax.inject.a
    public TextInfoWidgetTransformer get() {
        return newInstance((c) this.ctaTransformerProvider.get(), (c) this.textInfoV2TransformerProvider.get(), (c) this.textWithLimiterTransformerProvider.get(), (c) this.gridThemeTransformerProvider.get(), (c) this.analyticsTransformerProvider.get(), (AdditionalInfoDataTransformer) this.additionalInfoTransformerProvider.get(), (c) this.paddingTransformerProvider.get());
    }
}
