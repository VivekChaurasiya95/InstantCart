package in.swiggy.android.dishkit;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingCardEntity f43891a;

    public o(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        this.f43891a = listingCardEntity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Intrinsics.e(this.f43891a, ((o) obj).f43891a);
    }

    public final int hashCode() {
        return this.f43891a.hashCode();
    }

    public final String toString() {
        return "EntityAction(entity=" + this.f43891a + ")";
    }
}
