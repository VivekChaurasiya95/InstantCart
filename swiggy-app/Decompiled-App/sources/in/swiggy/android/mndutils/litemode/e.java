package in.swiggy.android.mndutils.litemode;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.LinearInterpolator;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57167e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f57170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f57171i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f57175m;
    public ValueAnimator n;
    public ValueAnimator o;
    public in.swiggy.android.imOverlay.ui.b p;
    public boolean r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f57168f = new ObservableInt(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f57169g = new ObservableInt(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableFloat f57172j = new ObservableFloat(1.15f);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableFloat f57173k = new ObservableFloat(1.0f);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableFloat f57174l = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    public final Handler q = new Handler(Looper.getMainLooper());

    public e(int i2, int i3) {
        this.f57166d = i2;
        this.f57167e = i3;
        this.f57170h = new ObservableInt(i3);
        this.f57171i = new ObservableInt(i3);
    }

    public final void R3(float f2) {
        this.f57174l.f(f2);
        this.f57172j.f(((-0.25f) * f2) + 1.15f);
        this.f57173k.f((0.14999998f * f2) + 1.0f);
    }

    public final void S3() {
        in.swiggy.android.imOverlay.ui.b bVar = this.p;
        if (bVar != null) {
            this.q.removeCallbacks(bVar);
        }
        this.p = null;
    }

    public final void T3(float f2) {
        float fC = r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 100.0f);
        this.f57168f.f((int) fC);
        this.f57169g.f((int) (fC * 10.0f));
    }

    public final void U3(Function0 function0) {
        if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
        } else {
            this.q.post(new androidx.compose.foundation.text.contextmenu.internal.c(7, function0));
        }
    }

    public final void V3(int i2) {
        ValueAnimator valueAnimator = this.f57175m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int iD = r.d(i2, 0, 84);
        long j2 = (long) (((85 - iD) / 85.0f) * 12000.0f);
        if (j2 < 300) {
            j2 = 300;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(iD, 85.0f);
        valueAnimatorOfFloat.setDuration(j2);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new c(this, 0));
        valueAnimatorOfFloat.start();
        this.f57175m = valueAnimatorOfFloat;
    }

    public final void W3() {
        ObservableInt observableInt = this.f57170h;
        int i2 = this.f57166d;
        observableInt.f(i2);
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ValueAnimator valueAnimator2 = this.n;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i2), Integer.valueOf(this.f57167e));
            valueAnimatorOfObject.setDuration(900L);
            valueAnimatorOfObject.setRepeatMode(2);
            valueAnimatorOfObject.setRepeatCount(-1);
            valueAnimatorOfObject.setInterpolator(new LinearInterpolator());
            valueAnimatorOfObject.addUpdateListener(new c(this, 1));
            valueAnimatorOfObject.start();
            this.n = valueAnimatorOfObject;
        }
    }

    public final void X3(boolean z) {
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.o = null;
        ValueAnimator valueAnimator2 = this.f57175m;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.f57175m = null;
        this.r = false;
        if (z) {
            return;
        }
        ValueAnimator valueAnimator3 = this.n;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.n = null;
        ObservableInt observableInt = this.f57170h;
        int i2 = this.f57167e;
        observableInt.f(i2);
        this.f57171i.f(i2);
    }
}
