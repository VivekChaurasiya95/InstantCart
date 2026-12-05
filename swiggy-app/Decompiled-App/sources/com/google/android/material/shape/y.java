package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f22374a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f22376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f22377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f22379g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f22380h = new ArrayList();

    public y() {
        e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 270.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final void a(float f2, float f3, float f4, float f5, float f6, float f7) {
        u uVar = new u(f2, f3, f4, f5);
        uVar.f22369f = f6;
        uVar.f22370g = f7;
        this.f22379g.add(uVar);
        s sVar = new s(uVar);
        float f8 = f6 + f7;
        boolean z = f7 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z) {
            f6 = (f6 + 180.0f) % 360.0f;
        }
        float f9 = z ? (180.0f + f8) % 360.0f : f8;
        b(f6);
        this.f22380h.add(sVar);
        this.f22377e = f9;
        double d2 = f8;
        this.f22375c = (((f4 - f2) / 2.0f) * ((float) Math.cos(Math.toRadians(d2)))) + ((f2 + f4) * 0.5f);
        this.f22376d = (((f5 - f3) / 2.0f) * ((float) Math.sin(Math.toRadians(d2)))) + ((f3 + f5) * 0.5f);
    }

    public final void b(float f2) {
        float f3 = this.f22377e;
        if (f3 == f2) {
            return;
        }
        float f4 = ((f2 - f3) + 360.0f) % 360.0f;
        if (f4 > 180.0f) {
            return;
        }
        float f5 = this.f22375c;
        float f6 = this.f22376d;
        u uVar = new u(f5, f6, f5, f6);
        uVar.f22369f = this.f22377e;
        uVar.f22370g = f4;
        this.f22380h.add(new s(uVar));
        this.f22377e = f2;
    }

    public final void c(Matrix matrix, Path path) {
        ArrayList arrayList = this.f22379g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((w) arrayList.get(i2)).a(matrix, path);
        }
    }

    public final void d(float f2, float f3) {
        v vVar = new v();
        vVar.b = f2;
        vVar.f22371c = f3;
        this.f22379g.add(vVar);
        t tVar = new t(vVar, this.f22375c, this.f22376d);
        float fB = tVar.b() + 270.0f;
        float fB2 = tVar.b() + 270.0f;
        b(fB);
        this.f22380h.add(tVar);
        this.f22377e = fB2;
        this.f22375c = f2;
        this.f22376d = f3;
    }

    public final void e(float f2, float f3, float f4, float f5) {
        this.f22374a = f2;
        this.b = f3;
        this.f22375c = f2;
        this.f22376d = f3;
        this.f22377e = f4;
        this.f22378f = (f4 + f5) % 360.0f;
        this.f22379g.clear();
        this.f22380h.clear();
    }
}
