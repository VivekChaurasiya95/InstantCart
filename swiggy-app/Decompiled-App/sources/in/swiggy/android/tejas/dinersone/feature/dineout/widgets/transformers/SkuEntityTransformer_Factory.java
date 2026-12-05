package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class SkuEntityTransformer_Factory implements e {
    private final e skuTransformerProvider;

    private SkuEntityTransformer_Factory(e eVar) {
        this.skuTransformerProvider = eVar;
    }

    public static SkuEntityTransformer_Factory create(e eVar) {
        return new SkuEntityTransformer_Factory(eVar);
    }

    public static SkuEntityTransformer newInstance(SkuTransformer skuTransformer) {
        return new SkuEntityTransformer(skuTransformer);
    }

    @Override // javax.inject.a
    public SkuEntityTransformer get() {
        return newInstance((SkuTransformer) this.skuTransformerProvider.get());
    }
}
