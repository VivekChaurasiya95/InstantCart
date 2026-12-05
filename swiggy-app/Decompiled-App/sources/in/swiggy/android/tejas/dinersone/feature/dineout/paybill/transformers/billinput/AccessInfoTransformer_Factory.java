package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class AccessInfoTransformer_Factory implements e {
    private final e ctaTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private AccessInfoTransformer_Factory(e eVar, e eVar2) {
        this.textInfoV2TransformerProvider = eVar;
        this.ctaTransformerProvider = eVar2;
    }

    public static AccessInfoTransformer_Factory create(e eVar, e eVar2) {
        return new AccessInfoTransformer_Factory(eVar, eVar2);
    }

    public static AccessInfoTransformer newInstance(g gVar, c cVar) {
        return new AccessInfoTransformer(gVar, cVar);
    }

    @Override // javax.inject.a
    public AccessInfoTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get(), (c) this.ctaTransformerProvider.get());
    }
}
