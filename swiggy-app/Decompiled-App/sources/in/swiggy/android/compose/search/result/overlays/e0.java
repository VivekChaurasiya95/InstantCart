package in.swiggy.android.compose.search.result.overlays;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f37026a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f37031g;

    public e0(q qVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f2) {
        this.f37026a = qVar;
        this.b = z;
        this.f37027c = z2;
        this.f37028d = z3;
        this.f37029e = z4;
        this.f37030f = z5;
        this.f37031g = f2;
    }

    public static e0 a(e0 e0Var, q qVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f2, int i2) {
        if ((i2 & 1) != 0) {
            qVar = e0Var.f37026a;
        }
        q qVar2 = qVar;
        if ((i2 & 2) != 0) {
            z = e0Var.b;
        }
        boolean z6 = z;
        if ((i2 & 4) != 0) {
            z2 = e0Var.f37027c;
        }
        boolean z7 = z2;
        if ((i2 & 8) != 0) {
            z3 = e0Var.f37028d;
        }
        boolean z8 = z3;
        if ((i2 & 16) != 0) {
            z4 = e0Var.f37029e;
        }
        boolean z9 = z4;
        if ((i2 & 32) != 0) {
            z5 = e0Var.f37030f;
        }
        boolean z10 = z5;
        if ((i2 & 64) != 0) {
            f2 = e0Var.f37031g;
        }
        e0Var.getClass();
        return new e0(qVar2, z6, z7, z8, z9, z10, f2);
    }

    public final float b() {
        return this.f37031g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.f37026a, e0Var.f37026a) && this.b == e0Var.b && this.f37027c == e0Var.f37027c && this.f37028d == e0Var.f37028d && this.f37029e == e0Var.f37029e && this.f37030f == e0Var.f37030f && Float.compare(this.f37031g, e0Var.f37031g) == 0;
    }

    public final int hashCode() {
        q qVar = this.f37026a;
        return Float.hashCode(this.f37031g) + defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c((qVar == null ? 0 : qVar.hashCode()) * 31, 31, this.b), 31, this.f37027c), 31, this.f37028d), 31, this.f37029e), 31, this.f37030f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchContextualTriggerState(content=");
        sb.append(this.f37026a);
        sb.append(", shown=");
        sb.append(this.b);
        sb.append(", expanded=");
        com.airbnb.lottie.compose.a.A(sb, this.f37027c, ", moveDirectlyToCollapsed=", this.f37028d, ", inForeground=");
        com.airbnb.lottie.compose.a.A(sb, this.f37029e, ", canShow=", this.f37030f, ", bottomMarginPx=");
        return androidx.activity.a.h(this.f37031g, ")", sb);
    }

    public /* synthetic */ e0() {
        this(null, false, true, false, false, true, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }
}
