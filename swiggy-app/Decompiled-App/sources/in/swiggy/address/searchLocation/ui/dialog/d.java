package in.swiggy.address.searchLocation.ui.dialog;

import in.swiggy.android.menu.header.s;
import in.swiggy.android.tejas.feature.address.model.Address;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Address f28748c;

    public d(Address address) {
        this.f28748c = address;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f28748c.equals(((d) obj).f28748c);
    }

    public final int hashCode() {
        return this.f28748c.hashCode();
    }

    public final String toString() {
        return "DELETE_ADDRESS(address=" + this.f28748c + ")";
    }
}
