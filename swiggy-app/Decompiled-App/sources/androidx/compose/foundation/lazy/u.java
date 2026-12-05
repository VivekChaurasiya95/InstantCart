package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.a1;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f4261a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a1 f4264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f4267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.unit.d f4268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f4269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f4270k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f4272m;
    public final int n;
    public final Orientation o;
    public final int p;
    public final int q;

    public u(v vVar, int i2, boolean z, float f2, a1 a1Var, float f3, boolean z2, kotlinx.coroutines.d0 d0Var, androidx.compose.ui.unit.d dVar, long j2, List list, int i3, int i4, int i5, Orientation orientation, int i6, int i7) {
        this.f4261a = vVar;
        this.b = i2;
        this.f4262c = z;
        this.f4263d = f2;
        this.f4264e = a1Var;
        this.f4265f = f3;
        this.f4266g = z2;
        this.f4267h = d0Var;
        this.f4268i = dVar;
        this.f4269j = j2;
        this.f4270k = list;
        this.f4271l = i3;
        this.f4272m = i4;
        this.n = i5;
        this.o = orientation;
        this.p = i6;
        this.q = i7;
    }

    @Override // androidx.compose.ui.layout.a1
    public final Map a() {
        return this.f4264e.a();
    }

    @Override // androidx.compose.ui.layout.a1
    public final void b() {
        this.f4264e.b();
    }

    @Override // androidx.compose.ui.layout.a1
    public final Function1 c() {
        return this.f4264e.c();
    }

    public final u d(int i2, boolean z) {
        v vVar;
        int i3;
        int i4;
        if (this.f4266g) {
            return null;
        }
        List list = this.f4270k;
        if (list.isEmpty() || (vVar = this.f4261a) == null) {
            return null;
        }
        int i5 = vVar.q;
        int i6 = this.b - i2;
        if (i6 < 0 || i6 >= i5) {
            return null;
        }
        v vVar2 = (v) CollectionsKt.U(list);
        v vVar3 = (v) CollectionsKt.c0(list);
        if (vVar2.s || vVar3.s) {
            return null;
        }
        int i7 = vVar2.o;
        int i8 = this.f4272m;
        int i9 = this.f4271l;
        if (i2 < 0) {
            if (Math.min((i7 + vVar2.q) - i9, (vVar3.o + vVar3.q) - i8) <= (-i2)) {
                return null;
            }
        } else if (Math.min(i9 - i7, i8 - vVar3.o) <= i2) {
            return null;
        }
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            v vVar4 = (v) list.get(i10);
            boolean z2 = vVar4.f4274c;
            int[] iArr = vVar4.w;
            if (!vVar4.s) {
                vVar4.o += i2;
                int length = iArr.length;
                for (int i11 = 0; i11 < length; i11++) {
                    int i12 = i11 & 1;
                    if ((z2 && i12 != 0) || (!z2 && i12 == 0)) {
                        iArr[i11] = iArr[i11] + i2;
                    }
                }
                if (z) {
                    int size2 = vVar4.b.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        androidx.compose.foundation.lazy.layout.d0 d0VarA = vVar4.f4284m.a(i13, vVar4.f4282k);
                        if (d0VarA != null) {
                            long j2 = d0VarA.f3965l;
                            if (z2) {
                                i3 = (int) (j2 >> 32);
                                i4 = ((int) (j2 & 4294967295L)) + i2;
                            } else {
                                i3 = ((int) (j2 >> 32)) + i2;
                                i4 = (int) (j2 & 4294967295L);
                            }
                            d0VarA.f3965l = (((long) i4) & 4294967295L) | (((long) i3) << 32);
                        } else {
                            i10 = i10;
                        }
                        i13++;
                        i10 = i10;
                    }
                }
            }
            i10++;
        }
        return new u(this.f4261a, i6, this.f4262c || i2 > 0, i2, this.f4264e, this.f4265f, this.f4266g, this.f4267h, this.f4268i, this.f4269j, this.f4270k, this.f4271l, this.f4272m, this.n, this.o, this.p, this.q);
    }

    public final long e() {
        a1 a1Var = this.f4264e;
        return (((long) a1Var.getWidth()) << 32) | (((long) a1Var.getHeight()) & 4294967295L);
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getHeight() {
        return this.f4264e.getHeight();
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getWidth() {
        return this.f4264e.getWidth();
    }
}
