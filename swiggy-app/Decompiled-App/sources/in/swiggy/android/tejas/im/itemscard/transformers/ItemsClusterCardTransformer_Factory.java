package in.swiggy.android.tejas.im.itemscard.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class ItemsClusterCardTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e ctaTransformerProvider;
    private final e dynamicInfoV2TransformerProvider;
    private final e itemWidgetTransformerProvider;

    private ItemsClusterCardTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.itemWidgetTransformerProvider = eVar;
        this.analyticsTransformerProvider = eVar2;
        this.ctaTransformerProvider = eVar3;
        this.dynamicInfoV2TransformerProvider = eVar4;
    }

    public static ItemsClusterCardTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new ItemsClusterCardTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static ItemsClusterCardTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4) {
        return new ItemsClusterCardTransformer(cVar, cVar2, cVar3, cVar4);
    }

    @Override // javax.inject.a
    public ItemsClusterCardTransformer get() {
        return newInstance((c) this.itemWidgetTransformerProvider.get(), (c) this.analyticsTransformerProvider.get(), (c) this.ctaTransformerProvider.get(), (c) this.dynamicInfoV2TransformerProvider.get());
    }
}
