package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class CombinedInventoryEntityTransformer_Factory implements e {
    private final e combinedInventoryInfoTransformerProvider;

    private CombinedInventoryEntityTransformer_Factory(e eVar) {
        this.combinedInventoryInfoTransformerProvider = eVar;
    }

    public static CombinedInventoryEntityTransformer_Factory create(e eVar) {
        return new CombinedInventoryEntityTransformer_Factory(eVar);
    }

    public static CombinedInventoryEntityTransformer newInstance(c cVar) {
        return new CombinedInventoryEntityTransformer(cVar);
    }

    @Override // javax.inject.a
    public CombinedInventoryEntityTransformer get() {
        return newInstance((c) this.combinedInventoryInfoTransformerProvider.get());
    }
}
