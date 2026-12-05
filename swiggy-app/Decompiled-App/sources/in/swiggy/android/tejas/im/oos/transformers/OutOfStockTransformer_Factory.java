package in.swiggy.android.tejas.im.oos.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class OutOfStockTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e imProductTransformerProvider;
    private final e itemStyleTransformerProvider;
    private final e itemWidgetTypeTransformerProvider;

    private OutOfStockTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.analyticsTransformerProvider = eVar;
        this.imProductTransformerProvider = eVar2;
        this.itemWidgetTypeTransformerProvider = eVar3;
        this.itemStyleTransformerProvider = eVar4;
    }

    public static OutOfStockTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new OutOfStockTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static OutOfStockTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4) {
        return new OutOfStockTransformer(cVar, cVar2, cVar3, cVar4);
    }

    @Override // javax.inject.a
    public OutOfStockTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get(), (c) this.imProductTransformerProvider.get(), (c) this.itemWidgetTypeTransformerProvider.get(), (c) this.itemStyleTransformerProvider.get());
    }
}
