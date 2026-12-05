package com.robinhood.ticker;

import androidx.compose.foundation.lazy.staggeredgrid.j;
import androidx.compose.material.f1;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j[] f25409a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f25410c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f25411d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char[] f25412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f25416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f25417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f25418k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f25419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f25420m;
    public float n;
    public float o;
    public float p;
    public int q;

    public b(j[] jVarArr, c cVar) {
        this.f25409a = jVarArr;
        this.b = cVar;
    }

    public final void a() {
        float fA = this.b.a(this.f25411d);
        float f2 = this.f25419l;
        float f3 = this.f25420m;
        if (f2 != f3 || f3 == fA) {
            return;
        }
        this.f25420m = fA;
        this.f25419l = fA;
        this.n = fA;
    }

    public final void b(char c2) {
        f1 f1Var;
        this.f25411d = c2;
        this.f25418k = this.f25419l;
        float fA = this.b.a(c2);
        this.f25420m = fA;
        this.n = Math.max(this.f25418k, fA);
        this.f25412e = null;
        int i2 = 0;
        while (true) {
            j[] jVarArr = this.f25409a;
            if (i2 >= jVarArr.length) {
                break;
            }
            j jVar = jVarArr[i2];
            char c3 = this.f25410c;
            char c4 = this.f25411d;
            int iU = jVar.u(c3);
            int iU2 = jVar.u(c4);
            if (iU < 0 || iU2 < 0) {
                f1Var = null;
            } else {
                if (c3 != 0 && c4 != 0 && iU2 < iU) {
                    int i3 = iU - iU2;
                    int i4 = jVar.f4173a;
                    if ((i4 - iU) + iU2 < i3) {
                        iU2 += i4;
                    }
                }
                f1Var = new f1(iU, iU2, 6);
            }
            if (f1Var != null) {
                this.f25412e = (char[]) jVarArr[i2].b;
                this.f25413f = f1Var.b;
                this.f25414g = f1Var.f5574c;
            }
            i2++;
        }
        if (this.f25412e == null) {
            char c5 = this.f25410c;
            char c6 = this.f25411d;
            if (c5 == c6) {
                this.f25412e = new char[]{c5};
                this.f25414g = 0;
                this.f25413f = 0;
            } else {
                this.f25412e = new char[]{c5, c6};
                this.f25413f = 0;
                this.f25414g = 1;
            }
        }
        this.q = this.f25414g < this.f25413f ? -1 : 1;
        this.p = this.o;
        this.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }
}
