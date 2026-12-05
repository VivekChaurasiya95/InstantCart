package androidx.compose.material;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements androidx.compose.ui.graphics.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5982a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t0(Object obj, int i2) {
        this.f5982a = i2;
        this.b = obj;
    }

    @Override // androidx.compose.ui.graphics.d0
    public final long a() {
        int i2 = this.f5982a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                u0 u0Var = (u0) obj;
                long jA = u0Var.t.a();
                if (jA != 16) {
                    return jA;
                }
                x2 x2Var = (x2) androidx.compose.ui.node.c0.a(u0Var, y2.f6084a);
                if (x2Var != null) {
                    long j2 = x2Var.f6072a;
                    if (j2 != 16) {
                        return j2;
                    }
                }
                long j3 = ((androidx.compose.ui.graphics.a0) androidx.compose.ui.node.c0.a(u0Var, i0.f5646a)).f7017a;
                return (((c0) androidx.compose.ui.node.c0.a(u0Var, d0.f5512a)).h() || ((double) androidx.compose.ui.graphics.i0.l(j3)) >= 0.5d) ? j3 : androidx.compose.ui.graphics.a0.f7009e;
            default:
                return ((z2) obj).f6110c;
        }
    }
}
