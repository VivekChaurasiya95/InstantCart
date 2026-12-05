package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import android.animation.TimeInterpolator;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements TimeInterpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        float f3 = 1.0f - f2;
        return 1.0f - (f3 * f3);
    }
}
