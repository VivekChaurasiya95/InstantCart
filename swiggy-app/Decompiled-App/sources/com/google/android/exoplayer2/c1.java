package com.google.android.exoplayer2;

import android.os.Handler;
import android.util.Pair;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2 f17109a = new a2();
    public final b2 b = new b2();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.analytics.v f17110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f17111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a1 f17115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a1 f17116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a1 f17117j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17118k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f17119l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17120m;

    public c1(Handler handler, com.google.android.exoplayer2.analytics.v vVar) {
        this.f17110c = vVar;
        this.f17111d = handler;
    }

    public static com.google.android.exoplayer2.source.h0 l(c2 c2Var, Object obj, long j2, long j3, b2 b2Var, a2 a2Var) {
        c2Var.g(obj, a2Var);
        c2Var.n(a2Var.f16859c, b2Var);
        int iB = c2Var.b(obj);
        while (a2Var.f16860d == 0) {
            com.google.android.exoplayer2.source.ads.b bVar = a2Var.f16863g;
            if (bVar.f18168a <= 0 || !a2Var.g(bVar.f18170d) || a2Var.c(0L) != -1) {
                break;
            }
            int i2 = iB + 1;
            if (iB >= b2Var.p) {
                break;
            }
            c2Var.f(i2, a2Var, true);
            obj = a2Var.b;
            obj.getClass();
            iB = i2;
        }
        c2Var.g(obj, a2Var);
        int iC = a2Var.c(j2);
        return iC == -1 ? new com.google.android.exoplayer2.source.h0(obj, j3, a2Var.b(j2)) : new com.google.android.exoplayer2.source.h0(obj, iC, a2Var.f(iC), j3, -1);
    }

    public final a1 a() {
        a1 a1Var = this.f17115h;
        if (a1Var == null) {
            return null;
        }
        if (a1Var == this.f17116i) {
            this.f17116i = a1Var.f16856l;
        }
        a1Var.f();
        int i2 = this.f17118k - 1;
        this.f17118k = i2;
        if (i2 == 0) {
            this.f17117j = null;
            a1 a1Var2 = this.f17115h;
            this.f17119l = a1Var2.b;
            this.f17120m = a1Var2.f16850f.f17085a.f18411d;
        }
        this.f17115h = this.f17115h.f16856l;
        j();
        return this.f17115h;
    }

    public final void b() {
        if (this.f17118k == 0) {
            return;
        }
        a1 a1Var = this.f17115h;
        com.google.android.exoplayer2.util.c.j(a1Var);
        this.f17119l = a1Var.b;
        this.f17120m = a1Var.f16850f.f17085a.f18411d;
        while (a1Var != null) {
            a1Var.f();
            a1Var = a1Var.f16856l;
        }
        this.f17115h = null;
        this.f17117j = null;
        this.f17116i = null;
        this.f17118k = 0;
        j();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
    public final b1 c(c2 c2Var, a1 a1Var, long j2) {
        c2 c2Var2;
        long jLongValue;
        boolean z;
        Object obj;
        long j3;
        long j4;
        long j5;
        long j6;
        b1 b1Var = a1Var.f16850f;
        long j7 = a1Var.o;
        long j8 = b1Var.f17088e;
        long j9 = b1Var.f17086c;
        long j10 = (j7 + j8) - j2;
        boolean z2 = b1Var.f17090g;
        com.google.android.exoplayer2.source.h0 h0Var = b1Var.f17085a;
        a2 a2Var = this.f17109a;
        if (!z2) {
            boolean z3 = true;
            Object obj2 = h0Var.f18409a;
            int i2 = h0Var.f18412e;
            c2Var.g(obj2, a2Var);
            if (!h0Var.a()) {
                int iF = a2Var.f(i2);
                if (!a2Var.g(i2) || a2Var.e(i2, iF) != 3) {
                    z3 = false;
                }
                if (iF != a2Var.f16863g.a(i2).b && !z3) {
                    return e(c2Var, h0Var.f18409a, h0Var.f18412e, iF, b1Var.f17088e, h0Var.f18411d);
                }
                c2Var.g(obj2, a2Var);
                long jD = a2Var.d(i2);
                return f(c2Var, h0Var.f18409a, jD == Long.MIN_VALUE ? a2Var.f16860d : jD + a2Var.f16863g.a(i2).f18163f, b1Var.f17088e, h0Var.f18411d);
            }
            int i3 = h0Var.b;
            int i4 = a2Var.f16863g.a(i3).b;
            if (i4 == -1) {
                return null;
            }
            int iA = a2Var.f16863g.a(i3).a(h0Var.f18410c);
            if (iA < i4) {
                return e(c2Var, h0Var.f18409a, i3, iA, b1Var.f17086c, h0Var.f18411d);
            }
            if (j9 == -9223372036854775807L) {
                c2Var2 = c2Var;
                Pair pairJ = c2Var2.j(this.b, a2Var, a2Var.f16859c, -9223372036854775807L, Math.max(0L, j10));
                if (pairJ == null) {
                    return null;
                }
                jLongValue = ((Long) pairJ.second).longValue();
            } else {
                c2Var2 = c2Var;
                jLongValue = j9;
            }
            int i5 = h0Var.b;
            c2Var2.g(obj2, a2Var);
            long jD2 = a2Var.d(i5);
            return f(c2Var2, h0Var.f18409a, Math.max(jD2 == Long.MIN_VALUE ? a2Var.f16860d : jD2 + a2Var.f16863g.a(i5).f18163f, jLongValue), b1Var.f17086c, h0Var.f18411d);
        }
        long j11 = 0;
        int iD = c2Var.d(c2Var.b(h0Var.f18409a), this.f17109a, this.b, this.f17113f, this.f17114g);
        if (iD == -1) {
            return null;
        }
        int i6 = c2Var.f(iD, a2Var, true).f16859c;
        Object obj3 = a2Var.b;
        obj3.getClass();
        long j12 = h0Var.f18411d;
        if (c2Var.m(i6, this.b, 0L).o == iD) {
            z = true;
            Pair pairJ2 = c2Var.j(this.b, this.f17109a, i6, -9223372036854775807L, Math.max(0L, j10));
            if (pairJ2 == null) {
                return null;
            }
            Object obj4 = pairJ2.first;
            long jLongValue2 = ((Long) pairJ2.second).longValue();
            a1 a1Var2 = a1Var.f16856l;
            if (a1Var2 == null || !a1Var2.b.equals(obj4)) {
                j6 = this.f17112e;
                this.f17112e = 1 + j6;
            } else {
                j6 = a1Var2.f16850f.f17085a.f18411d;
            }
            obj = obj4;
            j3 = jLongValue2;
            j12 = j6;
            j11 = -9223372036854775807L;
        } else {
            z = true;
            obj = obj3;
            j3 = 0;
        }
        com.google.android.exoplayer2.source.h0 h0VarL = l(c2Var, obj, j3, j12, this.b, this.f17109a);
        if (j11 == -9223372036854775807L || j9 == -9223372036854775807L) {
            j4 = j3;
            j5 = j11;
        } else {
            boolean z4 = (c2Var.g(h0Var.f18409a, a2Var).f16863g.f18168a <= 0 || !a2Var.g(a2Var.f16863g.f18170d)) ? false : z;
            if (h0VarL.a() && z4) {
                j4 = j3;
                j5 = j9;
            } else if (z4) {
                j5 = j11;
                j4 = j9;
            } else {
                j4 = j3;
                j5 = j11;
            }
        }
        return d(c2Var, h0VarL, j5, j4);
    }

    public final b1 d(c2 c2Var, com.google.android.exoplayer2.source.h0 h0Var, long j2, long j3) {
        c2Var.g(h0Var.f18409a, this.f17109a);
        boolean zA = h0Var.a();
        Object obj = h0Var.f18409a;
        return zA ? e(c2Var, obj, h0Var.b, h0Var.f18410c, j2, h0Var.f18411d) : f(c2Var, obj, j3, j2, h0Var.f18411d);
    }

    public final b1 e(c2 c2Var, Object obj, int i2, int i3, long j2, long j3) {
        com.google.android.exoplayer2.source.h0 h0Var = new com.google.android.exoplayer2.source.h0(obj, i2, i3, j3, -1);
        a2 a2Var = this.f17109a;
        long jA = c2Var.g(obj, a2Var).a(i2, i3);
        long jMax = i3 == a2Var.f(i2) ? a2Var.f16863g.b : 0L;
        boolean zG = a2Var.g(i2);
        if (jA != -9223372036854775807L && jMax >= jA) {
            jMax = Math.max(0L, jA - 1);
        }
        return new b1(h0Var, jMax, j2, -9223372036854775807L, jA, zG, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ba  */
    public final b1 f(c2 c2Var, Object obj, long j2, long j3, long j4) {
        boolean z;
        boolean z2;
        long j5;
        long jD;
        long j6;
        long jMax;
        a2 a2Var = this.f17109a;
        c2Var.g(obj, a2Var);
        int iB = a2Var.b(j2);
        if (iB == -1) {
            com.google.android.exoplayer2.source.ads.b bVar = a2Var.f16863g;
            if (bVar.f18168a <= 0 || !a2Var.g(bVar.f18170d)) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else if (a2Var.g(iB) && a2Var.d(iB) == a2Var.f16860d) {
            com.google.android.exoplayer2.source.ads.a aVarA = a2Var.f16863g.a(iB);
            int i2 = aVarA.b;
            if (i2 == -1) {
                z = true;
                break;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    z = false;
                    break;
                }
                int i4 = aVarA.f18161d[i3];
                if (i4 == 0 || i4 == 1) {
                    z = true;
                    break;
                }
                i3++;
            }
            if (z) {
                z2 = false;
            } else {
                z2 = true;
                iB = -1;
            }
        } else {
            z2 = false;
        }
        com.google.android.exoplayer2.source.h0 h0Var = new com.google.android.exoplayer2.source.h0(obj, j4, iB);
        boolean z3 = !h0Var.a() && iB == -1;
        boolean zI = i(c2Var, h0Var);
        boolean zH = h(c2Var, h0Var, z3);
        boolean z4 = iB != -1 && a2Var.g(iB);
        if (iB == -1) {
            if (z2) {
                jD = a2Var.f16860d;
            } else {
                j5 = -9223372036854775807L;
            }
            if (j5 != -9223372036854775807L || j5 == Long.MIN_VALUE) {
                j6 = a2Var.f16860d;
            } else {
                j6 = j5;
            }
            if (j6 != -9223372036854775807L || j2 < j6) {
                jMax = j2;
            } else {
                jMax = Math.max(0L, j6 - 1);
            }
            return new b1(h0Var, jMax, j3, j5, j6, z4, z3, zI, zH);
        }
        jD = a2Var.d(iB);
        j5 = jD;
        if (j5 != -9223372036854775807L) {
            j6 = a2Var.f16860d;
        } else {
            j6 = a2Var.f16860d;
        }
        if (j6 != -9223372036854775807L) {
            jMax = j2;
        } else {
            jMax = j2;
        }
        return new b1(h0Var, jMax, j3, j5, j6, z4, z3, zI, zH);
    }

    public final b1 g(c2 c2Var, b1 b1Var) {
        long jA;
        com.google.android.exoplayer2.source.h0 h0Var = b1Var.f17085a;
        boolean zA = h0Var.a();
        int i2 = h0Var.f18412e;
        boolean zG = false;
        boolean z = !zA && i2 == -1;
        int i3 = h0Var.b;
        boolean zI = i(c2Var, h0Var);
        boolean zH = h(c2Var, h0Var, z);
        Object obj = h0Var.f18409a;
        a2 a2Var = this.f17109a;
        c2Var.g(obj, a2Var);
        long jD = (h0Var.a() || i2 == -1) ? -9223372036854775807L : a2Var.d(i2);
        if (h0Var.a()) {
            jA = a2Var.a(i3, h0Var.f18410c);
        } else {
            jA = (jD == -9223372036854775807L || jD == Long.MIN_VALUE) ? a2Var.f16860d : jD;
        }
        if (h0Var.a()) {
            zG = a2Var.g(i3);
        } else if (i2 != -1 && a2Var.g(i2)) {
            zG = true;
        }
        return new b1(h0Var, b1Var.b, b1Var.f17086c, jD, jA, zG, z, zI, zH);
    }

    public final boolean h(c2 c2Var, com.google.android.exoplayer2.source.h0 h0Var, boolean z) {
        int iB = c2Var.b(h0Var.f18409a);
        if (!c2Var.m(c2Var.f(iB, this.f17109a, false).f16859c, this.b, 0L).f17100i) {
            if (c2Var.d(iB, this.f17109a, this.b, this.f17113f, this.f17114g) == -1 && z) {
                return true;
            }
        }
        return false;
    }

    public final boolean i(c2 c2Var, com.google.android.exoplayer2.source.h0 h0Var) {
        boolean z = !h0Var.a() && h0Var.f18412e == -1;
        Object obj = h0Var.f18409a;
        if (z) {
            if (c2Var.m(c2Var.g(obj, this.f17109a).f16859c, this.b, 0L).p == c2Var.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        int i2 = ImmutableList.b;
        com.google.common.collect.l0 l0Var = new com.google.common.collect.l0();
        for (a1 a1Var = this.f17115h; a1Var != null; a1Var = a1Var.f16856l) {
            l0Var.I(a1Var.f16850f.f17085a);
        }
        a1 a1Var2 = this.f17116i;
        this.f17111d.post(new androidx.camera.camera2.internal.compat.g(19, this, l0Var, a1Var2 == null ? null : a1Var2.f16850f.f17085a));
    }

    public final boolean k(a1 a1Var) {
        boolean z = false;
        com.google.android.exoplayer2.util.c.i(a1Var != null);
        if (a1Var.equals(this.f17117j)) {
            return false;
        }
        this.f17117j = a1Var;
        while (true) {
            a1Var = a1Var.f16856l;
            if (a1Var == null) {
                break;
            }
            if (a1Var == this.f17116i) {
                this.f17116i = this.f17115h;
                z = true;
            }
            a1Var.f();
            this.f17118k--;
        }
        a1 a1Var2 = this.f17117j;
        if (a1Var2.f16856l != null) {
            a1Var2.b();
            a1Var2.f16856l = null;
            a1Var2.c();
        }
        j();
        return z;
    }

    public final com.google.android.exoplayer2.source.h0 m(c2 c2Var, Object obj, long j2) {
        long j3;
        int iB;
        Object obj2 = obj;
        a2 a2Var = this.f17109a;
        int i2 = c2Var.g(obj2, a2Var).f16859c;
        Object obj3 = this.f17119l;
        if (obj3 == null || (iB = c2Var.b(obj3)) == -1 || c2Var.f(iB, a2Var, false).f16859c != i2) {
            a1 a1Var = this.f17115h;
            while (true) {
                if (a1Var == null) {
                    a1 a1Var2 = this.f17115h;
                    while (true) {
                        if (a1Var2 == null) {
                            j3 = this.f17112e;
                            this.f17112e = 1 + j3;
                            if (this.f17115h != null) {
                                break;
                            }
                            this.f17119l = obj2;
                            this.f17120m = j3;
                            break;
                        }
                        int iB2 = c2Var.b(a1Var2.b);
                        if (iB2 != -1 && c2Var.f(iB2, a2Var, false).f16859c == i2) {
                            j3 = a1Var2.f16850f.f17085a.f18411d;
                            break;
                        }
                        a1Var2 = a1Var2.f16856l;
                    }
                } else {
                    if (a1Var.b.equals(obj2)) {
                        j3 = a1Var.f16850f.f17085a.f18411d;
                        break;
                    }
                    a1Var = a1Var.f16856l;
                }
            }
        } else {
            j3 = this.f17120m;
        }
        c2Var.g(obj2, a2Var);
        int i3 = a2Var.f16859c;
        b2 b2Var = this.b;
        c2Var.n(i3, b2Var);
        boolean z = false;
        for (int iB3 = c2Var.b(obj); iB3 >= b2Var.o; iB3--) {
            c2Var.f(iB3, a2Var, true);
            boolean z2 = a2Var.f16863g.f18168a > 0;
            z |= z2;
            if (a2Var.c(a2Var.f16860d) != -1) {
                obj2 = a2Var.b;
                obj2.getClass();
            }
            if (z && (!z2 || a2Var.f16860d != 0)) {
                break;
            }
        }
        return l(c2Var, obj2, j2, j3, this.b, this.f17109a);
    }

    public final boolean n(c2 c2Var) {
        c2 c2Var2;
        a1 a1Var;
        a1 a1Var2 = this.f17115h;
        if (a1Var2 == null) {
            return true;
        }
        int iB = c2Var.b(a1Var2.b);
        while (true) {
            c2Var2 = c2Var;
            iB = c2Var2.d(iB, this.f17109a, this.b, this.f17113f, this.f17114g);
            while (true) {
                a1Var = a1Var2.f16856l;
                if (a1Var == null || a1Var2.f16850f.f17090g) {
                    break;
                }
                a1Var2 = a1Var;
            }
            if (iB == -1 || a1Var == null || c2Var2.b(a1Var.b) != iB) {
                break;
            }
            a1Var2 = a1Var;
            c2Var = c2Var2;
        }
        boolean zK = k(a1Var2);
        a1Var2.f16850f = g(c2Var2, a1Var2.f16850f);
        return !zK;
    }

    public final boolean o(c2 c2Var, long j2, long j3) {
        boolean zK;
        b1 b1VarG;
        a1 a1Var = this.f17115h;
        a1 a1Var2 = null;
        while (a1Var != null) {
            b1 b1Var = a1Var.f16850f;
            if (a1Var2 != null) {
                b1 b1VarC = c(c2Var, a1Var2, j2);
                if (b1VarC == null) {
                    zK = k(a1Var2);
                } else if (b1Var.b == b1VarC.b && b1Var.f17085a.equals(b1VarC.f17085a)) {
                    b1VarG = b1VarC;
                } else {
                    zK = k(a1Var2);
                }
                return !zK;
            }
            b1VarG = g(c2Var, b1Var);
            long j4 = b1VarG.f17088e;
            a1Var.f16850f = b1VarG.a(b1Var.f17086c);
            long j5 = b1Var.f17088e;
            if (j5 == -9223372036854775807L || j5 == j4) {
                a1Var2 = a1Var;
                a1Var = a1Var.f16856l;
            } else {
                a1Var.h();
                boolean z = a1Var == this.f17116i && !a1Var.f16850f.f17089f && (j3 == Long.MIN_VALUE || j3 >= ((j4 > (-9223372036854775807L) ? 1 : (j4 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : a1Var.o + j4));
                if (k(a1Var) || z) {
                    return false;
                }
            }
        }
        return true;
    }
}
