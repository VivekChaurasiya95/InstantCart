package in.swiggy.android.track.v4.navigation;

import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j1 extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f66878a;
    public final String b;

    public j1(Address address, String str) {
        str.getClass();
        this.f66878a = address;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return this.f66878a.equals(j1Var.f66878a) && Intrinsics.e(this.b, j1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f66878a.hashCode() * 31);
    }

    public final String toString() {
        return "LaunchDirectionsToReach(address=" + this.f66878a + ", orderId=" + this.b + ")";
    }
}
