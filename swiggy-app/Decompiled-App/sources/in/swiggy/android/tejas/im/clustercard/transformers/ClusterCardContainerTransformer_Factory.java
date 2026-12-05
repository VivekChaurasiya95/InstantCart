package in.swiggy.android.tejas.im.clustercard.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class ClusterCardContainerTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e clusterCardTransformerProvider;
    private final e dimensionTransformerProvider;
    private final e layoutTransformerProvider;
    private final e pageOffsetTransformerProvider;

    private ClusterCardContainerTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        this.analyticsTransformerProvider = eVar;
        this.layoutTransformerProvider = eVar2;
        this.dimensionTransformerProvider = eVar3;
        this.pageOffsetTransformerProvider = eVar4;
        this.clusterCardTransformerProvider = eVar5;
    }

    public static ClusterCardContainerTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        return new ClusterCardContainerTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5);
    }

    public static ClusterCardContainerTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4, c cVar5) {
        return new ClusterCardContainerTransformer(cVar, cVar2, cVar3, cVar4, cVar5);
    }

    @Override // javax.inject.a
    public ClusterCardContainerTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get(), (c) this.layoutTransformerProvider.get(), (c) this.dimensionTransformerProvider.get(), (c) this.pageOffsetTransformerProvider.get(), (c) this.clusterCardTransformerProvider.get());
    }
}
