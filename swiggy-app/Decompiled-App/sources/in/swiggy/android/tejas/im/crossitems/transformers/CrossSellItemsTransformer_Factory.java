package in.swiggy.android.tejas.im.crossitems.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class CrossSellItemsTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e gridLayoutTransformerProvider;
    private final e itemTransformerProvider;
    private final e itemWidgetTypeTransformerProvider;

    private CrossSellItemsTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.analyticsTransformerProvider = eVar;
        this.itemTransformerProvider = eVar2;
        this.gridLayoutTransformerProvider = eVar3;
        this.itemWidgetTypeTransformerProvider = eVar4;
    }

    public static CrossSellItemsTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new CrossSellItemsTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static CrossSellItemsTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4) {
        return new CrossSellItemsTransformer(cVar, cVar2, cVar3, cVar4);
    }

    @Override // javax.inject.a
    public CrossSellItemsTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get(), (c) this.itemTransformerProvider.get(), (c) this.gridLayoutTransformerProvider.get(), (c) this.itemWidgetTypeTransformerProvider.get());
    }
}
