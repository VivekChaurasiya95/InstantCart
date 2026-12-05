package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class PopUpDetailTransformer_Factory implements e {
    private final e ctaTransformerProvider;
    private final e headerTransformerProvider;

    private PopUpDetailTransformer_Factory(e eVar, e eVar2) {
        this.headerTransformerProvider = eVar;
        this.ctaTransformerProvider = eVar2;
    }

    public static PopUpDetailTransformer_Factory create(e eVar, e eVar2) {
        return new PopUpDetailTransformer_Factory(eVar, eVar2);
    }

    public static PopUpDetailTransformer newInstance(c cVar, c cVar2) {
        return new PopUpDetailTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public PopUpDetailTransformer get() {
        return newInstance((c) this.headerTransformerProvider.get(), (c) this.ctaTransformerProvider.get());
    }
}
