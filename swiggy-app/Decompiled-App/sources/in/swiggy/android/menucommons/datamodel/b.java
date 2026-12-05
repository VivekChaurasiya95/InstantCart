package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingCardEntity f56042a;

    public b(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        this.f56042a = listingCardEntity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f56042a, ((b) obj).f56042a);
    }

    public final int hashCode() {
        return this.f56042a.hashCode();
    }

    public final String toString() {
        return "CheckForCrossSellFromPdp(entity=" + this.f56042a + ")";
    }
}
