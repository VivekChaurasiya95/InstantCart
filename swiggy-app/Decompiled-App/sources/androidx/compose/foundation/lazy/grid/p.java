package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.a1;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f3838a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a1 f3841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f3844h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.unit.d f3845i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3846j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f3847k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f3848l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f3849m;
    public final int n;
    public final int o;
    public final int p;
    public final Orientation q;
    public final int r;
    public final int s;

    public p(r rVar, int i2, boolean z, float f2, a1 a1Var, float f3, boolean z2, d0 d0Var, androidx.compose.ui.unit.d dVar, int i3, Function1 function1, Function1 function2, List list, int i4, int i5, int i6, Orientation orientation, int i7, int i8) {
        this.f3838a = rVar;
        this.b = i2;
        this.f3839c = z;
        this.f3840d = f2;
        this.f3841e = a1Var;
        this.f3842f = f3;
        this.f3843g = z2;
        this.f3844h = d0Var;
        this.f3845i = dVar;
        this.f3846j = i3;
        this.f3847k = function1;
        this.f3848l = function2;
        this.f3849m = list;
        this.n = i4;
        this.o = i5;
        this.p = i6;
        this.q = orientation;
        this.r = i7;
        this.s = i8;
    }

    @Override // androidx.compose.ui.layout.a1
    public final Map a() {
        return this.f3841e.a();
    }

    @Override // androidx.compose.ui.layout.a1
    public final void b() {
        this.f3841e.b();
    }

    @Override // androidx.compose.ui.layout.a1
    public final Function1 c() {
        return this.f3841e.c();
    }

    public final p d(int i2, boolean z) {
        r rVar;
        if (this.f3843g) {
            return null;
        }
        List list = this.f3849m;
        if (list.isEmpty() || (rVar = this.f3838a) == null) {
            return null;
        }
        int i3 = rVar.f3867g;
        int i4 = this.b - i2;
        if (i4 < 0 || i4 >= i3) {
            return null;
        }
        q qVar = (q) CollectionsKt.U(list);
        q qVar2 = (q) CollectionsKt.c0(list);
        if (qVar.w || qVar2.w) {
            return null;
        }
        int i5 = this.o;
        int i6 = this.n;
        Orientation orientation = this.q;
        if (i2 < 0) {
            if (Math.min((in.swiggy.android.feature.home.bookinghud.f.K(qVar, orientation) + qVar.o) - i6, (in.swiggy.android.feature.home.bookinghud.f.K(qVar2, orientation) + qVar2.o) - i5) <= (-i2)) {
                return null;
            }
        } else if (Math.min(i6 - in.swiggy.android.feature.home.bookinghud.f.K(qVar, orientation), i5 - in.swiggy.android.feature.home.bookinghud.f.K(qVar2, orientation)) <= i2) {
            return null;
        }
        int size = list.size();
        int i7 = 0;
        while (i7 < size) {
            q qVar3 = (q) list.get(i7);
            qVar3.getClass();
            if (!qVar3.w) {
                long j2 = qVar3.t;
                qVar3.t = (((long) (((int) (j2 & 4294967295L)) + i2)) & 4294967295L) | (((long) ((int) (j2 >> 32))) << 32);
                if (z) {
                    int size2 = qVar3.f3855g.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        androidx.compose.foundation.lazy.layout.d0 d0VarA = qVar3.f3858j.a(i8, qVar3.b);
                        if (d0VarA != null) {
                            long j3 = d0VarA.f3965l;
                            d0VarA.f3965l = (((long) (((int) (j3 & 4294967295L)) + i2)) & 4294967295L) | (((long) ((int) (j3 >> 32))) << 32);
                        }
                        i8++;
                        i7 = i7;
                    }
                }
            }
            i7++;
        }
        return new p(this.f3838a, i4, this.f3839c || i2 > 0, i2, this.f3841e, this.f3842f, this.f3843g, this.f3844h, this.f3845i, this.f3846j, this.f3847k, this.f3848l, this.f3849m, this.n, this.o, this.p, this.q, this.r, this.s);
    }

    public final long e() {
        a1 a1Var = this.f3841e;
        return (((long) a1Var.getWidth()) << 32) | (((long) a1Var.getHeight()) & 4294967295L);
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getHeight() {
        return this.f3841e.getHeight();
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getWidth() {
        return this.f3841e.getWidth();
    }
}
