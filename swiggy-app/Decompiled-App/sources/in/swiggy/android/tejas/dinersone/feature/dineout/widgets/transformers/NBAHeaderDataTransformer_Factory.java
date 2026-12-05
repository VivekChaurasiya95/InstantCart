package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class NBAHeaderDataTransformer_Factory implements e {
    private final e textInfoTransformerProvider;

    private NBAHeaderDataTransformer_Factory(e eVar) {
        this.textInfoTransformerProvider = eVar;
    }

    public static NBAHeaderDataTransformer_Factory create(e eVar) {
        return new NBAHeaderDataTransformer_Factory(eVar);
    }

    public static NBAHeaderDataTransformer newInstance(c cVar) {
        return new NBAHeaderDataTransformer(cVar);
    }

    @Override // javax.inject.a
    public NBAHeaderDataTransformer get() {
        return newInstance((c) this.textInfoTransformerProvider.get());
    }
}
