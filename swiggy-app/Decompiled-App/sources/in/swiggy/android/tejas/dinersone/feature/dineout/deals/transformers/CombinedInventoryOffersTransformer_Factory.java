package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class CombinedInventoryOffersTransformer_Factory implements e {
    private final e ticketListingTransformerProvider;

    private CombinedInventoryOffersTransformer_Factory(e eVar) {
        this.ticketListingTransformerProvider = eVar;
    }

    public static CombinedInventoryOffersTransformer_Factory create(e eVar) {
        return new CombinedInventoryOffersTransformer_Factory(eVar);
    }

    public static CombinedInventoryOffersTransformer newInstance(TicketListingTransformer ticketListingTransformer) {
        return new CombinedInventoryOffersTransformer(ticketListingTransformer);
    }

    @Override // javax.inject.a
    public CombinedInventoryOffersTransformer get() {
        return newInstance((TicketListingTransformer) this.ticketListingTransformerProvider.get());
    }
}
