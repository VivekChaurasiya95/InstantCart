package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.navigation.transformers.TabEntityTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class TabsOfferInfoTransformer_Factory implements e {
    private final e offersTabTransformerProvider;
    private final e tabEntityTransformerProvider;
    private final e toolTipInfoTransformerProvider;

    private TabsOfferInfoTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.offersTabTransformerProvider = eVar;
        this.toolTipInfoTransformerProvider = eVar2;
        this.tabEntityTransformerProvider = eVar3;
    }

    public static TabsOfferInfoTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new TabsOfferInfoTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static TabsOfferInfoTransformer newInstance(c cVar, c cVar2, TabEntityTransformer tabEntityTransformer) {
        return new TabsOfferInfoTransformer(cVar, cVar2, tabEntityTransformer);
    }

    @Override // javax.inject.a
    public TabsOfferInfoTransformer get() {
        return newInstance((c) this.offersTabTransformerProvider.get(), (c) this.toolTipInfoTransformerProvider.get(), (TabEntityTransformer) this.tabEntityTransformerProvider.get());
    }
}
