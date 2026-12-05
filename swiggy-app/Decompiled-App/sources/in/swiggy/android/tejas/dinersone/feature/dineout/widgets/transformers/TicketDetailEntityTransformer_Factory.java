package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class TicketDetailEntityTransformer_Factory implements e {
    private final e ticketDetailTransformerProvider;

    private TicketDetailEntityTransformer_Factory(e eVar) {
        this.ticketDetailTransformerProvider = eVar;
    }

    public static TicketDetailEntityTransformer_Factory create(e eVar) {
        return new TicketDetailEntityTransformer_Factory(eVar);
    }

    public static TicketDetailEntityTransformer newInstance(c cVar) {
        return new TicketDetailEntityTransformer(cVar);
    }

    @Override // javax.inject.a
    public TicketDetailEntityTransformer get() {
        return newInstance((c) this.ticketDetailTransformerProvider.get());
    }
}
