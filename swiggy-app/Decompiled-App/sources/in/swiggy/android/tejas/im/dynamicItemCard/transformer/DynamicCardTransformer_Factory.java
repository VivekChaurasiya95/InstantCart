package in.swiggy.android.tejas.im.dynamicItemCard.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class DynamicCardTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e itemCollectionTransformerProvider;
    private final e itemStyleTransformerProvider;
    private final e mediaInfoTransformerProvider;

    private DynamicCardTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.analyticsTransformerProvider = eVar;
        this.itemStyleTransformerProvider = eVar2;
        this.itemCollectionTransformerProvider = eVar3;
        this.mediaInfoTransformerProvider = eVar4;
    }

    public static DynamicCardTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new DynamicCardTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static DynamicCardTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4) {
        return new DynamicCardTransformer(cVar, cVar2, cVar3, cVar4);
    }

    @Override // javax.inject.a
    public DynamicCardTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get(), (c) this.itemStyleTransformerProvider.get(), (c) this.itemCollectionTransformerProvider.get(), (c) this.mediaInfoTransformerProvider.get());
    }
}
