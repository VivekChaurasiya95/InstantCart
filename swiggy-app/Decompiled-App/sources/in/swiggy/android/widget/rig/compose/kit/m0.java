package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f77759a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f77760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f77761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f77762e;

    public m0(String str, String str2, boolean z, boolean z2, boolean z3) {
        str.getClass();
        str2.getClass();
        this.f77759a = z;
        this.b = z2;
        this.f77760c = z3;
        this.f77761d = str;
        this.f77762e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return this.f77759a == m0Var.f77759a && this.b == m0Var.b && this.f77760c == m0Var.f77760c && Intrinsics.e(this.f77761d, m0Var.f77761d) && Intrinsics.e(this.f77762e, m0Var.f77762e);
    }

    public final int hashCode() {
        return this.f77762e.hashCode() + defpackage.w.b(defpackage.w.c(defpackage.w.c(Boolean.hashCode(this.f77759a) * 31, 31, this.b), 31, this.f77760c), 31, this.f77761d);
    }

    public final String toString() {
        StringBuilder sbQ = com.swiggy.assure.v1.x0.q("RigRestaurantCardFavoriteUiModel(isVisible=", ", isFavorite=", ", isLoading=", this.f77759a, this.b);
        androidx.compose.ui.unit.a.B(sbQ, this.f77760c, ", contentDescription=", this.f77761d, ", actionLabel=");
        return androidx.camera.camera2.internal.l.v(sbQ, this.f77762e, ")");
    }
}
