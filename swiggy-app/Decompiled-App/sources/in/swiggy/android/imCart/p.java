package in.swiggy.android.imCart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52434a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52437e;

    public p(String str, String str2, String str3, String str4, String str5) {
        this.f52434a = str;
        this.b = str2;
        this.f52435c = str3;
        this.f52436d = str4;
        this.f52437e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f52434a.equals(pVar.f52434a) && Intrinsics.e(this.b, pVar.b) && Intrinsics.e(this.f52435c, pVar.f52435c) && Intrinsics.e(this.f52436d, pVar.f52436d) && Intrinsics.e(this.f52437e, pVar.f52437e);
    }

    public final int hashCode() {
        int iHashCode = this.f52434a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f52435c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f52436d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f52437e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("Show(productId=", this.f52434a, ", uniqueItemId=", this.b, ", superCategory=");
        androidx.compose.ui.unit.a.z(sbW, this.f52435c, ", category=", this.f52436d, ", brandName=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f52437e, ")");
    }
}
