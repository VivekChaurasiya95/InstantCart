package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class CombinedInventoryDatesTransformer_Factory implements e {
    private final e combineInventoryDisplayTypeTransformerProvider;
    private final e slotStyleTransformerProvider;
    private final e textInfoV2TransformerProvider;
    private final e ticketIdCtxTransformerProvider;

    private CombinedInventoryDatesTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.slotStyleTransformerProvider = eVar;
        this.ticketIdCtxTransformerProvider = eVar2;
        this.textInfoV2TransformerProvider = eVar3;
        this.combineInventoryDisplayTypeTransformerProvider = eVar4;
    }

    public static CombinedInventoryDatesTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new CombinedInventoryDatesTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static CombinedInventoryDatesTransformer newInstance(SlotStyleTransformer slotStyleTransformer, TicketIdCtxTransformer ticketIdCtxTransformer, c cVar, DealDateInfoDisplayTypeTransformer dealDateInfoDisplayTypeTransformer) {
        return new CombinedInventoryDatesTransformer(slotStyleTransformer, ticketIdCtxTransformer, cVar, dealDateInfoDisplayTypeTransformer);
    }

    @Override // javax.inject.a
    public CombinedInventoryDatesTransformer get() {
        return newInstance((SlotStyleTransformer) this.slotStyleTransformerProvider.get(), (TicketIdCtxTransformer) this.ticketIdCtxTransformerProvider.get(), (c) this.textInfoV2TransformerProvider.get(), (DealDateInfoDisplayTypeTransformer) this.combineInventoryDisplayTypeTransformerProvider.get());
    }
}
