package in.swiggy.android.widget.grid.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f71633a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GridAutoScrollTypeUi f71634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f71635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f71636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f71637f;

    public j1(boolean z, boolean z2, GridAutoScrollTypeUi gridAutoScrollTypeUi, long j2, long j3, boolean z3) {
        gridAutoScrollTypeUi.getClass();
        this.f71633a = z;
        this.b = z2;
        this.f71634c = gridAutoScrollTypeUi;
        this.f71635d = j2;
        this.f71636e = j3;
        this.f71637f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return this.f71633a == j1Var.f71633a && this.b == j1Var.b && this.f71634c == j1Var.f71634c && this.f71635d == j1Var.f71635d && this.f71636e == j1Var.f71636e && this.f71637f == j1Var.f71637f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f71637f) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c((this.f71634c.hashCode() + defpackage.w.c(Boolean.hashCode(this.f71633a) * 31, 31, this.b)) * 31, 31, this.f71635d), 31, this.f71636e);
    }

    public final String toString() {
        StringBuilder sbQ = com.swiggy.assure.v1.x0.q("GridScrollUiModel(userScrollEnabled=", ", shouldSnap=", ", autoScrollType=", this.f71633a, this.b);
        sbQ.append(this.f71634c);
        sbQ.append(", autoScrollDurationMillis=");
        sbQ.append(this.f71635d);
        androidx.camera.camera2.internal.l.C(this.f71636e, ", resetAfterInteractionMillis=", ", isCircular=", sbQ);
        return defpackage.w.q(sbQ, this.f71637f, ")");
    }
}
