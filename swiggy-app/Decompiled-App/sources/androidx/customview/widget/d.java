package androidx.customview.widget;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10089a;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        switch (this.f10089a) {
            case 0:
            case 1:
                float f3 = f2 - 1.0f;
                return (f3 * f3 * f3 * f3 * f3) + 1.0f;
            default:
                return (float) ((Math.cos(20.0d * ((double) f2)) * Math.pow(2.718281828459045d, ((double) (-f2)) / 0.2d) * (-1.0d)) + 1.0d);
        }
    }
}
