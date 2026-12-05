package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.animation.Interpolator;
import androidx.camera.camera2.internal.f2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9297a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f9298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9299d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f2 f9301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Interpolator f9302g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9305j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f9308m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.constraintlayout.core.motion.utils.e f9300e = new androidx.constraintlayout.core.motion.utils.e(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9303h = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f9307l = new Rect();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f9306k = System.nanoTime();

    public e0(f2 f2Var, p pVar, int i2, int i3, int i4, Interpolator interpolator, int i5, int i6) {
        this.f9308m = false;
        this.f9301f = f2Var;
        this.f9298c = pVar;
        this.f9299d = i3;
        if (((ArrayList) f2Var.f1070e) == null) {
            f2Var.f1070e = new ArrayList();
        }
        ((ArrayList) f2Var.f1070e).add(this);
        this.f9302g = interpolator;
        this.f9297a = i5;
        this.b = i6;
        if (i4 == 3) {
            this.f9308m = true;
        }
        this.f9305j = i2 == 0 ? Float.MAX_VALUE : 1.0f / i2;
        a();
    }

    public final void a() {
        boolean z = this.f9303h;
        int i2 = this.b;
        int i3 = this.f9297a;
        Interpolator interpolator = this.f9302g;
        p pVar = this.f9298c;
        f2 f2Var = this.f9301f;
        if (z) {
            long jNanoTime = System.nanoTime();
            long j2 = jNanoTime - this.f9306k;
            this.f9306k = jNanoTime;
            float f2 = this.f9304i - (((float) (j2 * 1.0E-6d)) * this.f9305j);
            this.f9304i = f2;
            if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                this.f9304i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            float interpolation = this.f9304i;
            if (interpolator != null) {
                interpolation = interpolator.getInterpolation(interpolation);
            }
            boolean zD = pVar.d(interpolation, jNanoTime, pVar.b, this.f9300e);
            if (this.f9304i <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                if (i3 != -1) {
                    pVar.b.setTag(i3, Long.valueOf(System.nanoTime()));
                }
                if (i2 != -1) {
                    pVar.b.setTag(i2, null);
                }
                ((ArrayList) f2Var.f1071f).add(this);
            }
            if (this.f9304i > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || zD) {
                ((MotionLayout) f2Var.f1067a).invalidate();
                return;
            }
            return;
        }
        long jNanoTime2 = System.nanoTime();
        long j3 = jNanoTime2 - this.f9306k;
        this.f9306k = jNanoTime2;
        float f3 = (((float) (j3 * 1.0E-6d)) * this.f9305j) + this.f9304i;
        this.f9304i = f3;
        if (f3 >= 1.0f) {
            this.f9304i = 1.0f;
        }
        float interpolation2 = this.f9304i;
        if (interpolator != null) {
            interpolation2 = interpolator.getInterpolation(interpolation2);
        }
        boolean zD2 = pVar.d(interpolation2, jNanoTime2, pVar.b, this.f9300e);
        if (this.f9304i >= 1.0f) {
            if (i3 != -1) {
                pVar.b.setTag(i3, Long.valueOf(System.nanoTime()));
            }
            if (i2 != -1) {
                pVar.b.setTag(i2, null);
            }
            if (!this.f9308m) {
                ((ArrayList) f2Var.f1071f).add(this);
            }
        }
        if (this.f9304i < 1.0f || zD2) {
            ((MotionLayout) f2Var.f1067a).invalidate();
        }
    }

    public final void b() {
        this.f9303h = true;
        int i2 = this.f9299d;
        if (i2 != -1) {
            this.f9305j = i2 == 0 ? Float.MAX_VALUE : 1.0f / i2;
        }
        ((MotionLayout) this.f9301f.f1067a).invalidate();
        this.f9306k = System.nanoTime();
    }
}
