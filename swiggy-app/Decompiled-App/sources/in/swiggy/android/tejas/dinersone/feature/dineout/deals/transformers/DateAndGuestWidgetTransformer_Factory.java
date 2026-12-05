package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class DateAndGuestWidgetTransformer_Factory implements e {
    private final e combinedInventoryTransformerProvider;
    private final e ticketDetailTransformerProvider;

    private DateAndGuestWidgetTransformer_Factory(e eVar, e eVar2) {
        this.ticketDetailTransformerProvider = eVar;
        this.combinedInventoryTransformerProvider = eVar2;
    }

    public static DateAndGuestWidgetTransformer_Factory create(e eVar, e eVar2) {
        return new DateAndGuestWidgetTransformer_Factory(eVar, eVar2);
    }

    public static DateAndGuestWidgetTransformer newInstance(in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.TicketDetailTransformer ticketDetailTransformer, CombinedInventoryEntityTransformer combinedInventoryEntityTransformer) {
        return new DateAndGuestWidgetTransformer(ticketDetailTransformer, combinedInventoryEntityTransformer);
    }

    @Override // javax.inject.a
    public DateAndGuestWidgetTransformer get() {
        return newInstance((in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.TicketDetailTransformer) this.ticketDetailTransformerProvider.get(), (CombinedInventoryEntityTransformer) this.combinedInventoryTransformerProvider.get());
    }
}
