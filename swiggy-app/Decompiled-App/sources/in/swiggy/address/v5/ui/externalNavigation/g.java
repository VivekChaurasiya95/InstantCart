package in.swiggy.address.v5.ui.externalNavigation;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.addresskit.models.AddressPageMetaData;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f29052a;
    public final AddressPageMetaData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29053c;

    public g(Address address, AddressPageMetaData addressPageMetaData, String str) {
        address.getClass();
        addressPageMetaData.getClass();
        this.f29052a = address;
        this.b = addressPageMetaData;
        this.f29053c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f29052a, gVar.f29052a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f29053c, gVar.f29053c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f29052a.hashCode() * 31)) * 31;
        String str = this.f29053c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SecondStepNavigationState(address=");
        sb.append(this.f29052a);
        sb.append(", addressPageMetaData=");
        sb.append(this.b);
        sb.append(", placeType=");
        return l.v(sb, this.f29053c, ")");
    }
}
