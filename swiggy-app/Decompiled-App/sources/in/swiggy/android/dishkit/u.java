package in.swiggy.android.dishkit;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingCardEntity f43897a;

    public u(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        this.f43897a = listingCardEntity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && Intrinsics.e(this.f43897a, ((u) obj).f43897a);
    }

    public final int hashCode() {
        return this.f43897a.hashCode();
    }

    public final String toString() {
        return "LaunchComboPdp(entity=" + this.f43897a + ")";
    }
}
