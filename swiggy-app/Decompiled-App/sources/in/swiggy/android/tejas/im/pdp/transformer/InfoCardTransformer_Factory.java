package in.swiggy.android.tejas.im.pdp.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class InfoCardTransformer_Factory implements e {
    private final e analyticsTransformerProvider;

    private InfoCardTransformer_Factory(e eVar) {
        this.analyticsTransformerProvider = eVar;
    }

    public static InfoCardTransformer_Factory create(e eVar) {
        return new InfoCardTransformer_Factory(eVar);
    }

    public static InfoCardTransformer newInstance(c cVar) {
        return new InfoCardTransformer(cVar);
    }

    @Override // javax.inject.a
    public InfoCardTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get());
    }
}
