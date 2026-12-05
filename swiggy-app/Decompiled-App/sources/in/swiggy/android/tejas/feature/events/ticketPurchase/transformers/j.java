package in.swiggy.android.tejas.feature.events.ticketPurchase.transformers;

import com.swiggy.gandalf.widgets.v2.OfferInfo;
import com.swiggy.gandalf.widgets.v2.TicketListing;
import in.swiggy.android.tejas.feature.events.ticketPurchase.model.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerInfoTransformer;

    public j(d dVar) {
        this.offerInfoTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TicketListing ticketListing = (TicketListing) obj;
        ticketListing.getClass();
        if (ticketListing.equals(new TicketListing(null, false, null, 7, null))) {
            return null;
        }
        List<OfferInfo> tickets = ticketListing.getTickets();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.f fVar = (in.swiggy.android.tejas.feature.events.ticketPurchase.model.f) this.offerInfoTransformer.transform((OfferInfo) it.next());
            if (fVar != null) {
                arrayList.add(fVar);
            }
        }
        return new k(arrayList, ticketListing.getIs_event_multiselect());
    }
}
