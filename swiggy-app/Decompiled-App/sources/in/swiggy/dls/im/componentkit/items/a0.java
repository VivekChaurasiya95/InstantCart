package in.swiggy.dls.im.componentkit.items;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f83750a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f83751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f83752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f83753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f83754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f83755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f83756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f83757i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f83758j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f83759k;

    public /* synthetic */ a0(int i2, int i3, String str, boolean z, boolean z2, boolean z3, String str2, ArrayList arrayList, String str3, int i4) {
        this(i2, i3, str, z, z2, (i4 & 32) == 0, (i4 & 64) != 0 ? false : z3, (i4 & 128) == 0, (i4 & 256) != 0 ? null : str2, (i4 & 512) != 0 ? null : arrayList, (i4 & 1024) != 0 ? null : str3);
    }

    public static a0 a(a0 a0Var, boolean z, boolean z2, List list, int i2) {
        int i3 = a0Var.f83750a;
        int i4 = a0Var.b;
        String str = a0Var.f83751c;
        if ((i2 & 8) != 0) {
            z = a0Var.f83752d;
        }
        boolean z3 = z;
        boolean z4 = a0Var.f83753e;
        if ((i2 & 32) != 0) {
            z2 = a0Var.f83754f;
        }
        boolean z5 = z2;
        boolean z6 = a0Var.f83755g;
        boolean z7 = a0Var.f83756h;
        String str2 = a0Var.f83757i;
        List list2 = (i2 & 512) != 0 ? a0Var.f83758j : list;
        String str3 = a0Var.f83759k;
        a0Var.getClass();
        str.getClass();
        return new a0(i3, i4, str, z3, z4, z5, z6, z7, str2, list2, str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f83750a == a0Var.f83750a && this.b == a0Var.b && Intrinsics.e(this.f83751c, a0Var.f83751c) && this.f83752d == a0Var.f83752d && this.f83753e == a0Var.f83753e && this.f83754f == a0Var.f83754f && this.f83755g == a0Var.f83755g && this.f83756h == a0Var.f83756h && Intrinsics.e(this.f83757i, a0Var.f83757i) && Intrinsics.e(this.f83758j, a0Var.f83758j) && Intrinsics.e(this.f83759k, a0Var.f83759k);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f83750a) * 31, 31), 31, this.f83751c), 31, this.f83752d), 31, this.f83753e), 31, this.f83754f), 31, this.f83755g), 31, this.f83756h);
        String str = this.f83757i;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.f83758j;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.f83759k;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("MaxSaverPriceDataModel(price=", ", mov=", this.f83750a, this.b, ", discount=");
        androidx.compose.ui.unit.a.A(sbU, this.f83751c, ", isUnlocked=", this.f83752d, ", isAvailable=");
        com.airbnb.lottie.compose.a.A(sbU, this.f83753e, ", handleUiTruncations=", this.f83754f, ", renderedAtItemLevel=");
        com.airbnb.lottie.compose.a.A(sbU, this.f83755g, ", isInstarush=", this.f83756h, ", instarushEndTime=");
        androidx.activity.a.A(sbU, this.f83757i, ", maxSaverOfferHighlight=", this.f83758j, ", pricePerUnit=");
        return androidx.camera.camera2.internal.l.v(sbU, this.f83759k, ")");
    }

    public a0(int i2, int i3, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str2, List list, String str3) {
        this.f83750a = i2;
        this.b = i3;
        this.f83751c = str;
        this.f83752d = z;
        this.f83753e = z2;
        this.f83754f = z3;
        this.f83755g = z4;
        this.f83756h = z5;
        this.f83757i = str2;
        this.f83758j = list;
        this.f83759k = str3;
    }
}
