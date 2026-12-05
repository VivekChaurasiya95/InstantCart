package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlowLayoutOverflow$OverflowType f3661a;
    public androidx.compose.ui.layout.y0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.layout.t1 f3662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.layout.y0 f3663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.ui.layout.t1 f3664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.collection.n f3665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.collection.n f3666g;

    public w0(FlowLayoutOverflow$OverflowType flowLayoutOverflow$OverflowType) {
        this.f3661a = flowLayoutOverflow$OverflowType;
    }

    public final androidx.collection.n a(int i2, int i3, boolean z) {
        int i4 = v0.f3659a[this.f3661a.ordinal()];
        if (i4 == 1 || i4 == 2) {
            return null;
        }
        if (i4 == 3) {
            if (z) {
                return this.f3665f;
            }
            return null;
        }
        if (i4 != 4) {
            androidx.work.impl.model.p.j();
            return null;
        }
        if (z) {
            return this.f3665f;
        }
        if (i2 + 1 < 0 || i3 < 0) {
            return null;
        }
        return this.f3666g;
    }

    public final void b(androidx.compose.ui.layout.y0 y0Var, androidx.compose.ui.layout.y0 y0Var2, long j2) {
        long jB = c.b(j2, LayoutOrientation.Horizontal);
        if (y0Var != null) {
            int iH = y0Var.H(androidx.compose.ui.unit.b.h(jB));
            this.f3665f = new androidx.collection.n(androidx.collection.n.a(iH, y0Var.y(iH)));
            this.b = y0Var;
            this.f3662c = null;
        }
        if (y0Var2 != null) {
            int iH2 = y0Var2.H(androidx.compose.ui.unit.b.h(jB));
            this.f3666g = new androidx.collection.n(androidx.collection.n.a(iH2, y0Var2.y(iH2)));
            this.f3663d = y0Var2;
            this.f3664e = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w0) && this.f3661a == ((w0) obj).f3661a;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + androidx.camera.camera2.internal.l.b(0, this.f3661a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "FlowLayoutOverflowState(type=" + this.f3661a + ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)";
    }
}
