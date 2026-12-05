package in.swiggy.android.tejas.im.clustercard.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class ClusterCardMediaLayoutTransformer_Factory implements e {
    private final e dynamicCreativeConfigTransformerProvider;

    private ClusterCardMediaLayoutTransformer_Factory(e eVar) {
        this.dynamicCreativeConfigTransformerProvider = eVar;
    }

    public static ClusterCardMediaLayoutTransformer_Factory create(e eVar) {
        return new ClusterCardMediaLayoutTransformer_Factory(eVar);
    }

    public static ClusterCardMediaLayoutTransformer newInstance(c cVar) {
        return new ClusterCardMediaLayoutTransformer(cVar);
    }

    @Override // javax.inject.a
    public ClusterCardMediaLayoutTransformer get() {
        return newInstance((c) this.dynamicCreativeConfigTransformerProvider.get());
    }
}
