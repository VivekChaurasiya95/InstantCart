package in.swiggy.android.imCart.listeners;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f52386f;

    public g(String str, String str2, String str3, int i2) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f52383c = str;
        this.f52384d = str2;
        this.f52385e = str3;
        this.f52386f = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f52383c, gVar.f52383c) && Intrinsics.e(this.f52384d, gVar.f52384d) && Intrinsics.e(this.f52385e, gVar.f52385e) && this.f52386f == gVar.f52386f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f52386f) + w.b(w.b(this.f52383c.hashCode() * 31, 31, this.f52384d), 31, this.f52385e);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SalePrice(halfCardText=", this.f52383c, ", productId=", this.f52384d, ", variantId=");
        sbW.append(this.f52385e);
        sbW.append(", maxAllowedQuantity=");
        sbW.append(this.f52386f);
        sbW.append(")");
        return sbW.toString();
    }
}
