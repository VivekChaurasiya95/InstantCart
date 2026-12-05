package in.swiggy.android.tejas.feature.events.ticketPurchase.transformers;

import com.swiggy.gandalf.widgets.v2.TicketListing;
import in.swiggy.android.tejas.feature.events.ticketPurchase.model.k;
import in.swiggy.android.tejas.feature.events.ticketPurchase.model.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ticketListingTransformer;

    public i(j jVar) {
        this.ticketListingTransformer = jVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TicketListing ticketListing = (TicketListing) obj;
        ticketListing.getClass();
        if (ticketListing.equals(new TicketListing(null, false, null, 7, null))) {
            return null;
        }
        return new l((k) this.ticketListingTransformer.transform(ticketListing));
    }
}
