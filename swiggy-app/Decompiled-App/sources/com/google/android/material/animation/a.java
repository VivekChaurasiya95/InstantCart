package com.google.android.material.animation;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f21828a = new LinearInterpolator();
    public static final androidx.interpolator.view.animation.b b = new androidx.interpolator.view.animation.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.interpolator.view.animation.a f21829c = new androidx.interpolator.view.animation.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.interpolator.view.animation.a f21830d = new androidx.interpolator.view.animation.a(androidx.interpolator.view.animation.a.f10836d);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DecelerateInterpolator f21831e = new DecelerateInterpolator();

    public static float a(float f2, float f3, float f4, float f5, float f6) {
        if (f6 < f4) {
            return f2;
        }
        return f6 > f5 ? f3 : a1.a(f3, f2, (f6 - f4) / (f5 - f4), f2);
    }
}
