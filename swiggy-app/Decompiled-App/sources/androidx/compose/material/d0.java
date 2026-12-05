package androidx.compose.material;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f5512a = new androidx.compose.runtime.z2(new defpackage.h(8));

    public static final long a(c0 c0Var, long j2) {
        long jD = c0Var.d();
        androidx.compose.runtime.h1 h1Var = c0Var.f5482i;
        androidx.compose.runtime.h1 h1Var2 = c0Var.f5481h;
        if (androidx.compose.ui.graphics.a0.d(j2, jD)) {
            return ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) h1Var2).getValue()).f7017a;
        }
        if (androidx.compose.ui.graphics.a0.d(j2, c0Var.e())) {
            return ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) h1Var2).getValue()).f7017a;
        }
        if (androidx.compose.ui.graphics.a0.d(j2, c0Var.f())) {
            return ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) h1Var).getValue()).f7017a;
        }
        if (androidx.compose.ui.graphics.a0.d(j2, ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) c0Var.f5477d).getValue()).f7017a)) {
            return ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) h1Var).getValue()).f7017a;
        }
        if (androidx.compose.ui.graphics.a0.d(j2, c0Var.a())) {
            return ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) c0Var.f5483j).getValue()).f7017a;
        }
        if (androidx.compose.ui.graphics.a0.d(j2, c0Var.g())) {
            return c0Var.c();
        }
        return androidx.compose.ui.graphics.a0.d(j2, c0Var.b()) ? ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.w2) c0Var.f5485l).getValue()).f7017a : androidx.compose.ui.graphics.a0.f7015k;
    }

    public static final long b(long j2, androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.j0(-583917585);
        long jA = a((c0) i0Var.k(f5512a), j2);
        if (jA == 16) {
            jA = ((androidx.compose.ui.graphics.a0) i0Var.k(i0.f5646a)).f7017a;
        }
        i0Var.s(false);
        return jA;
    }

    public static c0 c(long j2, long j3, long j4, long j5, long j6, long j7, int i2) {
        long jC = (i2 & 1) != 0 ? androidx.compose.ui.graphics.i0.c(4284612846L) : j2;
        long jC2 = (i2 & 2) != 0 ? androidx.compose.ui.graphics.i0.c(4281794739L) : j3;
        long jC3 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.i0.c(4278442694L) : j4;
        long jC4 = (i2 & 8) != 0 ? androidx.compose.ui.graphics.i0.c(4278290310L) : j5;
        long j8 = androidx.compose.ui.graphics.a0.f7009e;
        long j9 = (i2 & 32) != 0 ? j8 : j6;
        long jC5 = (i2 & 64) != 0 ? androidx.compose.ui.graphics.i0.c(4289724448L) : j7;
        long j10 = androidx.compose.ui.graphics.a0.b;
        return new c0(jC, jC2, jC3, jC4, j8, j9, jC5, j8, j10, j10, j10, j8, true);
    }
}
