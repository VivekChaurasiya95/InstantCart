package in.swiggy.android.tejas.im.pdp.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class ActionCardTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e ctaTransformerProvider;

    private ActionCardTransformer_Factory(e eVar, e eVar2) {
        this.ctaTransformerProvider = eVar;
        this.analyticsTransformerProvider = eVar2;
    }

    public static ActionCardTransformer_Factory create(e eVar, e eVar2) {
        return new ActionCardTransformer_Factory(eVar, eVar2);
    }

    public static ActionCardTransformer newInstance(c cVar, c cVar2) {
        return new ActionCardTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public ActionCardTransformer get() {
        return newInstance((c) this.ctaTransformerProvider.get(), (c) this.analyticsTransformerProvider.get());
    }
}
