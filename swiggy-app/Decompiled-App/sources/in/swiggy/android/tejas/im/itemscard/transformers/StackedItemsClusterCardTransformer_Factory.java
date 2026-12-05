package in.swiggy.android.tejas.im.itemscard.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class StackedItemsClusterCardTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e dynamicInfoV2TransformerProvider;
    private final e itemsClusterCardTransformerProvider;

    private StackedItemsClusterCardTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.itemsClusterCardTransformerProvider = eVar;
        this.analyticsTransformerProvider = eVar2;
        this.dynamicInfoV2TransformerProvider = eVar3;
    }

    public static StackedItemsClusterCardTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new StackedItemsClusterCardTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static StackedItemsClusterCardTransformer newInstance(c cVar, c cVar2, c cVar3) {
        return new StackedItemsClusterCardTransformer(cVar, cVar2, cVar3);
    }

    @Override // javax.inject.a
    public StackedItemsClusterCardTransformer get() {
        return newInstance((c) this.itemsClusterCardTransformerProvider.get(), (c) this.analyticsTransformerProvider.get(), (c) this.dynamicInfoV2TransformerProvider.get());
    }
}
