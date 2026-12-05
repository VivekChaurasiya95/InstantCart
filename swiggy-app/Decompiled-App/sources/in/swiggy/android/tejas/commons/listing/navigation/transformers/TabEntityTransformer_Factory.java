package in.swiggy.android.tejas.commons.listing.navigation.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.AutoscrollTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class TabEntityTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e autoscrollTransformerProvider;
    private final e fontTransformerProvider;
    private final e mediaItemTransformerProvider;

    private TabEntityTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.analyticsTransformerProvider = eVar;
        this.fontTransformerProvider = eVar2;
        this.mediaItemTransformerProvider = eVar3;
        this.autoscrollTransformerProvider = eVar4;
    }

    public static TabEntityTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new TabEntityTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static TabEntityTransformer newInstance(c cVar, c cVar2, c cVar3, AutoscrollTransformer autoscrollTransformer) {
        return new TabEntityTransformer(cVar, cVar2, cVar3, autoscrollTransformer);
    }

    @Override // javax.inject.a
    public TabEntityTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get(), (c) this.fontTransformerProvider.get(), (c) this.mediaItemTransformerProvider.get(), (AutoscrollTransformer) this.autoscrollTransformerProvider.get());
    }
}
