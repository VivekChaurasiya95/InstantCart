package in.swiggy.dls.componentkit.combinedinventory.paymodal.ui;

import android.animation.TimeInterpolator;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements TimeInterpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        int i2 = PayModalOfferWidget.f80285e;
        if (f2 < 0.7f) {
            return f2 * f2 * 1.43f;
        }
        float f3 = 1.0f - f2;
        return 1.0f - (((f3 * f3) * f3) * 4.33f);
    }
}
