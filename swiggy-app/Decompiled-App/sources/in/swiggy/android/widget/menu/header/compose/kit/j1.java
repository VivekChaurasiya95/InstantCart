package in.swiggy.android.widget.menu.header.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75553a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f75555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75556e;

    public j1(String str, String str2, String str3, boolean z, String str4) {
        this.f75553a = str;
        this.b = str2;
        this.f75554c = str3;
        this.f75555d = z;
        this.f75556e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return this.f75553a.equals(j1Var.f75553a) && this.b.equals(j1Var.b) && this.f75554c.equals(j1Var.f75554c) && this.f75555d == j1Var.f75555d && Intrinsics.e(this.f75556e, j1Var.f75556e);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(this.f75553a.hashCode() * 31, 31, this.b), 31, this.f75554c), 31, this.f75555d);
        String str = this.f75556e;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuHeaderReviewSummaryUiData(title=", this.f75553a, ", summary=", this.b, ", ratingDescription=");
        androidx.compose.ui.unit.a.A(sbW, this.f75554c, ", showRating=", this.f75555d, ", readReviewsLink=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f75556e, ")");
    }
}
