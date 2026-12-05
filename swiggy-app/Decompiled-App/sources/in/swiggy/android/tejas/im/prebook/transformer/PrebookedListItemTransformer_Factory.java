package in.swiggy.android.tejas.im.prebook.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class PrebookedListItemTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e gradientTransformerProvider;
    private final e itemStyleTransformerProvider;
    private final e productTransformerProvider;

    private PrebookedListItemTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.productTransformerProvider = eVar;
        this.gradientTransformerProvider = eVar2;
        this.analyticsTransformerProvider = eVar3;
        this.itemStyleTransformerProvider = eVar4;
    }

    public static PrebookedListItemTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new PrebookedListItemTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static PrebookedListItemTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4) {
        return new PrebookedListItemTransformer(cVar, cVar2, cVar3, cVar4);
    }

    @Override // javax.inject.a
    public PrebookedListItemTransformer get() {
        return newInstance((c) this.productTransformerProvider.get(), (c) this.gradientTransformerProvider.get(), (c) this.analyticsTransformerProvider.get(), (c) this.itemStyleTransformerProvider.get());
    }
}
