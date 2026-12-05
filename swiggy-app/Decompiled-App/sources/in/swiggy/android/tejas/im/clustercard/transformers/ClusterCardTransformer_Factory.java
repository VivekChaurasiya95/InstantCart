package in.swiggy.android.tejas.im.clustercard.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class ClusterCardTransformer_Factory implements e {
    private final e clusterCardMediaLayoutTransformerProvider;
    private final e itemsClusterCardTransformerProvider;
    private final e stackedItemsClusterCardTransformerProvider;
    private final e staggeredGridTransformerProvider;
    private final e themeConfigTransformerProvider;
    private final e topPicksTransformerProvider;
    private final e userPassWidgetTransformerProvider;

    private ClusterCardTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7) {
        this.staggeredGridTransformerProvider = eVar;
        this.clusterCardMediaLayoutTransformerProvider = eVar2;
        this.itemsClusterCardTransformerProvider = eVar3;
        this.stackedItemsClusterCardTransformerProvider = eVar4;
        this.themeConfigTransformerProvider = eVar5;
        this.topPicksTransformerProvider = eVar6;
        this.userPassWidgetTransformerProvider = eVar7;
    }

    public static ClusterCardTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7) {
        return new ClusterCardTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7);
    }

    public static ClusterCardTransformer newInstance(c cVar, ClusterCardMediaLayoutTransformer clusterCardMediaLayoutTransformer, c cVar2, c cVar3, c cVar4, c cVar5, c cVar6) {
        return new ClusterCardTransformer(cVar, clusterCardMediaLayoutTransformer, cVar2, cVar3, cVar4, cVar5, cVar6);
    }

    @Override // javax.inject.a
    public ClusterCardTransformer get() {
        return newInstance((c) this.staggeredGridTransformerProvider.get(), (ClusterCardMediaLayoutTransformer) this.clusterCardMediaLayoutTransformerProvider.get(), (c) this.itemsClusterCardTransformerProvider.get(), (c) this.stackedItemsClusterCardTransformerProvider.get(), (c) this.themeConfigTransformerProvider.get(), (c) this.topPicksTransformerProvider.get(), (c) this.userPassWidgetTransformerProvider.get());
    }
}
