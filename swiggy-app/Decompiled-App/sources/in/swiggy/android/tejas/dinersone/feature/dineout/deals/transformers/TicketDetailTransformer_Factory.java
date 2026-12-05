package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class TicketDetailTransformer_Factory implements e {
    private final e dealNoteTransformerProvider;
    private final e dineoutOfferTransformerProvider;

    private TicketDetailTransformer_Factory(e eVar, e eVar2) {
        this.dineoutOfferTransformerProvider = eVar;
        this.dealNoteTransformerProvider = eVar2;
    }

    public static TicketDetailTransformer_Factory create(e eVar, e eVar2) {
        return new TicketDetailTransformer_Factory(eVar, eVar2);
    }

    public static TicketDetailTransformer newInstance(DineoutOfferTransformer dineoutOfferTransformer, DealNoteTransformer dealNoteTransformer) {
        return new TicketDetailTransformer(dineoutOfferTransformer, dealNoteTransformer);
    }

    @Override // javax.inject.a
    public TicketDetailTransformer get() {
        return newInstance((DineoutOfferTransformer) this.dineoutOfferTransformerProvider.get(), (DealNoteTransformer) this.dealNoteTransformerProvider.get());
    }
}
