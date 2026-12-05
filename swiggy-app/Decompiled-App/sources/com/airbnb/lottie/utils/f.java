package com.airbnb.lottie.utils;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import androidx.camera.camera2.internal.l;
import com.airbnb.lottie.AsyncUpdates;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f14544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f14546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f14547g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f14548h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14549i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f14550j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f14551k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.airbnb.lottie.j f14552l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f14553m;
    public boolean n;

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        a(g());
        h(true);
    }

    public final float d() {
        com.airbnb.lottie.j jVar = this.f14552l;
        if (jVar == null) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float f2 = this.f14548h;
        float f3 = jVar.f14300l;
        return (f2 - f3) / (jVar.f14301m - f3);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        boolean z = false;
        if (this.f14553m) {
            h(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        com.airbnb.lottie.j jVar = this.f14552l;
        if (jVar == null || !this.f14553m) {
            return;
        }
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        long j3 = this.f14546f;
        float fAbs = (j3 != 0 ? j2 - j3 : 0L) / (jVar == null ? Float.MAX_VALUE : (1.0E9f / jVar.n) / Math.abs(this.f14544d));
        float f2 = this.f14547g;
        if (g()) {
            fAbs = -fAbs;
        }
        float f3 = f2 + fAbs;
        float f4 = f();
        float fE = e();
        PointF pointF = h.f14555a;
        if (f3 >= f4 && f3 <= fE) {
            z = true;
        }
        float f5 = this.f14547g;
        float fB = h.b(f3, f(), e());
        this.f14547g = fB;
        if (this.n) {
            fB = (float) Math.floor(fB);
        }
        this.f14548h = fB;
        this.f14546f = j2;
        if (z) {
            if (!this.n || this.f14547g != f5) {
                c();
            }
        } else if (getRepeatCount() == -1 || this.f14549i < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.f14545e = !this.f14545e;
                this.f14544d = -this.f14544d;
            } else {
                float fE2 = g() ? e() : f();
                this.f14547g = fE2;
                this.f14548h = fE2;
            }
            this.f14546f = j2;
            if (!this.n || this.f14547g != f5) {
                c();
            }
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
            }
            this.f14549i++;
        } else {
            float f6 = this.f14544d < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f() : e();
            this.f14547g = f6;
            this.f14548h = f6;
            h(true);
            if (!this.n || this.f14547g != f5) {
                c();
            }
            a(g());
        }
        if (this.f14552l != null) {
            float f7 = this.f14548h;
            float f8 = this.f14550j;
            if (f7 < f8 || f7 > this.f14551k) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(f8), Float.valueOf(this.f14551k), Float.valueOf(this.f14548h)));
            }
        }
        AsyncUpdates asyncUpdates2 = com.airbnb.lottie.d.f14273a;
    }

    public final float e() {
        com.airbnb.lottie.j jVar = this.f14552l;
        if (jVar == null) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float f2 = this.f14551k;
        return f2 == 2.14748365E9f ? jVar.f14301m : f2;
    }

    public final float f() {
        com.airbnb.lottie.j jVar = this.f14552l;
        if (jVar == null) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float f2 = this.f14550j;
        return f2 == -2.14748365E9f ? jVar.f14300l : f2;
    }

    public final boolean g() {
        return this.f14544d < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float f2;
        float fE;
        float f3;
        if (this.f14552l == null) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if (g()) {
            f2 = e() - this.f14548h;
            fE = e();
            f3 = f();
        } else {
            f2 = this.f14548h - f();
            fE = e();
            f3 = f();
        }
        return f2 / (fE - f3);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(d());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        com.airbnb.lottie.j jVar = this.f14552l;
        if (jVar == null) {
            return 0L;
        }
        return (long) jVar.b();
    }

    public final void h(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.f14553m = false;
        }
    }

    public final void i(float f2) {
        if (this.f14547g == f2) {
            return;
        }
        float fB = h.b(f2, f(), e());
        this.f14547g = fB;
        if (this.n) {
            fB = (float) Math.floor(fB);
        }
        this.f14548h = fB;
        this.f14546f = 0L;
        c();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.f14553m;
    }

    public final void j(float f2, float f3) {
        if (f2 > f3) {
            com.google.gson.internal.c.t(l.n("minFrame (", f2, ") must be <= maxFrame (", f3, ")"));
            return;
        }
        com.airbnb.lottie.j jVar = this.f14552l;
        float f4 = jVar == null ? -3.4028235E38f : jVar.f14300l;
        float f5 = jVar == null ? Float.MAX_VALUE : jVar.f14301m;
        float fB = h.b(f2, f4, f5);
        float fB2 = h.b(f3, f4, f5);
        if (fB == this.f14550j && fB2 == this.f14551k) {
            return;
        }
        this.f14550j = fB;
        this.f14551k = fB2;
        i((int) h.b(this.f14548h, fB, fB2));
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i2) {
        super.setRepeatMode(i2);
        if (i2 == 2 || !this.f14545e) {
            return;
        }
        this.f14545e = false;
        this.f14544d = -this.f14544d;
    }
}
