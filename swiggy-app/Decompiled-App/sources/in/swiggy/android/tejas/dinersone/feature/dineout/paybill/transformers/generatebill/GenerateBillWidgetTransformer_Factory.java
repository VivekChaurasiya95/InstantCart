package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.generatebill;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class GenerateBillWidgetTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e backgroundDetailsV2TransformerProvider;
    private final e containerStyleV2TransformerProvider;
    private final e ctaTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private GenerateBillWidgetTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        this.containerStyleV2TransformerProvider = eVar;
        this.backgroundDetailsV2TransformerProvider = eVar2;
        this.textInfoV2TransformerProvider = eVar3;
        this.ctaTransformerProvider = eVar4;
        this.analyticsTransformerProvider = eVar5;
    }

    public static GenerateBillWidgetTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        return new GenerateBillWidgetTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5);
    }

    public static GenerateBillWidgetTransformer newInstance(c cVar, c cVar2, g gVar, c cVar3, c cVar4) {
        return new GenerateBillWidgetTransformer(cVar, cVar2, gVar, cVar3, cVar4);
    }

    @Override // javax.inject.a
    public GenerateBillWidgetTransformer get() {
        return newInstance((c) this.containerStyleV2TransformerProvider.get(), (c) this.backgroundDetailsV2TransformerProvider.get(), (g) this.textInfoV2TransformerProvider.get(), (c) this.ctaTransformerProvider.get(), (c) this.analyticsTransformerProvider.get());
    }
}
