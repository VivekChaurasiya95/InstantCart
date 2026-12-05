package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.DateDisplayTypeTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class CombinedInventoryTransformer_Factory implements e {
    private final e combinedInventoryDatesTransformerProvider;
    private final e combinedInventoryOffersTransformerProvider;
    private final e dateDisplayTypeTransformerProvider;
    private final e slotGroupHeaderTransformerProvider;
    private final e slotStyleTransformerProvider;

    private CombinedInventoryTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        this.combinedInventoryOffersTransformerProvider = eVar;
        this.combinedInventoryDatesTransformerProvider = eVar2;
        this.slotStyleTransformerProvider = eVar3;
        this.dateDisplayTypeTransformerProvider = eVar4;
        this.slotGroupHeaderTransformerProvider = eVar5;
    }

    public static CombinedInventoryTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        return new CombinedInventoryTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5);
    }

    public static CombinedInventoryTransformer newInstance(CombinedInventoryOffersTransformer combinedInventoryOffersTransformer, CombinedInventoryDatesTransformer combinedInventoryDatesTransformer, SlotStyleTransformer slotStyleTransformer, DateDisplayTypeTransformer dateDisplayTypeTransformer, SlotGroupHeaderTransformer slotGroupHeaderTransformer) {
        return new CombinedInventoryTransformer(combinedInventoryOffersTransformer, combinedInventoryDatesTransformer, slotStyleTransformer, dateDisplayTypeTransformer, slotGroupHeaderTransformer);
    }

    @Override // javax.inject.a
    public CombinedInventoryTransformer get() {
        return newInstance((CombinedInventoryOffersTransformer) this.combinedInventoryOffersTransformerProvider.get(), (CombinedInventoryDatesTransformer) this.combinedInventoryDatesTransformerProvider.get(), (SlotStyleTransformer) this.slotStyleTransformerProvider.get(), (DateDisplayTypeTransformer) this.dateDisplayTypeTransformerProvider.get(), (SlotGroupHeaderTransformer) this.slotGroupHeaderTransformerProvider.get());
    }
}
