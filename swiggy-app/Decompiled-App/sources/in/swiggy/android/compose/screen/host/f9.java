package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f9 implements k9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34918a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r9 f34921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f34922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f34923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f34924h;

    public f9(int i2, String str, String str2, String str3, r9 r9Var, boolean z, boolean z2, int i3) {
        this.f34918a = i2;
        this.b = str;
        this.f34919c = str2;
        this.f34920d = str3;
        this.f34921e = r9Var;
        this.f34922f = z;
        this.f34923g = z2;
        this.f34924h = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f9)) {
            return false;
        }
        f9 f9Var = (f9) obj;
        return this.f34918a == f9Var.f34918a && Intrinsics.e(this.b, f9Var.b) && Intrinsics.e(this.f34919c, f9Var.f34919c) && Intrinsics.e(this.f34920d, f9Var.f34920d) && this.f34921e.equals(f9Var.f34921e) && this.f34922f == f9Var.f34922f && this.f34923g == f9Var.f34923g && this.f34924h == f9Var.f34924h;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f34918a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f34919c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f34920d;
        return Integer.hashCode(this.f34924h) + defpackage.w.c(defpackage.w.c((this.f34921e.hashCode() + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31, 31, this.f34922f), 31, this.f34923g);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f34918a, "Cart(itemCount=", ", price=", this.b, ", originalPrice=");
        androidx.compose.ui.unit.a.z(sbN, this.f34919c, ", cartRestaurantName=", this.f34920d, ", nudge=");
        sbN.append(this.f34921e);
        sbN.append(", isToing=");
        sbN.append(this.f34922f);
        sbN.append(", useProgressSurfaceTreatment=");
        sbN.append(this.f34923g);
        sbN.append(", shakeRequestKey=");
        sbN.append(this.f34924h);
        sbN.append(")");
        return sbN.toString();
    }
}
