package in.swiggy.android.tejas.im.shoppingList.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class ItemWidgetTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e productTransformerProvider;

    private ItemWidgetTransformer_Factory(e eVar, e eVar2) {
        this.productTransformerProvider = eVar;
        this.analyticsTransformerProvider = eVar2;
    }

    public static ItemWidgetTransformer_Factory create(e eVar, e eVar2) {
        return new ItemWidgetTransformer_Factory(eVar, eVar2);
    }

    public static ItemWidgetTransformer newInstance(c cVar, c cVar2) {
        return new ItemWidgetTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public ItemWidgetTransformer get() {
        return newInstance((c) this.productTransformerProvider.get(), (c) this.analyticsTransformerProvider.get());
    }
}
