package in.swiggy.android.mxn.feature.menu.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingCardEntity f59103a;
    public final LinkedHashMap b;

    public a(ListingCardEntity listingCardEntity, LinkedHashMap linkedHashMap) {
        this.f59103a = listingCardEntity;
        this.b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f59103a, aVar.f59103a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        ListingCardEntity listingCardEntity = this.f59103a;
        return this.b.hashCode() + ((listingCardEntity == null ? 0 : listingCardEntity.hashCode()) * 31);
    }

    public final String toString() {
        return "MenuExitPayload(cacheSrw=" + this.f59103a + ", attributes=" + this.b + ")";
    }
}
