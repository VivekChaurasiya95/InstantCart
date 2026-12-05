package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class AutoscrollTransformer_Factory implements e {
    private final e autoscrollTypeTransformerProvider;

    private AutoscrollTransformer_Factory(e eVar) {
        this.autoscrollTypeTransformerProvider = eVar;
    }

    public static AutoscrollTransformer_Factory create(e eVar) {
        return new AutoscrollTransformer_Factory(eVar);
    }

    public static AutoscrollTransformer newInstance(AutoscrollTypeTransformer autoscrollTypeTransformer) {
        return new AutoscrollTransformer(autoscrollTypeTransformer);
    }

    @Override // javax.inject.a
    public AutoscrollTransformer get() {
        return newInstance((AutoscrollTypeTransformer) this.autoscrollTypeTransformerProvider.get());
    }
}
