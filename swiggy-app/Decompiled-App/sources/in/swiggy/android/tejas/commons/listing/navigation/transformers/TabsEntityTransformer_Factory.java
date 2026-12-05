package in.swiggy.android.tejas.commons.listing.navigation.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class TabsEntityTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e tabEntityTransformerProvider;

    private TabsEntityTransformer_Factory(e eVar, e eVar2) {
        this.tabEntityTransformerProvider = eVar;
        this.analyticsTransformerProvider = eVar2;
    }

    public static TabsEntityTransformer_Factory create(e eVar, e eVar2) {
        return new TabsEntityTransformer_Factory(eVar, eVar2);
    }

    public static TabsEntityTransformer newInstance(TabEntityTransformer tabEntityTransformer, c cVar) {
        return new TabsEntityTransformer(tabEntityTransformer, cVar);
    }

    @Override // javax.inject.a
    public TabsEntityTransformer get() {
        return newInstance((TabEntityTransformer) this.tabEntityTransformerProvider.get(), (c) this.analyticsTransformerProvider.get());
    }
}
