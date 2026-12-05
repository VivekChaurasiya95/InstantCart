package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.u0;
import androidx.compose.runtime.w2;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4273a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.e f4275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.ui.f f4276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LayoutDirection f4277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f4281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f4282k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f4283l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k0 f4284m;
    public final long n;
    public int o;
    public final int p;
    public final int q;
    public final int r;
    public boolean s;
    public int t = Integer.MIN_VALUE;
    public int u;
    public int v;
    public final int[] w;

    public v(int i2, List list, boolean z, androidx.compose.ui.e eVar, androidx.compose.ui.f fVar, LayoutDirection layoutDirection, int i3, int i4, int i5, long j2, Object obj, Object obj2, k0 k0Var, long j3) {
        this.f4273a = i2;
        this.b = list;
        this.f4274c = z;
        this.f4275d = eVar;
        this.f4276e = fVar;
        this.f4277f = layoutDirection;
        this.f4278g = i3;
        this.f4279h = i4;
        this.f4280i = i5;
        this.f4281j = j2;
        this.f4282k = obj;
        this.f4283l = obj2;
        this.f4284m = k0Var;
        this.n = j3;
        int size = list.size();
        int i6 = 0;
        int iMax = 0;
        for (int i7 = 0; i7 < size; i7++) {
            t1 t1Var = (t1) list.get(i7);
            boolean z2 = this.f4274c;
            i6 += z2 ? t1Var.b : t1Var.f7711a;
            iMax = Math.max(iMax, !z2 ? t1Var.b : t1Var.f7711a);
        }
        this.p = i6;
        int i8 = i6 + this.f4280i;
        this.q = i8 >= 0 ? i8 : 0;
        this.r = iMax;
        this.w = new int[this.b.size() * 2];
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int a() {
        return this.b.size();
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int b() {
        return 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final long c() {
        return this.n;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final boolean d() {
        return this.f4274c;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final void e(int i2, int i3, int i4, int i5) {
        m(i2, i4, i5);
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int f() {
        return this.q;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final Object g(int i2) {
        return ((t1) this.b.get(i2)).m();
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int getIndex() {
        return this.f4273a;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final Object getKey() {
        return this.f4282k;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final void h() {
        this.s = true;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final long i(int i2) {
        if (i2 == 0 && this.b.size() == 0) {
            int i3 = this.o;
            return this.f4274c ? ((long) i3) & 4294967295L : ((long) i3) << 32;
        }
        int i4 = i2 * 2;
        int[] iArr = this.w;
        return (((long) iArr[i4 + 1]) & 4294967295L) | (((long) iArr[i4]) << 32);
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int j() {
        return 0;
    }

    public final int k(long j2) {
        return (int) (this.f4274c ? j2 & 4294967295L : j2 >> 32);
    }

    public final void l(s1 s1Var, boolean z) {
        androidx.compose.ui.graphics.layer.b bVar;
        if (this.t == Integer.MIN_VALUE) {
            androidx.compose.foundation.internal.a.a("position() should be called first");
        }
        List list = this.b;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            t1 t1Var = (t1) list.get(i2);
            int i3 = this.u;
            boolean z2 = this.f4274c;
            int i4 = i3 - (z2 ? t1Var.b : t1Var.f7711a);
            int i5 = this.v;
            long jI = i(i2);
            androidx.compose.foundation.lazy.layout.d0 d0VarA = this.f4284m.a(i2, this.f4282k);
            if (d0VarA != null) {
                if (z) {
                    d0VarA.r = jI;
                } else {
                    if (!androidx.compose.ui.unit.k.b(d0VarA.r, 9223372034707292159L)) {
                        jI = d0VarA.r;
                    }
                    long jD = androidx.compose.ui.unit.k.d(jI, ((androidx.compose.ui.unit.k) ((w2) d0VarA.q).getValue()).f8732a);
                    if ((k(jI) <= i4 && k(jD) <= i4) || (k(jI) >= i5 && k(jD) >= i5)) {
                        d0VarA.b();
                    }
                    jI = jD;
                }
                bVar = d0VarA.n;
            } else {
                bVar = null;
            }
            long jD2 = androidx.compose.ui.unit.k.d(jI, this.f4281j);
            if (!z && d0VarA != null) {
                d0VarA.f3966m = jD2;
            }
            if (z2) {
                if (bVar != null) {
                    s1Var.getClass();
                    s1.a(s1Var, t1Var);
                    t1Var.w0(androidx.compose.ui.unit.k.d(jD2, t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bVar);
                } else {
                    s1.C(s1Var, t1Var, jD2);
                }
            } else if (bVar != null) {
                s1.t(s1Var, t1Var, jD2, bVar);
            } else {
                s1.o(s1Var, t1Var, jD2);
            }
        }
    }

    public final void m(int i2, int i3, int i4) {
        int i5;
        this.o = i2;
        boolean z = this.f4274c;
        this.t = z ? i4 : i3;
        List list = this.b;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            t1 t1Var = (t1) list.get(i6);
            int i7 = i6 * 2;
            int[] iArr = this.w;
            if (z) {
                androidx.compose.ui.e eVar = this.f4275d;
                if (eVar == null) {
                    throw defpackage.w.x("null horizontalAlignment when isVertical == true");
                }
                iArr[i7] = eVar.a(t1Var.f7711a, i3, this.f4277f);
                iArr[i7 + 1] = i2;
                i5 = t1Var.b;
            } else {
                iArr[i7] = i2;
                int i8 = i7 + 1;
                androidx.compose.ui.f fVar = this.f4276e;
                if (fVar == null) {
                    throw defpackage.w.x("null verticalAlignment when isVertical == false");
                }
                iArr[i8] = fVar.a(t1Var.b, i4);
                i5 = t1Var.f7711a;
            }
            i2 += i5;
        }
        this.u = -this.f4278g;
        this.v = this.t + this.f4279h;
    }
}
