package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.navigation.transformers.TabEntityTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class SlotGroupHeaderTransformer_Factory implements e {
    private final e tabEntityTransformerProvider;

    private SlotGroupHeaderTransformer_Factory(e eVar) {
        this.tabEntityTransformerProvider = eVar;
    }

    public static SlotGroupHeaderTransformer_Factory create(e eVar) {
        return new SlotGroupHeaderTransformer_Factory(eVar);
    }

    public static SlotGroupHeaderTransformer newInstance(TabEntityTransformer tabEntityTransformer) {
        return new SlotGroupHeaderTransformer(tabEntityTransformer);
    }

    @Override // javax.inject.a
    public SlotGroupHeaderTransformer get() {
        return newInstance((TabEntityTransformer) this.tabEntityTransformerProvider.get());
    }
}
