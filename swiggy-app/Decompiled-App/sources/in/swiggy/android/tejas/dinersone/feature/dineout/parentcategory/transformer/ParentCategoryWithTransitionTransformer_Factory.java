package in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class ParentCategoryWithTransitionTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e containerAnimationTransformerProvider;
    private final e containerStyleTransformerProvider;
    private final e footerTransformerProvider;
    private final e textStyleTransformerProvider;

    private ParentCategoryWithTransitionTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        this.analyticsTransformerProvider = eVar;
        this.containerStyleTransformerProvider = eVar2;
        this.containerAnimationTransformerProvider = eVar3;
        this.footerTransformerProvider = eVar4;
        this.textStyleTransformerProvider = eVar5;
    }

    public static ParentCategoryWithTransitionTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        return new ParentCategoryWithTransitionTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5);
    }

    public static ParentCategoryWithTransitionTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4, c cVar5) {
        return new ParentCategoryWithTransitionTransformer(cVar, cVar2, cVar3, cVar4, cVar5);
    }

    @Override // javax.inject.a
    public ParentCategoryWithTransitionTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get(), (c) this.containerStyleTransformerProvider.get(), (c) this.containerAnimationTransformerProvider.get(), (c) this.footerTransformerProvider.get(), (c) this.textStyleTransformerProvider.get());
    }
}
