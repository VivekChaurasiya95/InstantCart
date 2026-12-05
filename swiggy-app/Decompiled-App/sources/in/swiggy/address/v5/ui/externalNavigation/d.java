package in.swiggy.address.v5.ui.externalNavigation;

import in.swiggy.android.addresskit.models.AddressPageMetaData;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f29049a;
    public final AddressPageMetaData b;

    public d(Address address, AddressPageMetaData addressPageMetaData) {
        address.getClass();
        addressPageMetaData.getClass();
        this.f29049a = address;
        this.b = addressPageMetaData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f29049a, dVar.f29049a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f29049a.hashCode() * 31);
    }

    public final String toString() {
        return "ModifiedAddressNavigationState(address=" + this.f29049a + ", addressPageMetaData=" + this.b + ")";
    }
}
