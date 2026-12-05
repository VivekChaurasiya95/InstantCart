package com.airbnb.lottie.animation.keyframe;

import android.view.animation.Interpolator;
import com.airbnb.lottie.AsyncUpdates;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f14079c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.widget.compact.item.v2.compose.factory.j f14081e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f14078a = new ArrayList(1);
    public boolean b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f14080d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f14082f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f14083g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f14084h = -1.0f;

    public e(List list) {
        b dVar;
        if (list.isEmpty()) {
            dVar = new com.moengage.core.internal.utils.a(16);
        } else {
            dVar = list.size() == 1 ? new d(list) : new c(list);
        }
        this.f14079c = dVar;
    }

    public final void a(a aVar) {
        this.f14078a.add(aVar);
    }

    public final com.airbnb.lottie.value.a b() {
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        return this.f14079c.d();
    }

    public float c() {
        if (this.f14084h == -1.0f) {
            this.f14084h = this.f14079c.m();
        }
        return this.f14084h;
    }

    public final float d() {
        Interpolator interpolator;
        com.airbnb.lottie.value.a aVarB = b();
        return (aVarB == null || aVarB.c() || (interpolator = aVarB.f14577d) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : interpolator.getInterpolation(e());
    }

    public final float e() {
        if (this.b) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        com.airbnb.lottie.value.a aVarB = b();
        return aVarB.c() ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : (this.f14080d - aVarB.b()) / (aVarB.a() - aVarB.b());
    }

    public Object f() {
        float fE = e();
        if (this.f14081e == null && this.f14079c.b(fE) && !l()) {
            return this.f14082f;
        }
        com.airbnb.lottie.value.a aVarB = b();
        Interpolator interpolator = aVarB.f14578e;
        Interpolator interpolator2 = aVarB.f14579f;
        Object objG = (interpolator == null || interpolator2 == null) ? g(aVarB, d()) : h(aVarB, fE, interpolator.getInterpolation(fE), interpolator2.getInterpolation(fE));
        this.f14082f = objG;
        return objG;
    }

    public abstract Object g(com.airbnb.lottie.value.a aVar, float f2);

    public Object h(com.airbnb.lottie.value.a aVar, float f2, float f3, float f4) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void i() {
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f14078a;
            if (i2 >= arrayList.size()) {
                AsyncUpdates asyncUpdates2 = com.airbnb.lottie.d.f14273a;
                return;
            } else {
                ((a) arrayList.get(i2)).a();
                i2++;
            }
        }
    }

    public void j(float f2) {
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        b bVar = this.f14079c;
        if (bVar.isEmpty()) {
            return;
        }
        if (this.f14083g == -1.0f) {
            this.f14083g = bVar.h();
        }
        float f3 = this.f14083g;
        if (f2 < f3) {
            if (f3 == -1.0f) {
                this.f14083g = bVar.h();
            }
            f2 = this.f14083g;
        } else if (f2 > c()) {
            f2 = c();
        }
        if (f2 == this.f14080d) {
            return;
        }
        this.f14080d = f2;
        if (bVar.f(f2)) {
            i();
        }
    }

    public final void k(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar) {
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = this.f14081e;
        if (jVar2 != null) {
            jVar2.getClass();
        }
        this.f14081e = jVar;
    }

    public boolean l() {
        return false;
    }
}
