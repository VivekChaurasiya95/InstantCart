package com.caverock.androidsvg;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class s1 implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15821a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f15822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t1 f15823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15827h;

    public s1(a2 a2Var, h2 h2Var) {
        ArrayList arrayList = new ArrayList();
        this.f15821a = arrayList;
        this.f15823d = null;
        this.f15824e = false;
        this.f15825f = true;
        this.f15826g = -1;
        if (h2Var == null) {
            return;
        }
        h2Var.n(this);
        if (this.f15827h) {
            this.f15823d.b((t1) arrayList.get(this.f15826g));
            arrayList.set(this.f15826g, this.f15823d);
            this.f15827h = false;
        }
        t1 t1Var = this.f15823d;
        if (t1Var != null) {
            arrayList.add(t1Var);
        }
    }

    @Override // com.caverock.androidsvg.k0
    public final void a(float f2, float f3, float f4, float f5) {
        this.f15823d.a(f2, f3);
        this.f15821a.add(this.f15823d);
        this.f15823d = new t1(f4, f5, f4 - f2, f5 - f3);
        this.f15827h = false;
    }

    @Override // com.caverock.androidsvg.k0
    public final void b(float f2, float f3) {
        boolean z = this.f15827h;
        ArrayList arrayList = this.f15821a;
        if (z) {
            this.f15823d.b((t1) arrayList.get(this.f15826g));
            arrayList.set(this.f15826g, this.f15823d);
            this.f15827h = false;
        }
        t1 t1Var = this.f15823d;
        if (t1Var != null) {
            arrayList.add(t1Var);
        }
        this.b = f2;
        this.f15822c = f3;
        this.f15823d = new t1(f2, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f15826g = arrayList.size();
    }

    @Override // com.caverock.androidsvg.k0
    public final void c(float f2, float f3, float f4, float f5, float f6, float f7) {
        if (this.f15825f || this.f15824e) {
            this.f15823d.a(f2, f3);
            this.f15821a.add(this.f15823d);
            this.f15824e = false;
        }
        this.f15823d = new t1(f6, f7, f6 - f4, f7 - f5);
        this.f15827h = false;
    }

    @Override // com.caverock.androidsvg.k0
    public final void close() {
        this.f15821a.add(this.f15823d);
        e(this.b, this.f15822c);
        this.f15827h = true;
    }

    @Override // com.caverock.androidsvg.k0
    public final void d(float f2, float f3, float f4, boolean z, boolean z2, float f5, float f6) {
        this.f15824e = true;
        this.f15825f = false;
        t1 t1Var = this.f15823d;
        a2.a(t1Var.f15828a, t1Var.b, f2, f3, f4, z, z2, f5, f6, this);
        this.f15825f = true;
        this.f15827h = false;
    }

    @Override // com.caverock.androidsvg.k0
    public final void e(float f2, float f3) {
        this.f15823d.a(f2, f3);
        this.f15821a.add(this.f15823d);
        t1 t1Var = this.f15823d;
        this.f15823d = new t1(f2, f3, f2 - t1Var.f15828a, f3 - t1Var.b);
        this.f15827h = false;
    }
}
