package in.swiggy.android.commonsui.utils;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32600a;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        switch (this.f32600a) {
            case 0:
                float f3 = f2 - 1.0f;
                return (f3 * f3 * f3) + 1.0f;
            case 1:
                if (f2 >= 0.5f) {
                    return 1.0f - ((f2 - 0.5f) * 10.0f);
                }
                return 1.0f;
            default:
                return (float) Math.sin((((double) f2) * 3.141592653589793d) / 2.0d);
        }
    }
}
