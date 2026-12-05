package in.swiggy.dls.componentkit.snackbar.helpers;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointF f82062a;
    public final PointF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f82063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f82064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PointF f82065e;

    public a(PointF pointF, PointF pointF2) {
        this.f82063c = new PointF();
        this.f82064d = new PointF();
        this.f82065e = new PointF();
        float f2 = pointF.x;
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f2 > 1.0f) {
            com.google.gson.internal.c.t("startX value must be in the range [0, 1]");
            throw null;
        }
        float f3 = pointF2.x;
        if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f3 > 1.0f) {
            com.google.gson.internal.c.t("endX value must be in the range [0, 1]");
            throw null;
        }
        this.f82062a = pointF;
        this.b = pointF2;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3;
        PointF pointF4;
        PointF pointF5;
        int i2 = 1;
        float f3 = f2;
        while (true) {
            pointF = this.b;
            pointF2 = this.f82062a;
            pointF3 = this.f82063c;
            pointF4 = this.f82064d;
            pointF5 = this.f82065e;
            if (i2 >= 14) {
                break;
            }
            float f4 = pointF2.x * 3.0f;
            pointF5.x = f4;
            float f5 = ((pointF.x - pointF2.x) * 3.0f) - f4;
            pointF4.x = f5;
            float f6 = (1.0f - pointF5.x) - f5;
            pointF3.x = f6;
            float f7 = (((((f6 * f3) + pointF4.x) * f3) + pointF5.x) * f3) - f2;
            if (Math.abs(f7) < 0.001d) {
                break;
            }
            f3 -= f7 / (((((3.0f * pointF3.x) * f3) + (2.0f * pointF4.x)) * f3) + pointF5.x);
            i2++;
        }
        float f8 = pointF2.y * 3.0f;
        pointF5.y = f8;
        float f9 = ((pointF.y - pointF2.y) * 3.0f) - f8;
        pointF4.y = f9;
        float f10 = (1.0f - pointF5.y) - f9;
        pointF3.y = f10;
        return ((((f10 * f3) + pointF4.y) * f3) + pointF5.y) * f3;
    }

    public a(float f2, float f3, float f4, float f5) {
        this(new PointF(f2, f3), new PointF(f4, f5));
    }

    public a(double d2, double d3, double d4) {
        this((float) d2, (float) d3, (float) d4, 1.0f);
    }
}
