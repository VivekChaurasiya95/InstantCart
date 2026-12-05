package in.swiggy.android.tejas.im.grid.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class InstamartItemsCollectionTransformer_Factory implements e {
    private final e clusterThemeTypeTransformerProvider;
    private final e ctaTransformerProvider;
    private final e festiveItemStyleTransformerProvider;
    private final e imProductTransformerProvider;
    private final e itemPlaceholderStyleTransformerProvider;
    private final e itemStyleTransformerProvider;
    private final e itemWidgetTypeTransformerProvider;
    private final e multivariantTransformerProvider;
    private final e nutrientTransformerProvider;

    private InstamartItemsCollectionTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8, e eVar9) {
        this.imProductTransformerProvider = eVar;
        this.itemStyleTransformerProvider = eVar2;
        this.itemWidgetTypeTransformerProvider = eVar3;
        this.clusterThemeTypeTransformerProvider = eVar4;
        this.festiveItemStyleTransformerProvider = eVar5;
        this.multivariantTransformerProvider = eVar6;
        this.nutrientTransformerProvider = eVar7;
        this.itemPlaceholderStyleTransformerProvider = eVar8;
        this.ctaTransformerProvider = eVar9;
    }

    public static InstamartItemsCollectionTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8, e eVar9) {
        return new InstamartItemsCollectionTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9);
    }

    public static InstamartItemsCollectionTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4, c cVar5, c cVar6, c cVar7, c cVar8, c cVar9) {
        return new InstamartItemsCollectionTransformer(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9);
    }

    @Override // javax.inject.a
    public InstamartItemsCollectionTransformer get() {
        return newInstance((c) this.imProductTransformerProvider.get(), (c) this.itemStyleTransformerProvider.get(), (c) this.itemWidgetTypeTransformerProvider.get(), (c) this.clusterThemeTypeTransformerProvider.get(), (c) this.festiveItemStyleTransformerProvider.get(), (c) this.multivariantTransformerProvider.get(), (c) this.nutrientTransformerProvider.get(), (c) this.itemPlaceholderStyleTransformerProvider.get(), (c) this.ctaTransformerProvider.get());
    }
}
