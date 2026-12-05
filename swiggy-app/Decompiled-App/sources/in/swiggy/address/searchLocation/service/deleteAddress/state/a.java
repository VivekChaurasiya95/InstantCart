package in.swiggy.address.searchLocation.service.deleteAddress.state;

import in.swiggy.android.tejas.feature.address.model.Address;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends in.swiggy.android.dovoucher.di.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Address f28504c;

    public a(Address address) {
        this.f28504c = address;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f28504c.equals(((a) obj).f28504c);
    }

    public final int hashCode() {
        return this.f28504c.hashCode();
    }

    public final String toString() {
        return "DELETE_ADDRESS(address=" + this.f28504c + ")";
    }
}
