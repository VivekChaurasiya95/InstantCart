package in.swiggy.android.compose.instamart.print.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33681a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f33686g;

    public g(String str, String str2, String str3, boolean z, int i2, String str4, boolean z2) {
        androidx.compose.ui.unit.a.u(str, str2, str4);
        this.f33681a = str;
        this.b = str2;
        this.f33682c = str3;
        this.f33683d = i2;
        this.f33684e = str4;
        this.f33685f = z;
        this.f33686g = z2;
    }

    public static g a(g gVar, boolean z, boolean z2, int i2) {
        String str = gVar.f33681a;
        String str2 = gVar.b;
        String str3 = gVar.f33682c;
        int i3 = gVar.f33683d;
        String str4 = gVar.f33684e;
        if ((i2 & 32) != 0) {
            z = gVar.f33685f;
        }
        boolean z3 = z;
        if ((i2 & 64) != 0) {
            z2 = gVar.f33686g;
        }
        str.getClass();
        str2.getClass();
        str4.getClass();
        return new g(str, str2, str3, z3, i3, str4, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f33681a, gVar.f33681a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f33682c, gVar.f33682c) && this.f33683d == gVar.f33683d && Intrinsics.e(this.f33684e, gVar.f33684e) && this.f33685f == gVar.f33685f && this.f33686g == gVar.f33686g;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f33681a.hashCode() * 31, 31, this.b);
        String str = this.f33682c;
        return Boolean.hashCode(this.f33686g) + defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.f33683d, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f33684e), 31, this.f33685f);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("DocPreviewUiItem(docId=", this.f33681a, ", docName=", this.b, ", thumbnailUrl=");
        androidx.compose.ui.unit.a.y(sbW, this.f33682c, ", pageCount=", this.f33683d, ", indexLabel=");
        androidx.compose.ui.unit.a.A(sbW, this.f33684e, ", isGrayScale=", this.f33685f, ", isPortrait=");
        return defpackage.w.q(sbW, this.f33686g, ")");
    }
}
