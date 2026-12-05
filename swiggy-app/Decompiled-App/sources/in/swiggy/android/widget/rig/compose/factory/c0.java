package in.swiggy.android.widget.rig.compose.factory;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f77467a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f77468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f77469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f77470e;

    public c0(boolean z, boolean z2, boolean z3, String str, Long l2) {
        this.f77467a = z;
        this.b = z2;
        this.f77468c = z3;
        this.f77469d = str;
        this.f77470e = l2;
    }

    public static c0 a(c0 c0Var, boolean z, boolean z2, boolean z3, String str, Long l2, int i2) {
        if ((i2 & 1) != 0) {
            z = c0Var.f77467a;
        }
        boolean z4 = z;
        if ((i2 & 2) != 0) {
            z2 = c0Var.b;
        }
        boolean z5 = z2;
        if ((i2 & 4) != 0) {
            z3 = c0Var.f77468c;
        }
        boolean z6 = z3;
        if ((i2 & 8) != 0) {
            str = c0Var.f77469d;
        }
        String str2 = str;
        if ((i2 & 16) != 0) {
            l2 = c0Var.f77470e;
        }
        c0Var.getClass();
        return new c0(z4, z5, z6, str2, l2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f77467a == c0Var.f77467a && this.b == c0Var.b && this.f77468c == c0Var.f77468c && Intrinsics.e(this.f77469d, c0Var.f77469d) && Intrinsics.e(this.f77470e, c0Var.f77470e);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.c(Boolean.hashCode(this.f77467a) * 31, 31, this.b), 31, this.f77468c);
        String str = this.f77469d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.f77470e;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbQ = x0.q("RigRestaurantCardExplicitSignalState(isLoading=", ", showCrossIcon=", ", isMenuExpanded=", this.f77467a, this.b);
        androidx.compose.ui.unit.a.B(sbQ, this.f77468c, ", tooltipText=", this.f77469d, ", tooltipDurationMillis=");
        sbQ.append(this.f77470e);
        sbQ.append(")");
        return sbQ.toString();
    }
}
