package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.t0;
import androidx.compose.ui.text.b0;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.w;
import in.swiggy.android.network.interceptors.v;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4943a;
    public b1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.text.font.h f4944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4948g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.compose.ui.unit.d f4950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.compose.ui.text.a f4951j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4952k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f4954m;
    public b0 n;
    public LayoutDirection o;
    public long s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4949h = a.f4922a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f4953l = 0;
    public long p = androidx.compose.ui.unit.c.h(0, 0, 0, 0);
    public int q = -1;
    public int r = -1;

    public e(String str, b1 b1Var, androidx.compose.ui.text.font.h hVar, int i2, boolean z, int i3, int i4) {
        this.f4943a = str;
        this.b = b1Var;
        this.f4944c = hVar;
        this.f4945d = i2;
        this.f4946e = z;
        this.f4947f = i3;
        this.f4948g = i4;
    }

    public static long g(e eVar, long j2, LayoutDirection layoutDirection) {
        b1 b1Var = eVar.b;
        b bVar = eVar.f4954m;
        androidx.compose.ui.unit.d dVar = eVar.f4950i;
        dVar.getClass();
        b bVarM = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.m(bVar, layoutDirection, b1Var, dVar, eVar.f4944c);
        eVar.f4954m = bVarM;
        return bVarM.a(eVar.f4948g, j2);
    }

    public final int a(int i2, LayoutDirection layoutDirection) {
        int i3 = this.q;
        int i4 = this.r;
        if (i2 == i3 && i3 != -1) {
            return i4;
        }
        long jA = androidx.compose.ui.unit.c.a(0, i2, 0, Integer.MAX_VALUE);
        if (this.f4948g > 1) {
            jA = g(this, jA, layoutDirection);
        }
        b0 b0VarE = e(layoutDirection);
        long jM = v.m(b0VarE.b(), this.f4945d, jA, this.f4946e);
        boolean z = this.f4946e;
        int i5 = this.f4945d;
        int i6 = this.f4947f;
        int iM = t0.m(new androidx.compose.ui.text.a((androidx.compose.ui.text.platform.d) b0VarE, ((z || !(i5 == 2 || i5 == 4 || i5 == 5)) && i6 >= 1) ? i6 : 1, i5, jM).b());
        int iJ = androidx.compose.ui.unit.b.j(jA);
        if (iM < iJ) {
            iM = iJ;
        }
        this.q = i2;
        this.r = iM;
        return iM;
    }

    public final boolean b(long j2, LayoutDirection layoutDirection) {
        b0 b0Var;
        this.s = (this.s << 2) | 3;
        boolean z = true;
        long jG = this.f4948g > 1 ? g(this, j2, layoutDirection) : j2;
        androidx.compose.ui.text.a aVar = this.f4951j;
        boolean z2 = false;
        if (aVar != null && (b0Var = this.n) != null && !b0Var.a() && layoutDirection == this.o && (androidx.compose.ui.unit.b.c(jG, this.p) || (androidx.compose.ui.unit.b.i(jG) == androidx.compose.ui.unit.b.i(this.p) && androidx.compose.ui.unit.b.k(jG) == androidx.compose.ui.unit.b.k(this.p) && androidx.compose.ui.unit.b.h(jG) >= aVar.b() && !aVar.f8303d.f8330d))) {
            if (!androidx.compose.ui.unit.b.c(jG, this.p)) {
                androidx.compose.ui.text.a aVar2 = this.f4951j;
                aVar2.getClass();
                long jD = androidx.compose.ui.unit.c.d(jG, (((long) t0.m(Math.min(aVar2.f8301a.f8576i.c(), aVar2.d()))) << 32) | (((long) t0.m(aVar2.b())) & 4294967295L));
                this.f4953l = jD;
                if (this.f4945d == 3 || (((int) (jD >> 32)) >= aVar2.d() && ((int) (4294967295L & jD)) >= aVar2.b())) {
                    z = false;
                }
                this.f4952k = z;
                this.p = jG;
            }
            return false;
        }
        b0 b0VarE = e(layoutDirection);
        long jM = v.m(b0VarE.b(), this.f4945d, jG, this.f4946e);
        boolean z3 = this.f4946e;
        int i2 = this.f4945d;
        int i3 = this.f4947f;
        androidx.compose.ui.text.a aVar3 = new androidx.compose.ui.text.a((androidx.compose.ui.text.platform.d) b0VarE, ((z3 || !(i2 == 2 || i2 == 4 || i2 == 5)) && i3 >= 1) ? i3 : 1, i2, jM);
        this.p = jG;
        long jD2 = androidx.compose.ui.unit.c.d(jG, (((long) t0.m(aVar3.b())) & 4294967295L) | (((long) t0.m(aVar3.d())) << 32));
        this.f4953l = jD2;
        if (this.f4945d != 3 && (((int) (jD2 >> 32)) < aVar3.d() || ((int) (jD2 & 4294967295L)) < aVar3.b())) {
            z2 = true;
        }
        this.f4952k = z2;
        this.f4951j = aVar3;
        return true;
    }

    public final void c() {
        this.f4951j = null;
        this.n = null;
        this.o = null;
        this.q = -1;
        this.r = -1;
        this.p = androidx.compose.ui.unit.c.h(0, 0, 0, 0);
        this.f4953l = 0L;
        this.f4952k = false;
    }

    public final void d(androidx.compose.ui.unit.d dVar) {
        long jA;
        androidx.compose.ui.unit.d dVar2 = this.f4950i;
        if (dVar != null) {
            int i2 = a.b;
            jA = a.a(dVar.l0(), dVar.s0());
        } else {
            jA = a.f4922a;
        }
        if (dVar2 == null) {
            this.f4950i = dVar;
            this.f4949h = jA;
        } else if (dVar == null || this.f4949h != jA) {
            this.f4950i = dVar;
            this.f4949h = jA;
            this.s = (this.s << 2) | 1;
            c();
        }
    }

    public final b0 e(LayoutDirection layoutDirection) {
        b0 dVar = this.n;
        if (dVar == null || layoutDirection != this.o || dVar.a()) {
            this.o = layoutDirection;
            String str = this.f4943a;
            b1 b1VarS = com.facebook.appevents.c.S(this.b, layoutDirection);
            EmptyList emptyList = EmptyList.f87280a;
            androidx.compose.ui.unit.d dVar2 = this.f4950i;
            dVar2.getClass();
            dVar = new androidx.compose.ui.text.platform.d(str, b1VarS, emptyList, emptyList, this.f4944c, dVar2);
        }
        this.n = dVar;
        return dVar;
    }

    public final void f(String str, b1 b1Var, androidx.compose.ui.text.font.h hVar, int i2, boolean z, int i3, int i4) {
        this.f4943a = str;
        this.b = b1Var;
        this.f4944c = hVar;
        this.f4945d = i2;
        this.f4946e = z;
        this.f4947f = i3;
        this.f4948g = i4;
        this.s = (this.s << 2) | 2;
        c();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.f4951j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) a.b(this.f4949h));
        sb.append(", history=");
        return w.i(this.s, ", constraints=$)", sb);
    }
}
