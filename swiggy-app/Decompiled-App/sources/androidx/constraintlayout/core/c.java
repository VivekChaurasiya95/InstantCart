package androidx.constraintlayout.core;

import androidx.work.impl.model.z;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static boolean q = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f8978d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final z f8987m;
    public b p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8976a = 1000;
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8977c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8979e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8980f = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8982h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean[] f8983i = new boolean[32];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8984j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8985k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8986l = 32;
    public g[] n = new g[1000];
    public int o = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b[] f8981g = new b[32];

    public c() {
        s();
        z zVar = new z((char) 0, 5);
        zVar.b = new e();
        zVar.f12685c = new e();
        zVar.f12686d = new g[32];
        this.f8987m = zVar;
        f fVar = new f(zVar);
        fVar.f8989f = new g[128];
        fVar.f8990g = 0;
        fVar.f8991h = new androidx.work.impl.model.e(fVar);
        this.f8978d = fVar;
        this.p = new b(zVar);
    }

    public static int n(Object obj) {
        g gVar = ((androidx.constraintlayout.core.widgets.c) obj).f9171i;
        if (gVar != null) {
            return (int) (gVar.f8995e + 0.5f);
        }
        return 0;
    }

    public final g a(SolverVariable$Type solverVariable$Type) {
        e eVar = (e) this.f8987m.f12685c;
        int i2 = eVar.b;
        Object obj = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = eVar.f8988a;
            Object obj2 = objArr[i3];
            objArr[i3] = null;
            eVar.b = i3;
            obj = obj2;
        }
        g gVar = (g) obj;
        if (gVar == null) {
            gVar = new g(solverVariable$Type);
            gVar.f8999i = solverVariable$Type;
        } else {
            gVar.c();
            gVar.f8999i = solverVariable$Type;
        }
        int i4 = this.o;
        int i5 = this.f8976a;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            this.f8976a = i6;
            this.n = (g[]) Arrays.copyOf(this.n, i6);
        }
        g[] gVarArr = this.n;
        int i7 = this.o;
        this.o = i7 + 1;
        gVarArr[i7] = gVar;
        return gVar;
    }

    public final void b(g gVar, g gVar2, int i2, float f2, g gVar3, g gVar4, int i3, int i4) {
        b bVarL = l();
        if (gVar2 == gVar3) {
            bVarL.f8974d.g(gVar, 1.0f);
            bVarL.f8974d.g(gVar4, 1.0f);
            bVarL.f8974d.g(gVar2, -2.0f);
        } else {
            a aVar = bVarL.f8974d;
            if (f2 == 0.5f) {
                aVar.g(gVar, 1.0f);
                bVarL.f8974d.g(gVar2, -1.0f);
                bVarL.f8974d.g(gVar3, -1.0f);
                bVarL.f8974d.g(gVar4, 1.0f);
                if (i2 > 0 || i3 > 0) {
                    bVarL.b = (-i2) + i3;
                }
            } else if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                aVar.g(gVar, -1.0f);
                bVarL.f8974d.g(gVar2, 1.0f);
                bVarL.b = i2;
            } else if (f2 >= 1.0f) {
                aVar.g(gVar4, -1.0f);
                bVarL.f8974d.g(gVar3, 1.0f);
                bVarL.b = -i3;
            } else {
                float f3 = 1.0f - f2;
                aVar.g(gVar, f3 * 1.0f);
                bVarL.f8974d.g(gVar2, f3 * (-1.0f));
                bVarL.f8974d.g(gVar3, (-1.0f) * f2);
                bVarL.f8974d.g(gVar4, 1.0f * f2);
                if (i2 > 0 || i3 > 0) {
                    bVarL.b = (i3 * f2) + ((-i2) * f3);
                }
            }
        }
        if (i4 != 8) {
            bVarL.a(this, i4);
        }
        c(bVarL);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f7  */
    public final void c(b bVar) {
        boolean z;
        boolean z2;
        g gVarF;
        boolean z3 = true;
        if (this.f8985k + 1 >= this.f8986l || this.f8984j + 1 >= this.f8980f) {
            o();
        }
        if (bVar.f8975e) {
            z = false;
        } else {
            ArrayList arrayList = bVar.f8973c;
            if (this.f8981g.length != 0) {
                boolean z4 = false;
                while (!z4) {
                    int iD = bVar.f8974d.d();
                    for (int i2 = 0; i2 < iD; i2++) {
                        g gVarE = bVar.f8974d.e(i2);
                        if (gVarE.f8993c != -1 || gVarE.f8996f) {
                            arrayList.add(gVarE);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i3 = 0; i3 < size; i3++) {
                            g gVar = (g) arrayList.get(i3);
                            if (gVar.f8996f) {
                                bVar.h(this, gVar, true);
                            } else {
                                bVar.i(this, this.f8981g[gVar.f8993c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z4 = true;
                    }
                }
                if (bVar.f8972a != null && bVar.f8974d.d() == 0) {
                    bVar.f8975e = true;
                    this.b = true;
                }
            }
            if (bVar.e()) {
                return;
            }
            float f2 = bVar.b;
            float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                bVar.b = f2 * (-1.0f);
                a aVar = bVar.f8974d;
                int i4 = aVar.f8969h;
                for (int i5 = 0; i4 != -1 && i5 < aVar.f8963a; i5++) {
                    float[] fArr = aVar.f8968g;
                    fArr[i4] = fArr[i4] * (-1.0f);
                    i4 = aVar.f8967f[i4];
                }
            }
            int iD2 = bVar.f8974d.d();
            float f4 = 0.0f;
            float f5 = 0.0f;
            g gVar2 = null;
            g gVar3 = null;
            int i6 = 0;
            boolean z5 = false;
            boolean z6 = false;
            while (i6 < iD2) {
                float f6 = bVar.f8974d.f(i6);
                g gVarE2 = bVar.f8974d.e(i6);
                float f7 = f3;
                if (gVarE2.f8999i == SolverVariable$Type.UNRESTRICTED) {
                    if (gVar2 == null) {
                        if (gVarE2.f9002l <= 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        gVar2 = gVarE2;
                        f4 = f6;
                    } else {
                        if (f4 > f6) {
                            if (gVarE2.f9002l > 1) {
                                z5 = false;
                            }
                            gVar2 = gVarE2;
                            f4 = f6;
                        } else if (z5 || gVarE2.f9002l > 1) {
                        }
                        z5 = true;
                        gVar2 = gVarE2;
                        f4 = f6;
                    }
                } else if (gVar2 == null && f6 < f7) {
                    if (gVar3 == null) {
                        if (gVarE2.f9002l <= 1) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        gVar3 = gVarE2;
                        f5 = f6;
                    } else {
                        if (f5 > f6) {
                            if (gVarE2.f9002l > 1) {
                                z6 = false;
                            }
                            gVar3 = gVarE2;
                            f5 = f6;
                        } else if (z6 || gVarE2.f9002l > 1) {
                        }
                        z6 = true;
                        gVar3 = gVarE2;
                        f5 = f6;
                    }
                }
                i6++;
                f3 = f7;
            }
            float f8 = f3;
            if (gVar2 == null) {
                gVar2 = gVar3;
            }
            if (gVar2 == null) {
                z2 = true;
            } else {
                bVar.g(gVar2);
                z2 = false;
            }
            if (bVar.f8974d.d() == 0) {
                bVar.f8975e = true;
            }
            if (z2) {
                if (this.f8984j + 1 >= this.f8980f) {
                    o();
                }
                g gVarA = a(SolverVariable$Type.SLACK);
                int i7 = this.f8977c + 1;
                this.f8977c = i7;
                this.f8984j++;
                gVarA.b = i7;
                z zVar = this.f8987m;
                ((g[]) zVar.f12686d)[i7] = gVarA;
                bVar.f8972a = gVarA;
                int i8 = this.f8985k;
                h(bVar);
                if (this.f8985k == i8 + 1) {
                    b bVar2 = this.p;
                    bVar2.f8972a = null;
                    bVar2.f8974d.b();
                    for (int i9 = 0; i9 < bVar.f8974d.d(); i9++) {
                        bVar2.f8974d.a(bVar.f8974d.e(i9), bVar.f8974d.f(i9), true);
                    }
                    r(this.p);
                    if (gVarA.f8993c == -1) {
                        if (bVar.f8972a == gVarA && (gVarF = bVar.f(null, gVarA)) != null) {
                            bVar.g(gVarF);
                        }
                        if (!bVar.f8975e) {
                            bVar.f8972a.e(this, bVar);
                        }
                        ((e) zVar.b).b(bVar);
                        this.f8985k--;
                    }
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            g gVar4 = bVar.f8972a;
            if (gVar4 == null) {
                return;
            }
            if (gVar4.f8999i != SolverVariable$Type.UNRESTRICTED && bVar.b < f8) {
                return;
            } else {
                z = z3;
            }
        }
        if (z) {
            return;
        }
        h(bVar);
    }

    public final void d(g gVar, int i2) {
        int i3 = gVar.f8993c;
        if (i3 == -1) {
            gVar.d(this, i2);
            for (int i4 = 0; i4 < this.f8977c + 1; i4++) {
                g gVar2 = ((g[]) this.f8987m.f12686d)[i4];
            }
            return;
        }
        if (i3 == -1) {
            b bVarL = l();
            bVarL.f8972a = gVar;
            float f2 = i2;
            gVar.f8995e = f2;
            bVarL.b = f2;
            bVarL.f8975e = true;
            c(bVarL);
            return;
        }
        b bVar = this.f8981g[i3];
        if (bVar.f8975e) {
            bVar.b = i2;
            return;
        }
        if (bVar.f8974d.d() == 0) {
            bVar.f8975e = true;
            bVar.b = i2;
            return;
        }
        b bVarL2 = l();
        if (i2 < 0) {
            bVarL2.b = i2 * (-1);
            bVarL2.f8974d.g(gVar, 1.0f);
        } else {
            bVarL2.b = i2;
            bVarL2.f8974d.g(gVar, -1.0f);
        }
        c(bVarL2);
    }

    public final void e(g gVar, g gVar2, int i2, int i3) {
        if (i3 == 8 && gVar2.f8996f && gVar.f8993c == -1) {
            gVar.d(this, gVar2.f8995e + i2);
            return;
        }
        b bVarL = l();
        boolean z = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z = true;
            }
            bVarL.b = i2;
        }
        a aVar = bVarL.f8974d;
        if (z) {
            aVar.g(gVar, 1.0f);
            bVarL.f8974d.g(gVar2, -1.0f);
        } else {
            aVar.g(gVar, -1.0f);
            bVarL.f8974d.g(gVar2, 1.0f);
        }
        if (i3 != 8) {
            bVarL.a(this, i3);
        }
        c(bVarL);
    }

    public final void f(g gVar, g gVar2, int i2, int i3) {
        b bVarL = l();
        g gVarM = m();
        gVarM.f8994d = 0;
        bVarL.b(gVar, gVar2, gVarM, i2);
        if (i3 != 8) {
            bVarL.f8974d.g(j(i3), (int) (bVarL.f8974d.c(gVarM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void g(g gVar, g gVar2, int i2, int i3) {
        b bVarL = l();
        g gVarM = m();
        gVarM.f8994d = 0;
        bVarL.c(gVar, gVar2, gVarM, i2);
        if (i3 != 8) {
            bVarL.f8974d.g(j(i3), (int) (bVarL.f8974d.c(gVarM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void h(b bVar) {
        int i2;
        if (bVar.f8975e) {
            bVar.f8972a.d(this, bVar.b);
        } else {
            b[] bVarArr = this.f8981g;
            int i3 = this.f8985k;
            bVarArr[i3] = bVar;
            g gVar = bVar.f8972a;
            gVar.f8993c = i3;
            this.f8985k = i3 + 1;
            gVar.e(this, bVar);
        }
        if (this.b) {
            int i4 = 0;
            while (i4 < this.f8985k) {
                if (this.f8981g[i4] == null) {
                    System.out.println("WTF");
                }
                b bVar2 = this.f8981g[i4];
                if (bVar2 != null && bVar2.f8975e) {
                    bVar2.f8972a.d(this, bVar2.b);
                    ((e) this.f8987m.b).b(bVar2);
                    this.f8981g[i4] = null;
                    int i5 = i4 + 1;
                    int i6 = i5;
                    while (true) {
                        i2 = this.f8985k;
                        if (i5 >= i2) {
                            break;
                        }
                        b[] bVarArr2 = this.f8981g;
                        int i7 = i5 - 1;
                        b bVar3 = bVarArr2[i5];
                        bVarArr2[i7] = bVar3;
                        g gVar2 = bVar3.f8972a;
                        if (gVar2.f8993c == i5) {
                            gVar2.f8993c = i7;
                        }
                        i6 = i5;
                        i5++;
                    }
                    if (i6 < i2) {
                        this.f8981g[i6] = null;
                    }
                    this.f8985k = i2 - 1;
                    i4--;
                }
                i4++;
            }
            this.b = false;
        }
    }

    public final void i() {
        for (int i2 = 0; i2 < this.f8985k; i2++) {
            b bVar = this.f8981g[i2];
            bVar.f8972a.f8995e = bVar.b;
        }
    }

    public final g j(int i2) {
        if (this.f8984j + 1 >= this.f8980f) {
            o();
        }
        g gVarA = a(SolverVariable$Type.ERROR);
        float[] fArr = gVarA.f8998h;
        int i3 = this.f8977c + 1;
        this.f8977c = i3;
        this.f8984j++;
        gVarA.b = i3;
        gVarA.f8994d = i2;
        ((g[]) this.f8987m.f12686d)[i3] = gVarA;
        f fVar = this.f8978d;
        fVar.f8991h.b = gVarA;
        Arrays.fill(fArr, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        fArr[gVarA.f8994d] = 1.0f;
        fVar.j(gVarA);
        return gVarA;
    }

    public final g k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f8984j + 1 >= this.f8980f) {
            o();
        }
        if (!(obj instanceof androidx.constraintlayout.core.widgets.c)) {
            return null;
        }
        androidx.constraintlayout.core.widgets.c cVar = (androidx.constraintlayout.core.widgets.c) obj;
        g gVar = cVar.f9171i;
        if (gVar == null) {
            cVar.k();
            gVar = cVar.f9171i;
        }
        int i2 = gVar.b;
        z zVar = this.f8987m;
        if (i2 != -1 && i2 <= this.f8977c && ((g[]) zVar.f12686d)[i2] != null) {
            return gVar;
        }
        if (i2 != -1) {
            gVar.c();
        }
        int i3 = this.f8977c + 1;
        this.f8977c = i3;
        this.f8984j++;
        gVar.b = i3;
        gVar.f8999i = SolverVariable$Type.UNRESTRICTED;
        ((g[]) zVar.f12686d)[i3] = gVar;
        return gVar;
    }

    public final b l() {
        Object obj;
        z zVar = this.f8987m;
        e eVar = (e) zVar.b;
        int i2 = eVar.b;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = eVar.f8988a;
            obj = objArr[i3];
            objArr[i3] = null;
            eVar.b = i3;
        } else {
            obj = null;
        }
        b bVar = (b) obj;
        if (bVar == null) {
            return new b(zVar);
        }
        bVar.f8972a = null;
        bVar.f8974d.b();
        bVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        bVar.f8975e = false;
        return bVar;
    }

    public final g m() {
        if (this.f8984j + 1 >= this.f8980f) {
            o();
        }
        g gVarA = a(SolverVariable$Type.SLACK);
        int i2 = this.f8977c + 1;
        this.f8977c = i2;
        this.f8984j++;
        gVarA.b = i2;
        ((g[]) this.f8987m.f12686d)[i2] = gVarA;
        return gVarA;
    }

    public final void o() {
        int i2 = this.f8979e * 2;
        this.f8979e = i2;
        this.f8981g = (b[]) Arrays.copyOf(this.f8981g, i2);
        z zVar = this.f8987m;
        zVar.f12686d = (g[]) Arrays.copyOf((g[]) zVar.f12686d, this.f8979e);
        int i3 = this.f8979e;
        this.f8983i = new boolean[i3];
        this.f8980f = i3;
        this.f8986l = i3;
    }

    public final void p() {
        f fVar = this.f8978d;
        if (fVar.e()) {
            i();
            return;
        }
        if (!this.f8982h) {
            q(fVar);
            return;
        }
        for (int i2 = 0; i2 < this.f8985k; i2++) {
            if (!this.f8981g[i2].f8975e) {
                q(fVar);
                return;
            }
        }
        i();
    }

    public final void q(f fVar) {
        for (int i2 = 0; i2 < this.f8985k; i2++) {
            b bVar = this.f8981g[i2];
            if (bVar.f8972a.f8999i != SolverVariable$Type.UNRESTRICTED) {
                float f2 = bVar.b;
                float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3++;
                        float f4 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.f8985k) {
                            b bVar2 = this.f8981g[i6];
                            if (bVar2.f8972a.f8999i != SolverVariable$Type.UNRESTRICTED && !bVar2.f8975e && bVar2.b < f3) {
                                int iD = bVar2.f8974d.d();
                                int i8 = 0;
                                while (i8 < iD) {
                                    g gVarE = bVar2.f8974d.e(i8);
                                    float fC = bVar2.f8974d.c(gVarE);
                                    if (fC > f3) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f5 = gVarE.f8997g[i9] / fC;
                                            if ((f5 < f4 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = gVarE.b;
                                                i4 = i6;
                                                f4 = f5;
                                            }
                                        }
                                    }
                                    i8++;
                                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                            }
                            i6++;
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i4 != -1) {
                            b bVar3 = this.f8981g[i4];
                            bVar3.f8972a.f8993c = -1;
                            bVar3.g(((g[]) this.f8987m.f12686d)[i5]);
                            g gVar = bVar3.f8972a;
                            gVar.f8993c = i4;
                            gVar.e(this, bVar3);
                        } else {
                            z = true;
                        }
                        if (i3 > this.f8984j / 2) {
                            z = true;
                        }
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    break;
                }
            }
        }
        r(fVar);
        i();
    }

    public final void r(b bVar) {
        boolean z;
        int i2 = 0;
        for (int i3 = 0; i3 < this.f8984j; i3++) {
            this.f8983i[i3] = false;
        }
        boolean z2 = false;
        int i4 = 0;
        while (!z2) {
            i4++;
            if (i4 >= this.f8984j * 2) {
                return;
            }
            g gVar = bVar.f8972a;
            if (gVar != null) {
                this.f8983i[gVar.b] = true;
            }
            g gVarD = bVar.d(this.f8983i);
            if (gVarD != null) {
                boolean[] zArr = this.f8983i;
                int i5 = gVarD.b;
                if (zArr[i5]) {
                    return;
                } else {
                    zArr[i5] = true;
                }
            }
            if (gVarD != null) {
                float f2 = Float.MAX_VALUE;
                int i6 = i2;
                int i7 = -1;
                while (i6 < this.f8985k) {
                    b bVar2 = this.f8981g[i6];
                    if (bVar2.f8972a.f8999i != SolverVariable$Type.UNRESTRICTED && !bVar2.f8975e) {
                        a aVar = bVar2.f8974d;
                        int i8 = aVar.f8969h;
                        if (i8 == -1) {
                            z = false;
                            break;
                        }
                        int i9 = i2;
                        while (true) {
                            if (i8 == -1 || i9 >= aVar.f8963a) {
                                z = false;
                                break;
                            } else if (aVar.f8966e[i8] == gVarD.b) {
                                z = true;
                                break;
                            } else {
                                i8 = aVar.f8967f[i8];
                                i9++;
                            }
                        }
                        if (z) {
                            float fC = bVar2.f8974d.c(gVarD);
                            if (fC < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                float f3 = (-bVar2.b) / fC;
                                if (f3 < f2) {
                                    i7 = i6;
                                    f2 = f3;
                                }
                            }
                        }
                    }
                    i6++;
                    i2 = 0;
                }
                if (i7 > -1) {
                    b bVar3 = this.f8981g[i7];
                    bVar3.f8972a.f8993c = -1;
                    bVar3.g(gVarD);
                    g gVar2 = bVar3.f8972a;
                    gVar2.f8993c = i7;
                    gVar2.e(this, bVar3);
                }
            } else {
                z2 = true;
            }
            i2 = 0;
        }
    }

    public final void s() {
        for (int i2 = 0; i2 < this.f8985k; i2++) {
            b bVar = this.f8981g[i2];
            if (bVar != null) {
                ((e) this.f8987m.b).b(bVar);
            }
            this.f8981g[i2] = null;
        }
    }

    public final void t() {
        z zVar;
        int i2 = 0;
        while (true) {
            zVar = this.f8987m;
            g[] gVarArr = (g[]) zVar.f12686d;
            if (i2 >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i2];
            if (gVar != null) {
                gVar.c();
            }
            i2++;
        }
        e eVar = (e) zVar.f12685c;
        g[] gVarArr2 = this.n;
        int length = this.o;
        eVar.getClass();
        if (length > gVarArr2.length) {
            length = gVarArr2.length;
        }
        for (int i3 = 0; i3 < length; i3++) {
            g gVar2 = gVarArr2[i3];
            int i4 = eVar.b;
            Object[] objArr = eVar.f8988a;
            if (i4 < objArr.length) {
                objArr[i4] = gVar2;
                eVar.b = i4 + 1;
            }
        }
        this.o = 0;
        Arrays.fill((g[]) zVar.f12686d, (Object) null);
        this.f8977c = 0;
        f fVar = this.f8978d;
        fVar.f8990g = 0;
        fVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f8984j = 1;
        for (int i5 = 0; i5 < this.f8985k; i5++) {
            b bVar = this.f8981g[i5];
        }
        s();
        this.f8985k = 0;
        this.p = new b(zVar);
    }
}
