package in.swiggy.android.tejas.feature.events.ticketPurchase.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends ListingCardEntity {
    private final k data;

    public l(k kVar) {
        super(null, null, false, null, 15, null);
        this.data = kVar;
    }

    public final k a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Intrinsics.e(this.data, ((l) obj).data);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        k kVar = this.data;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }

    public final String toString() {
        return "TicketListingV2Entity(data=" + this.data + ")";
    }
}
