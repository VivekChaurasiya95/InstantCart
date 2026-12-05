package in.swiggy.android.tejas.im.pdp.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class NutrientTransformer_Factory implements e {
    private final e analyticsTransformerProvider;

    private NutrientTransformer_Factory(e eVar) {
        this.analyticsTransformerProvider = eVar;
    }

    public static NutrientTransformer_Factory create(e eVar) {
        return new NutrientTransformer_Factory(eVar);
    }

    public static NutrientTransformer newInstance(c cVar) {
        return new NutrientTransformer(cVar);
    }

    @Override // javax.inject.a
    public NutrientTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get());
    }
}
