package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class TicketDetailTransformer_Factory implements e {
    private final e guestDisplayTypeTransformerProvider;
    private final e popUpDialogTransformerProvider;

    private TicketDetailTransformer_Factory(e eVar, e eVar2) {
        this.popUpDialogTransformerProvider = eVar;
        this.guestDisplayTypeTransformerProvider = eVar2;
    }

    public static TicketDetailTransformer_Factory create(e eVar, e eVar2) {
        return new TicketDetailTransformer_Factory(eVar, eVar2);
    }

    public static TicketDetailTransformer newInstance(c cVar, GuestDisplayTypeTransformer guestDisplayTypeTransformer) {
        return new TicketDetailTransformer(cVar, guestDisplayTypeTransformer);
    }

    @Override // javax.inject.a
    public TicketDetailTransformer get() {
        return newInstance((c) this.popUpDialogTransformerProvider.get(), (GuestDisplayTypeTransformer) this.guestDisplayTypeTransformerProvider.get());
    }
}
