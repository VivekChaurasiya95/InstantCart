package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class ActionButtonTransformer_Factory implements e {
    private final e ctaTransformerProvider;

    private ActionButtonTransformer_Factory(e eVar) {
        this.ctaTransformerProvider = eVar;
    }

    public static ActionButtonTransformer_Factory create(e eVar) {
        return new ActionButtonTransformer_Factory(eVar);
    }

    public static ActionButtonTransformer newInstance(c cVar) {
        return new ActionButtonTransformer(cVar);
    }

    @Override // javax.inject.a
    public ActionButtonTransformer get() {
        return newInstance((c) this.ctaTransformerProvider.get());
    }
}
