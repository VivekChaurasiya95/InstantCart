package in.swiggy.android.tejas.feature.events.ticketPurchase.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends ListingCardEntity {

    @NotNull
    private final h data;

    public i(h hVar) {
        super(null, null, false, null, 15, null);
        this.data = hVar;
    }

    public final h a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.data, ((i) obj).data);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return "PageHeaderV2Entity(data=" + this.data + ")";
    }
}
