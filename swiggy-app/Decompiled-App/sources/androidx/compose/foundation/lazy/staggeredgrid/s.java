package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.u0;
import androidx.compose.ui.layout.t1;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4221a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f4228i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k0 f4229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f4230k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4231l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f4232m;
    public final int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public final long s;
    public long t;

    public s(int i2, Object obj, List list, boolean z, int i3, int i4, int i5, int i6, int i7, Object obj2, k0 k0Var, long j2) {
        int i8;
        this.f4221a = i2;
        this.b = obj;
        this.f4222c = list;
        this.f4223d = z;
        this.f4224e = i4;
        this.f4225f = i5;
        this.f4226g = i6;
        this.f4227h = i7;
        this.f4228i = obj2;
        this.f4229j = k0Var;
        this.f4230k = j2;
        int i9 = 1;
        int i10 = 0;
        if (!list.isEmpty()) {
            t1 t1Var = (t1) list.get(0);
            i8 = z ? t1Var.b : t1Var.f7711a;
            int size = list.size() - 1;
            if (1 <= size) {
                int i11 = 1;
                while (true) {
                    t1 t1Var2 = (t1) list.get(i11);
                    int i12 = this.f4223d ? t1Var2.b : t1Var2.f7711a;
                    i8 = i12 > i8 ? i12 : i8;
                    if (i11 == size) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
        } else {
            i8 = 0;
        }
        this.f4232m = i8;
        int i13 = i8 + i3;
        this.n = i13 < 0 ? 0 : i13;
        List list2 = this.f4222c;
        if (!list2.isEmpty()) {
            t1 t1Var3 = (t1) list2.get(0);
            int i14 = this.f4223d ? t1Var3.f7711a : t1Var3.b;
            int size2 = list2.size() - 1;
            if (1 <= size2) {
                while (true) {
                    t1 t1Var4 = (t1) list2.get(i9);
                    int i15 = this.f4223d ? t1Var4.f7711a : t1Var4.b;
                    i14 = i15 > i14 ? i15 : i14;
                    if (i9 == size2) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            i10 = i14;
        }
        this.o = Integer.MIN_VALUE;
        boolean z2 = this.f4223d;
        int i16 = this.f4232m;
        this.s = z2 ? (((long) i16) & 4294967295L) | (((long) i10) << 32) : (((long) i16) << 32) | (4294967295L & ((long) i10));
        this.t = 0L;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int a() {
        return this.f4222c.size();
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int b() {
        return this.f4225f;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final long c() {
        return this.f4230k;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final boolean d() {
        return this.f4223d;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final void e(int i2, int i3, int i4, int i5) {
        if (this.f4223d) {
            i4 = i5;
        }
        m(i2, i3, i4);
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int f() {
        return this.n;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final Object g(int i2) {
        return ((t1) this.f4222c.get(i2)).m();
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int getIndex() {
        return this.f4221a;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final Object getKey() {
        return this.b;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final void h() {
        this.r = true;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final long i(int i2) {
        return this.t;
    }

    @Override // androidx.compose.foundation.lazy.layout.u0
    public final int j() {
        return this.f4224e;
    }

    public final int k(long j2) {
        return (int) (this.f4223d ? j2 & 4294967295L : j2 >> 32);
    }

    public final int l() {
        long j2 = this.t;
        return (int) (!this.f4223d ? j2 >> 32 : j2 & 4294967295L);
    }

    public final void m(int i2, int i3, int i4) {
        long j2;
        this.o = i4;
        this.p = -this.f4226g;
        this.q = i4 + this.f4227h;
        if (this.f4223d) {
            j2 = (((long) i3) << 32) | (4294967295L & ((long) i2));
        } else {
            j2 = (((long) i3) & 4294967295L) | (((long) i2) << 32);
        }
        this.t = j2;
    }
}
