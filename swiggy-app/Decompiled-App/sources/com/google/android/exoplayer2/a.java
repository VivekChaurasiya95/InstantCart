package com.google.android.exoplayer2;

import android.util.Pair;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends c2 {
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.j1 f16844c;

    public a(com.google.android.exoplayer2.source.j1 j1Var) {
        this.f16844c = j1Var;
        this.b = j1Var.getLength();
    }

    @Override // com.google.android.exoplayer2.c2
    public final int a(boolean z) {
        if (this.b != 0) {
            int iF = z ? this.f16844c.f() : 0;
            while (x(iF).p()) {
                iF = w(iF, z);
                if (iF == -1) {
                }
            }
            return x(iF).a(z) + v(iF);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int b(Object obj) {
        int iB;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iQ = q(obj2);
        if (iQ == -1 || (iB = x(iQ).b(obj3)) == -1) {
            return -1;
        }
        return u(iQ) + iB;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int c(boolean z) {
        int i2 = this.b;
        if (i2 != 0) {
            com.google.android.exoplayer2.source.j1 j1Var = this.f16844c;
            int iD = z ? j1Var.d() : i2 - 1;
            while (x(iD).p()) {
                if (z) {
                    iD = j1Var.b(iD);
                } else {
                    iD = iD > 0 ? iD - 1 : -1;
                }
                if (iD == -1) {
                }
            }
            return x(iD).c(z) + v(iD);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int e(int i2, int i3, boolean z) {
        int iS = s(i2);
        int iV = v(iS);
        int iE = x(iS).e(i2 - iV, i3 == 2 ? 0 : i3, z);
        if (iE != -1) {
            return iV + iE;
        }
        int iW = w(iS, z);
        while (iW != -1 && x(iW).p()) {
            iW = w(iW, z);
        }
        if (iW != -1) {
            return x(iW).a(z) + v(iW);
        }
        if (i3 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.c2
    public final a2 f(int i2, a2 a2Var, boolean z) {
        int iR = r(i2);
        int iV = v(iR);
        x(iR).f(i2 - u(iR), a2Var, z);
        a2Var.f16859c += iV;
        if (z) {
            Object objT = t(iR);
            Object obj = a2Var.b;
            obj.getClass();
            a2Var.b = Pair.create(objT, obj);
        }
        return a2Var;
    }

    @Override // com.google.android.exoplayer2.c2
    public final a2 g(Object obj, a2 a2Var) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iQ = q(obj2);
        int iV = v(iQ);
        x(iQ).g(obj3, a2Var);
        a2Var.f16859c += iV;
        a2Var.b = obj;
        return a2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x002b, code lost:
    
        r0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x002b, code lost:
    
        r0 = r0 - 1;
     */
    @Override // com.google.android.exoplayer2.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int k(int i2, int i3, boolean z) {
        int iB;
        int iS = s(i2);
        int iV = v(iS);
        int iK = x(iS).k(i2 - iV, i3 == 2 ? 0 : i3, z);
        if (iK != -1) {
            return iV + iK;
        }
        com.google.android.exoplayer2.source.j1 j1Var = this.f16844c;
        if (z) {
            iB = j1Var.b(iS);
        } else {
            iB = iS > 0 ? iB - 1 : -1;
        }
        while (iB != -1 && x(iB).p()) {
            if (z) {
                iB = j1Var.b(iB);
            } else if (iB > 0) {
            }
        }
        if (iB != -1) {
            return x(iB).c(z) + v(iB);
        }
        if (i3 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.c2
    public final Object l(int i2) {
        int iR = r(i2);
        return Pair.create(t(iR), x(iR).l(i2 - u(iR)));
    }

    @Override // com.google.android.exoplayer2.c2
    public final b2 m(int i2, b2 b2Var, long j2) {
        int iS = s(i2);
        int iV = v(iS);
        int iU = u(iS);
        x(iS).m(i2 - iV, b2Var, j2);
        Object objT = t(iS);
        Object obj = b2.r;
        Object obj2 = b2Var.f17093a;
        if (obj != obj2) {
            objT = Pair.create(objT, obj2);
        }
        b2Var.f17093a = objT;
        b2Var.o += iU;
        b2Var.p += iU;
        return b2Var;
    }

    public abstract int q(Object obj);

    public abstract int r(int i2);

    public abstract int s(int i2);

    public abstract Object t(int i2);

    public abstract int u(int i2);

    public abstract int v(int i2);

    public final int w(int i2, boolean z) {
        if (z) {
            return this.f16844c.c(i2);
        }
        if (i2 < this.b - 1) {
            return i2 + 1;
        }
        return -1;
    }

    public abstract c2 x(int i2);
}
