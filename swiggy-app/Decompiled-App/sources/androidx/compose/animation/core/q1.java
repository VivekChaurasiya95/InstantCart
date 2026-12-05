package androidx.compose.animation.core;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v1 f2630a;
    public final q1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u2 f2634f = androidx.compose.runtime.t.n(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u2 f2635g = androidx.compose.runtime.t.n(Long.MIN_VALUE);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SnapshotStateList f2637i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SnapshotStateList f2638j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2639k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.compose.runtime.a0 f2640l;

    public q1(v1 v1Var, q1 q1Var, String str) {
        this.f2630a = v1Var;
        this.b = q1Var;
        this.f2631c = str;
        this.f2632d = androidx.compose.runtime.t.p(v1Var.h());
        this.f2633e = androidx.compose.runtime.t.p(new m1(v1Var.h(), v1Var.h()));
        Boolean bool = Boolean.FALSE;
        this.f2636h = androidx.compose.runtime.t.p(bool);
        this.f2637i = new SnapshotStateList();
        this.f2638j = new SnapshotStateList();
        this.f2639k = androidx.compose.runtime.t.p(bool);
        this.f2640l = androidx.compose.runtime.t.h(new g1(this, 1));
        v1Var.r(this);
    }

    public final void a(Object obj, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1493585151);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(obj) : i0Var.i(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(this) ? 32 : 16;
        }
        int i4 = 0;
        if (!i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.c0();
        } else if (g()) {
            i0Var.j0(467722849);
            i0Var.s(false);
        } else {
            i0Var.j0(466062241);
            p(obj);
            int i5 = i3 & 112;
            boolean z = i5 == 32;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = androidx.compose.runtime.t.h(new g1(this, i4));
                i0Var.t0(objU);
            }
            if (((Boolean) ((y2) objU).getValue()).booleanValue()) {
                i0Var.j0(466470356);
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                    i0Var.t0(objU2);
                }
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU2;
                boolean zI = i0Var.i(d0Var) | (i5 == 32);
                Object objU3 = i0Var.U();
                if (zI || objU3 == w0Var) {
                    objU3 = new h1(i4, d0Var, this);
                    i0Var.t0(objU3);
                }
                androidx.compose.runtime.j.d(d0Var, this, (Function1) objU3, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(467712929);
                i0Var.s(false);
            }
            i0Var.s(false);
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i1(this, obj, i2, i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long b() {
        SnapshotStateList snapshotStateList = this.f2637i;
        int size = snapshotStateList.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jMax = Math.max(jMax, ((n1) snapshotStateList.get(i2)).f2611l.i());
        }
        SnapshotStateList snapshotStateList2 = this.f2638j;
        int size2 = snapshotStateList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            jMax = Math.max(jMax, ((q1) snapshotStateList2.get(i3)).b());
        }
        return jMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        SnapshotStateList snapshotStateList = this.f2637i;
        int size = snapshotStateList.size();
        for (int i2 = 0; i2 < size; i2++) {
            n1 n1Var = (n1) snapshotStateList.get(i2);
            n1Var.f2605f = null;
            n1Var.f2604e = null;
            n1Var.f2608i = false;
        }
        SnapshotStateList snapshotStateList2 = this.f2638j;
        int size2 = snapshotStateList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((q1) snapshotStateList2.get(i3)).c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d() {
        SnapshotStateList snapshotStateList = this.f2637i;
        int size = snapshotStateList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((n1) snapshotStateList.get(i2)).f2604e != null) {
                return true;
            }
        }
        SnapshotStateList snapshotStateList2 = this.f2638j;
        int size2 = snapshotStateList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (((q1) snapshotStateList2.get(i3)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        q1 q1Var = this.b;
        return q1Var != null ? q1Var.e() : this.f2634f.i();
    }

    public final l1 f() {
        return (l1) ((w2) this.f2633e).getValue();
    }

    public final boolean g() {
        return ((Boolean) ((w2) this.f2639k).getValue()).booleanValue();
    }

    public final void h(long j2, boolean z) {
        u2 u2Var = this.f2635g;
        long jI = u2Var.i();
        v1 v1Var = this.f2630a;
        if (jI == Long.MIN_VALUE) {
            u2Var.j(j2);
            ((w2) ((androidx.compose.runtime.h1) v1Var.b)).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((w2) ((androidx.compose.runtime.h1) v1Var.b)).getValue()).booleanValue()) {
            ((w2) ((androidx.compose.runtime.h1) v1Var.b)).setValue(Boolean.TRUE);
        }
        ((w2) this.f2636h).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.f2637i;
        int size = snapshotStateList.size();
        boolean z2 = true;
        for (int i2 = 0; i2 < size; i2++) {
            n1 n1Var = (n1) snapshotStateList.get(i2);
            androidx.compose.runtime.h1 h1Var = n1Var.f2606g;
            androidx.compose.runtime.h1 h1Var2 = n1Var.f2606g;
            if (!((Boolean) ((w2) h1Var).getValue()).booleanValue()) {
                long jD = z ? n1Var.b().d() : j2;
                n1Var.d(n1Var.b().f(jD));
                n1Var.f2610k = n1Var.b().b(jD);
                if (n1Var.b().c(jD)) {
                    ((w2) h1Var2).setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) ((w2) h1Var2).getValue()).booleanValue()) {
                z2 = false;
            }
        }
        SnapshotStateList snapshotStateList2 = this.f2638j;
        int size2 = snapshotStateList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            q1 q1Var = (q1) snapshotStateList2.get(i3);
            androidx.compose.runtime.h1 h1Var3 = q1Var.f2632d;
            v1 v1Var2 = q1Var.f2630a;
            if (!Intrinsics.e(((w2) h1Var3).getValue(), v1Var2.h())) {
                q1Var.h(j2, z);
            }
            if (!Intrinsics.e(((w2) q1Var.f2632d).getValue(), v1Var2.h())) {
                z2 = false;
            }
        }
        if (z2) {
            i();
        }
    }

    public final void i() {
        this.f2635g.j(Long.MIN_VALUE);
        v1 v1Var = this.f2630a;
        if (v1Var instanceof n0) {
            ((n0) v1Var).n(((w2) this.f2632d).getValue());
        }
        n(0L);
        ((w2) ((androidx.compose.runtime.h1) v1Var.b)).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.f2638j;
        int size = snapshotStateList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((q1) snapshotStateList.get(i2)).i();
        }
    }

    public final void j(float f2) {
        SnapshotStateList snapshotStateList = this.f2637i;
        int size = snapshotStateList.size();
        for (int i2 = 0; i2 < size; i2++) {
            n1 n1Var = (n1) snapshotStateList.get(i2);
            n1Var.getClass();
            if (f2 == -4.0f || f2 == -5.0f) {
                f1 f1Var = n1Var.f2605f;
                if (f1Var != null) {
                    n1Var.b().h(f1Var.f2518c);
                    n1Var.f2604e = null;
                    n1Var.f2605f = null;
                }
                Object obj = f2 == -4.0f ? n1Var.b().f2519d : n1Var.b().f2518c;
                n1Var.b().h(obj);
                n1Var.b().i(obj);
                n1Var.d(obj);
                n1Var.f2611l.j(n1Var.b().d());
            } else {
                n1Var.f2607h.j(f2);
            }
        }
        SnapshotStateList snapshotStateList2 = this.f2638j;
        int size2 = snapshotStateList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((q1) snapshotStateList2.get(i3)).j(f2);
        }
    }

    public final void k(Object obj, Object obj2) {
        this.f2635g.j(Long.MIN_VALUE);
        v1 v1Var = this.f2630a;
        ((w2) ((androidx.compose.runtime.h1) v1Var.b)).setValue(Boolean.FALSE);
        boolean zG = g();
        androidx.compose.runtime.h1 h1Var = this.f2632d;
        if (!zG || !Intrinsics.e(v1Var.h(), obj) || !Intrinsics.e(((w2) h1Var).getValue(), obj2)) {
            if (!Intrinsics.e(v1Var.h(), obj) && (v1Var instanceof n0)) {
                ((n0) v1Var).n(obj);
            }
            ((w2) h1Var).setValue(obj2);
            ((w2) this.f2639k).setValue(Boolean.TRUE);
            ((w2) this.f2633e).setValue(new m1(obj, obj2));
        }
        SnapshotStateList snapshotStateList = this.f2638j;
        int size = snapshotStateList.size();
        for (int i2 = 0; i2 < size; i2++) {
            q1 q1Var = (q1) snapshotStateList.get(i2);
            q1Var.getClass();
            if (q1Var.g()) {
                q1Var.k(q1Var.f2630a.h(), ((w2) q1Var.f2632d).getValue());
            }
        }
        SnapshotStateList snapshotStateList2 = this.f2637i;
        int size2 = snapshotStateList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((n1) snapshotStateList2.get(i3)).c(0L);
        }
    }

    public final void l(long j2) {
        u2 u2Var = this.f2635g;
        if (u2Var.i() == Long.MIN_VALUE) {
            u2Var.j(j2);
        }
        n(j2);
        ((w2) this.f2636h).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.f2637i;
        int size = snapshotStateList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((n1) snapshotStateList.get(i2)).c(j2);
        }
        SnapshotStateList snapshotStateList2 = this.f2638j;
        int size2 = snapshotStateList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            q1 q1Var = (q1) snapshotStateList2.get(i3);
            if (!Intrinsics.e(((w2) q1Var.f2632d).getValue(), q1Var.f2630a.h())) {
                q1Var.l(j2);
            }
        }
    }

    public final void m(t0 t0Var) {
        SnapshotStateList snapshotStateList = this.f2637i;
        int size = snapshotStateList.size();
        for (int i2 = 0; i2 < size; i2++) {
            n1 n1Var = (n1) snapshotStateList.get(i2);
            androidx.compose.runtime.h1 h1Var = n1Var.f2609j;
            if (!Intrinsics.e(n1Var.b().f2518c, n1Var.b().f2519d)) {
                n1Var.f2605f = n1Var.b();
                n1Var.f2604e = t0Var;
            }
            w2 w2Var = (w2) h1Var;
            ((w2) n1Var.f2603d).setValue(new f1(n1Var.n, n1Var.f2601a, w2Var.getValue(), w2Var.getValue(), n1Var.f2610k.c()));
            n1Var.f2611l.j(n1Var.b().d());
            n1Var.f2608i = true;
        }
        SnapshotStateList snapshotStateList2 = this.f2638j;
        int size2 = snapshotStateList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((q1) snapshotStateList2.get(i3)).m(t0Var);
        }
    }

    public final void n(long j2) {
        if (this.b == null) {
            this.f2634f.j(j2);
        }
    }

    public final void o() {
        f1 f1Var;
        SnapshotStateList snapshotStateList = this.f2637i;
        int size = snapshotStateList.size();
        for (int i2 = 0; i2 < size; i2++) {
            n1 n1Var = (n1) snapshotStateList.get(i2);
            t0 t0Var = n1Var.f2604e;
            if (t0Var != null && (f1Var = n1Var.f2605f) != null) {
                long jC = kotlin.math.c.c(t0Var.f2670g * ((double) t0Var.f2667d));
                Object objF = f1Var.f(jC);
                if (n1Var.f2608i) {
                    n1Var.b().i(objF);
                }
                n1Var.b().h(objF);
                n1Var.f2611l.j(n1Var.b().d());
                if (n1Var.f2607h.i() == -2.0f || n1Var.f2608i) {
                    n1Var.d(objF);
                } else {
                    n1Var.c(n1Var.o.e());
                }
                if (jC >= t0Var.f2670g) {
                    n1Var.f2604e = null;
                    n1Var.f2605f = null;
                } else {
                    t0Var.f2666c = false;
                }
            }
        }
        SnapshotStateList snapshotStateList2 = this.f2638j;
        int size2 = snapshotStateList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((q1) snapshotStateList2.get(i3)).o();
        }
    }

    public final void p(Object obj) {
        androidx.compose.runtime.h1 h1Var = this.f2632d;
        w2 w2Var = (w2) h1Var;
        if (Intrinsics.e(w2Var.getValue(), obj)) {
            return;
        }
        ((w2) this.f2633e).setValue(new m1(w2Var.getValue(), obj));
        v1 v1Var = this.f2630a;
        if (!Intrinsics.e(v1Var.h(), w2Var.getValue())) {
            v1Var.n(w2Var.getValue());
        }
        ((w2) h1Var).setValue(obj);
        if (this.f2635g.i() == Long.MIN_VALUE) {
            ((w2) this.f2636h).setValue(Boolean.TRUE);
        }
        SnapshotStateList snapshotStateList = this.f2637i;
        int size = snapshotStateList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((n1) snapshotStateList.get(i2)).f2607h.j(-2.0f);
        }
    }

    public final String toString() {
        SnapshotStateList snapshotStateList = this.f2637i;
        int size = snapshotStateList.size();
        String str = "Transition animation values: ";
        for (int i2 = 0; i2 < size; i2++) {
            str = str + ((n1) snapshotStateList.get(i2)) + ", ";
        }
        return str;
    }
}
