package com.airbnb.lottie.value;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.j;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f14575a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f14576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Interpolator f14577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f14578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator f14579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f14580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f14581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f14582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f14583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f14586m;
    public float n;
    public PointF o;
    public PointF p;

    public a(Object obj) {
        this.f14582i = -3987645.8f;
        this.f14583j = -3987645.8f;
        this.f14584k = 784923401;
        this.f14585l = 784923401;
        this.f14586m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.f14575a = null;
        this.b = obj;
        this.f14576c = obj;
        this.f14577d = null;
        this.f14578e = null;
        this.f14579f = null;
        this.f14580g = Float.MIN_VALUE;
        this.f14581h = Float.valueOf(Float.MAX_VALUE);
    }

    public final float a() {
        j jVar = this.f14575a;
        if (jVar == null) {
            return 1.0f;
        }
        if (this.n == Float.MIN_VALUE) {
            if (this.f14581h == null) {
                this.n = 1.0f;
            } else {
                this.n = (float) (((double) b()) + (((double) (this.f14581h.floatValue() - this.f14580g)) / ((double) (jVar.f14301m - jVar.f14300l))));
            }
        }
        return this.n;
    }

    public final float b() {
        j jVar = this.f14575a;
        if (jVar == null) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if (this.f14586m == Float.MIN_VALUE) {
            float f2 = jVar.f14300l;
            this.f14586m = (this.f14580g - f2) / (jVar.f14301m - f2);
        }
        return this.f14586m;
    }

    public final boolean c() {
        return this.f14577d == null && this.f14578e == null && this.f14579f == null;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.b + ", endValue=" + this.f14576c + ", startFrame=" + this.f14580g + ", endFrame=" + this.f14581h + ", interpolator=" + this.f14577d + '}';
    }

    public a(j jVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f2) {
        this.f14582i = -3987645.8f;
        this.f14583j = -3987645.8f;
        this.f14584k = 784923401;
        this.f14585l = 784923401;
        this.f14586m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.f14575a = jVar;
        this.b = obj;
        this.f14576c = obj2;
        this.f14577d = null;
        this.f14578e = interpolator;
        this.f14579f = interpolator2;
        this.f14580g = f2;
        this.f14581h = null;
    }

    public a(j jVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f2, Float f3) {
        this.f14582i = -3987645.8f;
        this.f14583j = -3987645.8f;
        this.f14584k = 784923401;
        this.f14585l = 784923401;
        this.f14586m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.f14575a = jVar;
        this.b = obj;
        this.f14576c = obj2;
        this.f14577d = interpolator;
        this.f14578e = interpolator2;
        this.f14579f = interpolator3;
        this.f14580g = f2;
        this.f14581h = f3;
    }

    public a(j jVar, Object obj, Object obj2, Interpolator interpolator, float f2, Float f3) {
        this.f14582i = -3987645.8f;
        this.f14583j = -3987645.8f;
        this.f14584k = 784923401;
        this.f14585l = 784923401;
        this.f14586m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.f14575a = jVar;
        this.b = obj;
        this.f14576c = obj2;
        this.f14577d = interpolator;
        this.f14578e = null;
        this.f14579f = null;
        this.f14580g = f2;
        this.f14581h = f3;
    }

    public a(com.airbnb.lottie.model.content.c cVar, com.airbnb.lottie.model.content.c cVar2) {
        this.f14582i = -3987645.8f;
        this.f14583j = -3987645.8f;
        this.f14584k = 784923401;
        this.f14585l = 784923401;
        this.f14586m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.f14575a = null;
        this.b = cVar;
        this.f14576c = cVar2;
        this.f14577d = null;
        this.f14578e = null;
        this.f14579f = null;
        this.f14580g = Float.MIN_VALUE;
        this.f14581h = Float.valueOf(Float.MAX_VALUE);
    }
}
