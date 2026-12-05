package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class TicketListingTransformer_Factory implements e {
    private final e slotStyleTransformerProvider;
    private final e ticketDetailTransformerProvider;

    private TicketListingTransformer_Factory(e eVar, e eVar2) {
        this.ticketDetailTransformerProvider = eVar;
        this.slotStyleTransformerProvider = eVar2;
    }

    public static TicketListingTransformer_Factory create(e eVar, e eVar2) {
        return new TicketListingTransformer_Factory(eVar, eVar2);
    }

    public static TicketListingTransformer newInstance(TicketDetailTransformer ticketDetailTransformer, SlotStyleTransformer slotStyleTransformer) {
        return new TicketListingTransformer(ticketDetailTransformer, slotStyleTransformer);
    }

    @Override // javax.inject.a
    public TicketListingTransformer get() {
        return newInstance((TicketDetailTransformer) this.ticketDetailTransformerProvider.get(), (SlotStyleTransformer) this.slotStyleTransformerProvider.get());
    }
}
