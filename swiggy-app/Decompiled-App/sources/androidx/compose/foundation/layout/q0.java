package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0 f3621a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3623d;

    public q0(w0 w0Var, long j2, int i2, int i3) {
        this.f3621a = w0Var;
        this.b = j2;
        this.f3622c = i2;
        this.f3623d = i3;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003b  */
    public final p0 a(androidx.camera.camera2.internal.compat.workaround.a aVar, boolean z, int i2, int i3, int i4, int i5) {
        p0 p0Var;
        androidx.compose.ui.layout.y0 y0Var;
        androidx.collection.n nVar;
        androidx.compose.ui.layout.t1 t1Var;
        if (aVar.b) {
            w0 w0Var = this.f3621a;
            int i6 = v0.f3659a[w0Var.f3661a.ordinal()];
            boolean z2 = true;
            if (i6 == 1 || i6 == 2) {
                p0Var = null;
            } else {
                if (i6 != 3 && i6 != 4) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                if (z) {
                    y0Var = w0Var.b;
                    nVar = w0Var.f3665f;
                    t1Var = w0Var.f3662c;
                } else {
                    y0Var = (i2 < -1 || i3 < 0) ? null : w0Var.f3663d;
                    nVar = w0Var.f3666g;
                    t1Var = w0Var.f3664e;
                }
                if (y0Var == null) {
                    p0Var = null;
                } else {
                    nVar.getClass();
                    p0Var = new p0(y0Var, t1Var, nVar.f2172a);
                }
            }
            if (p0Var != null) {
                if (i2 < 0 || (i5 != 0 && (i4 - ((int) (p0Var.f3616a >> 32)) < 0 || i5 >= Integer.MAX_VALUE))) {
                    z2 = false;
                }
                p0Var.b = z2;
                return p0Var;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        if ((((int) (r22 >> 32)) - ((int) (r5 >> 32))) < 0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final androidx.camera.camera2.internal.compat.workaround.a b(boolean z, int i2, long j2, androidx.collection.n nVar, int i3, int i4, int i5, boolean z2, boolean z3) {
        long j3;
        int i6 = i4 + i5;
        if (nVar == null) {
            return new androidx.camera.camera2.internal.compat.workaround.a(true, true);
        }
        long j4 = nVar.f2172a;
        w0 w0Var = this.f3621a;
        if (w0Var.f3661a != FlowLayoutOverflow$OverflowType.Visible && (i3 >= Integer.MAX_VALUE || ((int) (j2 & 4294967295L)) - ((int) (j4 & 4294967295L)) < 0)) {
            return new androidx.camera.camera2.internal.compat.workaround.a(true, true);
        }
        int i7 = this.f3622c;
        int i8 = this.f3623d;
        long j5 = this.b;
        if (i2 != 0) {
            if (i2 >= Integer.MAX_VALUE) {
                j3 = 4294967295L;
            } else {
                j3 = 4294967295L;
            }
            return z2 ? new androidx.camera.camera2.internal.compat.workaround.a(true, true) : new androidx.camera.camera2.internal.compat.workaround.a(true, b(z, 0, androidx.collection.n.a(androidx.compose.ui.unit.b.i(j5), (((int) (j2 & j3)) - i8) - i5), new androidx.collection.n(androidx.collection.n.a(((int) (j4 >> 32)) - i7, (int) (j4 & j3))), i3 + 1, i6, 0, true, false).b);
        }
        j3 = 4294967295L;
        int i9 = (int) (j4 & j3);
        int iMax = Math.max(i5, i9) + i4;
        androidx.collection.n nVarA = z3 ? null : w0Var.a(i3, iMax, z);
        if (nVarA == null || (i2 + 1 < Integer.MAX_VALUE && ((((int) (j2 >> 32)) - ((int) (j4 >> 32))) - i7) - ((int) (nVarA.f2172a >> 32)) >= 0)) {
            return new androidx.camera.camera2.internal.compat.workaround.a(false, false);
        }
        if (z3) {
            return new androidx.camera.camera2.internal.compat.workaround.a(true, true);
        }
        boolean z4 = b(false, 0, androidx.collection.n.a(androidx.compose.ui.unit.b.i(j5), (((int) (j2 & j3)) - i8) - Math.max(i5, i9)), nVarA, i3 + 1, iMax, 0, true, true).b;
        return new androidx.camera.camera2.internal.compat.workaround.a(z4, z4);
    }
}
