package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class RxShortInfoEntityTransformer_Factory implements e {
    private final e rxShortInfoTransformerProvider;

    private RxShortInfoEntityTransformer_Factory(e eVar) {
        this.rxShortInfoTransformerProvider = eVar;
    }

    public static RxShortInfoEntityTransformer_Factory create(e eVar) {
        return new RxShortInfoEntityTransformer_Factory(eVar);
    }

    public static RxShortInfoEntityTransformer newInstance(c cVar) {
        return new RxShortInfoEntityTransformer(cVar);
    }

    @Override // javax.inject.a
    public RxShortInfoEntityTransformer get() {
        return newInstance((c) this.rxShortInfoTransformerProvider.get());
    }
}
