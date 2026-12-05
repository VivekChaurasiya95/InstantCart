package in.swiggy.android.dish.model;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends ListingCardEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43734a;

    public d(int i2) {
        super(null, null, false, null, 15, null);
        this.f43734a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f43734a == ((d) obj).f43734a;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return Integer.valueOf(this.f43734a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f43734a);
    }

    public final String toString() {
        return l.j(this.f43734a, "ReorderFooterEntity(data=", ")");
    }
}
