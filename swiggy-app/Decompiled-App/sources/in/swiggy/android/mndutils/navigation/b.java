package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f57230a;
    public final BusinessLine b;

    public b(Address address, BusinessLine businessLine) {
        address.getClass();
        businessLine.getClass();
        this.f57230a = address;
        this.b = businessLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f57230a, bVar.f57230a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (((this.f57230a.hashCode() * 31) + 2043351539) * 31);
    }

    public final String toString() {
        return "AddAddressForOFO(address=" + this.f57230a + ", source=ofo-add-address, businessLine=" + this.b + ")";
    }
}
