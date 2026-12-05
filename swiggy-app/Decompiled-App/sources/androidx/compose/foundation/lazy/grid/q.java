package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.d0;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.u0;
import androidx.compose.runtime.w2;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3850a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LayoutDirection f3852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f3855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f3857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k0 f3858j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f3859k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3860l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3861m;
    public final int n;
    public final int o;
    public int p = Integer.MIN_VALUE;
    public int q;
    public int r;
    public final long s;
    public long t;
    public int u;
    public int v;
    public boolean w;

    public q(int i2, Object obj, int i3, int i4, LayoutDirection layoutDirection, int i5, int i6, List list, long j2, Object obj2, k0 k0Var, long j3, int i7, int i8) {
        this.f3850a = i2;
        this.b = obj;
        this.f3851c = i3;
        this.f3852d = layoutDirection;
        this.f3853e = i5;
        this.f3854f = i6;
        this.f3855g = list;
        this.f3856h = j2;
        this.f3857i = obj2;
        this.f3858j = k0Var;
        this.f3859k = j3;
        this.f3860l = i7;
        this.f3861m = i8;
        int size = list.size();
        int iMax = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iMax = Math.max(iMax, ((t1) list.get(i9)).b);
        }
        this.n = iMax;
        int i10 = i4 + iMax;
        this.o = i10 >= 0 ? i10 : 0;
        this.s = (((long) this.f3851c) << 32) | (((long) iMax) & 4294967295L);
        this.t = 0L;
        this.u = -1;
        this.v = -1;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int a() {
        return this.f3855g.size();
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int b() {
        return this.f3861m;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final long c() {
        return this.f3859k;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final boolean d() {
        return true;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final void e(int i2, int i3, int i4, int i5) {
        l(i2, i3, i4, i5, -1, -1);
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int f() {
        return this.o;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final Object g(int i2) {
        return ((t1) this.f3855g.get(i2)).m();
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int getIndex() {
        return this.f3850a;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final Object getKey() {
        return this.b;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final void h() {
        this.w = true;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final long i(int i2) {
        return this.t;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int j() {
        return this.f3860l;
    }

    public final void k(s1 s1Var, boolean z) {
        androidx.compose.ui.graphics.layer.b bVar;
        if (this.p == Integer.MIN_VALUE) {
            androidx.compose.foundation.internal.a.a("position() should be called first");
        }
        List list = this.f3855g;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            t1 t1Var = (t1) list.get(i2);
            int i3 = this.q - t1Var.b;
            int i4 = this.r;
            long j2 = this.t;
            d0 d0VarA = this.f3858j.a(i2, this.b);
            if (d0VarA != null) {
                if (z) {
                    d0VarA.r = j2;
                } else {
                    long jD = androidx.compose.ui.unit.k.d(!androidx.compose.ui.unit.k.b(d0VarA.r, 9223372034707292159L) ? d0VarA.r : j2, ((androidx.compose.ui.unit.k) ((w2) d0VarA.q).getValue()).f8732a);
                    int i5 = (int) (j2 & 4294967295L);
                    if ((i5 <= i3 && ((int) (jD & 4294967295L)) <= i3) || (i5 >= i4 && ((int) (jD & 4294967295L)) >= i4)) {
                        d0VarA.b();
                    }
                    j2 = jD;
                }
                bVar = d0VarA.n;
            } else {
                bVar = null;
            }
            long jD2 = androidx.compose.ui.unit.k.d(j2, this.f3856h);
            if (!z && d0VarA != null) {
                d0VarA.f3966m = jD2;
            }
            if (bVar != null) {
                s1Var.getClass();
                s1.a(s1Var, t1Var);
                t1Var.w0(androidx.compose.ui.unit.k.d(jD2, t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bVar);
            } else {
                s1.C(s1Var, t1Var, jD2);
            }
        }
    }

    public final void l(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.p = i5;
        if (this.f3852d == LayoutDirection.Rtl) {
            i3 = (i4 - i3) - this.f3851c;
        }
        this.t = (((long) i3) << 32) | (((long) i2) & 4294967295L);
        this.u = i6;
        this.v = i7;
        this.q = -this.f3853e;
        this.r = i5 + this.f3854f;
    }
}
