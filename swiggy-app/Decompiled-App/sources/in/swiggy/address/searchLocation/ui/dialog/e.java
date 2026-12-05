package in.swiggy.address.searchLocation.ui.dialog;

import in.swiggy.android.menu.header.s;
import in.swiggy.android.tejas.feature.address.model.Address;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Address f28749c;

    public e(Address address) {
        this.f28749c = address;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f28749c.equals(((e) obj).f28749c);
    }

    public final int hashCode() {
        return this.f28749c.hashCode();
    }

    public final String toString() {
        return "DISMISS(address=" + this.f28749c + ")";
    }
}
