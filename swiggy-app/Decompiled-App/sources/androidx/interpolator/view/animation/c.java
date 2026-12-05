package androidx.interpolator.view.animation;

import android.view.animation.Interpolator;
import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f10838a;
    public final float b;

    public c(float[] fArr) {
        this.f10838a = fArr;
        this.b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        if (f2 >= 1.0f) {
            return 1.0f;
        }
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float[] fArr = this.f10838a;
        int iMin = Math.min((int) ((fArr.length - 1) * f2), fArr.length - 2);
        float f3 = this.b;
        float f4 = (f2 - (iMin * f3)) / f3;
        float f5 = fArr[iMin];
        return a1.a(fArr[iMin + 1], f5, f4, f5);
    }
}
