package in.swiggy.android.widget.rig.compose.kit;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f77734a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f77735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f77736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f77737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f77738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f77739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b1 f77740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f77741i;

    public k0(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2, b1 b1Var, List list) {
        list.getClass();
        this.f77734a = z;
        this.b = z2;
        this.f77735c = z3;
        this.f77736d = z4;
        this.f77737e = z5;
        this.f77738f = str;
        this.f77739g = str2;
        this.f77740h = b1Var;
        this.f77741i = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f77734a == k0Var.f77734a && this.b == k0Var.b && this.f77735c == k0Var.f77735c && this.f77736d == k0Var.f77736d && this.f77737e == k0Var.f77737e && Intrinsics.e(this.f77738f, k0Var.f77738f) && Intrinsics.e(this.f77739g, k0Var.f77739g) && Intrinsics.e(this.f77740h, k0Var.f77740h) && Intrinsics.e(this.f77741i, k0Var.f77741i);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(Boolean.hashCode(this.f77734a) * 31, 31, this.b), 31, this.f77735c), 31, this.f77736d), 31, this.f77737e);
        String str = this.f77738f;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f77739g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        b1 b1Var = this.f77740h;
        return this.f77741i.hashCode() + ((iHashCode2 + (b1Var != null ? b1Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbQ = com.swiggy.assure.v1.x0.q("RigRestaurantCardExplicitSignalUiModel(isVisible=", ", isLoading=", ", showNetworkLoading=", this.f77734a, this.b);
        com.airbnb.lottie.compose.a.A(sbQ, this.f77735c, ", showCrossIcon=", this.f77736d, ", isMenuExpanded=");
        androidx.compose.ui.unit.a.B(sbQ, this.f77737e, ", contentDescription=", this.f77738f, ", actionLabel=");
        sbQ.append(this.f77739g);
        sbQ.append(", tooltip=");
        sbQ.append(this.f77740h);
        sbQ.append(", actions=");
        return androidx.appcompat.widget.a1.m(sbQ, this.f77741i, ")");
    }
}
