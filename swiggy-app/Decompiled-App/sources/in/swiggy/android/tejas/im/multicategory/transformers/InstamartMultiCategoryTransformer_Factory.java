package in.swiggy.android.tejas.im.multicategory.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class InstamartMultiCategoryTransformer_Factory implements e {
    private final e imProductTransformerProvider;
    private final e itemStyleTransformerProvider;
    private final e itemWidgetTypeTransformerProvider;

    private InstamartMultiCategoryTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.imProductTransformerProvider = eVar;
        this.itemStyleTransformerProvider = eVar2;
        this.itemWidgetTypeTransformerProvider = eVar3;
    }

    public static InstamartMultiCategoryTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new InstamartMultiCategoryTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static InstamartMultiCategoryTransformer newInstance(c cVar, c cVar2, c cVar3) {
        return new InstamartMultiCategoryTransformer(cVar, cVar2, cVar3);
    }

    @Override // javax.inject.a
    public InstamartMultiCategoryTransformer get() {
        return newInstance((c) this.imProductTransformerProvider.get(), (c) this.itemStyleTransformerProvider.get(), (c) this.itemWidgetTypeTransformerProvider.get());
    }
}
