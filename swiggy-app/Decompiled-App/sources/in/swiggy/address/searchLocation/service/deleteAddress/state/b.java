package in.swiggy.address.searchLocation.service.deleteAddress.state;

import in.swiggy.android.tejas.feature.address.model.Address;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends in.swiggy.android.dovoucher.di.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Address f28505c;

    public b(Address address) {
        this.f28505c = address;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f28505c.equals(((b) obj).f28505c);
    }

    public final int hashCode() {
        return this.f28505c.hashCode();
    }

    public final String toString() {
        return "DISMISS(address=" + this.f28505c + ")";
    }
}
