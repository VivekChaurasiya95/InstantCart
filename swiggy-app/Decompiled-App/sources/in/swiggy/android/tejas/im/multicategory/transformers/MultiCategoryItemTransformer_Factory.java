package in.swiggy.android.tejas.im.multicategory.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class MultiCategoryItemTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e ctaTransformerProvider;
    private final e gradientTransformerProvider;
    private final e itemStyleTransformerProvider;

    private MultiCategoryItemTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.analyticsTransformerProvider = eVar;
        this.gradientTransformerProvider = eVar2;
        this.ctaTransformerProvider = eVar3;
        this.itemStyleTransformerProvider = eVar4;
    }

    public static MultiCategoryItemTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new MultiCategoryItemTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static MultiCategoryItemTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4) {
        return new MultiCategoryItemTransformer(cVar, cVar2, cVar3, cVar4);
    }

    @Override // javax.inject.a
    public MultiCategoryItemTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get(), (c) this.gradientTransformerProvider.get(), (c) this.ctaTransformerProvider.get(), (c) this.itemStyleTransformerProvider.get());
    }
}
