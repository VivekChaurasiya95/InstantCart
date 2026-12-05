package androidx.constraintlayout.core;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g[] f8989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.work.impl.model.e f8991h;

    @Override // androidx.constraintlayout.core.b
    public final g d(boolean[] zArr) {
        int i2 = -1;
        for (int i3 = 0; i3 < this.f8990g; i3++) {
            g[] gVarArr = this.f8989f;
            g gVar = gVarArr[i3];
            if (!zArr[gVar.b]) {
                androidx.work.impl.model.e eVar = this.f8991h;
                eVar.b = gVar;
                int i4 = 8;
                if (i2 != -1) {
                    g gVar2 = gVarArr[i2];
                    while (i4 >= 0) {
                        float f2 = gVar2.f8998h[i4];
                        float f3 = ((g) eVar.b).f8998h[i4];
                        if (f3 != f2) {
                            if (f3 >= f2) {
                                break;
                            }
                            i2 = i3;
                            break;
                            break;
                        }
                        i4--;
                    }
                } else {
                    while (i4 >= 0) {
                        float f4 = ((g) eVar.b).f8998h[i4];
                        if (f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            break;
                        }
                        if (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            i2 = i3;
                            break;
                        }
                        i4--;
                    }
                }
            }
        }
        if (i2 == -1) {
            return null;
        }
        return this.f8989f[i2];
    }

    @Override // androidx.constraintlayout.core.b
    public final boolean e() {
        return this.f8990g == 0;
    }

    @Override // androidx.constraintlayout.core.b
    public final void i(c cVar, b bVar, boolean z) {
        g gVar = bVar.f8972a;
        if (gVar == null) {
            return;
        }
        float[] fArr = gVar.f8998h;
        a aVar = bVar.f8974d;
        int iD = aVar.d();
        for (int i2 = 0; i2 < iD; i2++) {
            g gVarE = aVar.e(i2);
            float f2 = aVar.f(i2);
            androidx.work.impl.model.e eVar = this.f8991h;
            eVar.b = gVarE;
            if (gVarE.f8992a) {
                boolean z2 = true;
                for (int i3 = 0; i3 < 9; i3++) {
                    float[] fArr2 = ((g) eVar.b).f8998h;
                    float f3 = (fArr[i3] * f2) + fArr2[i3];
                    fArr2[i3] = f3;
                    if (Math.abs(f3) < 1.0E-4f) {
                        ((g) eVar.b).f8998h[i3] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((f) eVar.f12623c).k((g) eVar.b);
                }
            } else {
                for (int i4 = 0; i4 < 9; i4++) {
                    float f4 = fArr[i4];
                    if (f4 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        float f5 = f4 * f2;
                        if (Math.abs(f5) < 1.0E-4f) {
                            f5 = 0.0f;
                        }
                        ((g) eVar.b).f8998h[i4] = f5;
                    } else {
                        ((g) eVar.b).f8998h[i4] = 0.0f;
                    }
                }
                j(gVarE);
            }
            this.b = (bVar.b * f2) + this.b;
        }
        k(gVar);
    }

    public final void j(g gVar) {
        int i2 = this.f8990g + 1;
        g[] gVarArr = this.f8989f;
        if (i2 > gVarArr.length) {
            g[] gVarArr2 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length * 2);
            this.f8989f = gVarArr2;
        }
        g[] gVarArr3 = this.f8989f;
        int i3 = this.f8990g;
        gVarArr3[i3] = gVar;
        int i4 = i3 + 1;
        this.f8990g = i4;
        if (i4 > 1) {
            int i5 = gVar.b;
        }
        gVar.f8992a = true;
        gVar.a(this);
    }

    public final void k(g gVar) {
        int i2 = 0;
        while (i2 < this.f8990g) {
            if (this.f8989f[i2] == gVar) {
                while (true) {
                    int i3 = this.f8990g;
                    if (i2 >= i3 - 1) {
                        this.f8990g = i3 - 1;
                        gVar.f8992a = false;
                        return;
                    } else {
                        g[] gVarArr = this.f8989f;
                        int i4 = i2 + 1;
                        gVarArr[i2] = gVarArr[i4];
                        i2 = i4;
                    }
                }
            } else {
                i2++;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b
    public final String toString() {
        androidx.work.impl.model.e eVar = this.f8991h;
        String strH = androidx.activity.a.h(this.b, ") : ", new StringBuilder(" goal -> ("));
        for (int i2 = 0; i2 < this.f8990g; i2++) {
            eVar.b = this.f8989f[i2];
            strH = strH + eVar + " ";
        }
        return strH;
    }
}
