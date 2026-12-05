package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.a1;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f4208a;
    public final int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a1 f4210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.net.cronet.okhttptransport.b f4215i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i.c f4216j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.ui.unit.d f4217k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4218l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f4219m;
    public final long n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final d0 t;
    public final Orientation u;

    public q(int[] iArr, int[] iArr2, float f2, a1 a1Var, float f3, boolean z, boolean z2, boolean z3, com.google.net.cronet.okhttptransport.b bVar, i.c cVar, androidx.compose.ui.unit.d dVar, int i2, List list, long j2, int i3, int i4, int i5, int i6, int i7, d0 d0Var) {
        this.f4208a = iArr;
        this.b = iArr2;
        this.f4209c = f2;
        this.f4210d = a1Var;
        this.f4211e = f3;
        this.f4212f = z;
        this.f4213g = z2;
        this.f4214h = z3;
        this.f4215i = bVar;
        this.f4216j = cVar;
        this.f4217k = dVar;
        this.f4218l = i2;
        this.f4219m = list;
        this.n = j2;
        this.o = i3;
        this.p = i4;
        this.q = i5;
        this.r = i6;
        this.s = i7;
        this.t = d0Var;
        this.u = z2 ? Orientation.Vertical : Orientation.Horizontal;
    }

    @Override // androidx.compose.ui.layout.a1
    public final Map a() {
        return this.f4210d.a();
    }

    @Override // androidx.compose.ui.layout.a1
    public final void b() {
        this.f4210d.b();
    }

    @Override // androidx.compose.ui.layout.a1
    public final Function1 c() {
        return this.f4210d.c();
    }

    public final q d(int i2, boolean z) {
        if (this.f4214h) {
            return null;
        }
        List list = this.f4219m;
        if (list.isEmpty()) {
            return null;
        }
        int[] iArr = this.f4208a;
        if (iArr.length == 0) {
            return null;
        }
        int[] iArr2 = this.b;
        if (iArr2.length == 0) {
            return null;
        }
        int i3 = this.r;
        int i4 = this.p;
        int i5 = i4 - i3;
        List list2 = list;
        int size = list2.size();
        for (int i6 = 0; i6 < size; i6++) {
            s sVar = (s) list.get(i6);
            boolean z2 = sVar.r;
            int i7 = sVar.n;
            if (z2) {
                return null;
            }
            if ((sVar.l() <= 0) != (sVar.l() + i2 <= 0)) {
                return null;
            }
            int iL = sVar.l();
            int i8 = this.o;
            if (iL <= i8) {
                if (i2 < 0) {
                    if ((sVar.l() + i7) - i8 <= (-i2)) {
                        return null;
                    }
                } else if (i8 - sVar.l() <= i2) {
                    return null;
                }
            }
            if (sVar.l() + i7 >= i5) {
                if (i2 < 0) {
                    if ((sVar.l() + i7) - i4 <= (-i2)) {
                        return null;
                    }
                } else if (i4 - sVar.l() <= i2) {
                    return null;
                }
            }
        }
        int size2 = list2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            s sVar2 = (s) list.get(i9);
            boolean z3 = sVar2.f4223d;
            if (!sVar2.r) {
                long j2 = sVar2.t;
                sVar2.t = (((long) (z3 ? ((int) (j2 & 4294967295L)) + i2 : (int) (j2 & 4294967295L))) & 4294967295L) | (((long) (z3 ? (int) (j2 >> 32) : ((int) (j2 >> 32)) + i2)) << 32);
                if (z) {
                    int size3 = sVar2.f4222c.size();
                    for (int i10 = 0; i10 < size3; i10++) {
                        androidx.compose.foundation.lazy.layout.d0 d0VarA = sVar2.f4229j.a(i10, sVar2.b);
                        if (d0VarA != null) {
                            long j3 = d0VarA.f3965l;
                            d0VarA.f3965l = (((long) (z3 ? ((int) (j3 & 4294967295L)) + i2 : (int) (j3 & 4294967295L))) & 4294967295L) | (((long) (z3 ? (int) (j3 >> 32) : ((int) (j3 >> 32)) + i2)) << 32);
                        }
                    }
                }
            }
        }
        int length = iArr2.length;
        int[] iArr3 = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr3[i11] = iArr2[i11] - i2;
        }
        return new q(iArr, iArr3, i2, this.f4210d, this.f4211e, this.f4212f || i2 > 0, this.f4213g, this.f4214h, this.f4215i, this.f4216j, this.f4217k, this.f4218l, this.f4219m, this.n, this.o, this.p, this.q, this.r, this.s, this.t);
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getHeight() {
        return this.f4210d.getHeight();
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getWidth() {
        return this.f4210d.getWidth();
    }
}
