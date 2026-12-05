package in.swiggy.android.tejas.feature.events.ticketPurchase.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k {
    private final boolean isEventMultiselect;

    @NotNull
    private final List<f> tickets;

    public k(ArrayList arrayList, boolean z) {
        this.tickets = arrayList;
        this.isEventMultiselect = z;
    }

    public final List a() {
        return this.tickets;
    }

    public final boolean b() {
        return this.isEventMultiselect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.tickets, kVar.tickets) && this.isEventMultiselect == kVar.isEventMultiselect;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isEventMultiselect) + (this.tickets.hashCode() * 31);
    }

    public final String toString() {
        return "TicketListingV2(tickets=" + this.tickets + ", isEventMultiselect=" + this.isEventMultiselect + ")";
    }
}
