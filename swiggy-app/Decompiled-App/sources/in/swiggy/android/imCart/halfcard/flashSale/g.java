package in.swiggy.android.imCart.halfcard.flashSale;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52366a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52368d;

    public g(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f52366a = str;
        this.b = str2;
        this.f52367c = str3;
        this.f52368d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f52366a, gVar.f52366a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f52367c, gVar.f52367c) && Intrinsics.e(this.f52368d, gVar.f52368d);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f52366a.hashCode() * 31, 31, this.b), 31, this.f52367c);
        String str = this.f52368d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return l.w(w.w("SalePriceThreshold(halfCardText=", this.f52366a, ", productId=", this.b, ", variantId="), this.f52367c, ", screenName=", this.f52368d, ")");
    }
}
