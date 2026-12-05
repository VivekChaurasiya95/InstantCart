package in.swiggy.android.tejas.im.pdp.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class TabularCardTransformer_Factory implements e {
    private final e analyticsTransformerProvider;

    private TabularCardTransformer_Factory(e eVar) {
        this.analyticsTransformerProvider = eVar;
    }

    public static TabularCardTransformer_Factory create(e eVar) {
        return new TabularCardTransformer_Factory(eVar);
    }

    public static TabularCardTransformer newInstance(c cVar) {
        return new TabularCardTransformer(cVar);
    }

    @Override // javax.inject.a
    public TabularCardTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get());
    }
}
