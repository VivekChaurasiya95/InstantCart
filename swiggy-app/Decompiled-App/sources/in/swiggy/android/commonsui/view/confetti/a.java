package in.swiggy.android.commonsui.view.confetti;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.VelocityTracker;
import android.view.animation.Interpolator;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public boolean A;
    public boolean B;
    public VelocityTracker C;
    public float D;
    public float E;
    public float F;
    public float G;
    public final Bitmap H;
    public final float I;
    public final float J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f32757a = new Matrix();
    public final Paint b = new Paint(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f32758c = new float[2];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rect f32759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f32760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f32761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f32762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f32763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f32764i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f32765j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f32766k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Long f32767l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Long f32768m;
    public float n;
    public float o;
    public float p;
    public Float q;
    public Long r;
    public long s;
    public Interpolator t;
    public float u;
    public float v;
    public float w;
    public float x;
    public int y;
    public boolean z;

    public a(Bitmap bitmap) {
        this.H = bitmap;
        this.I = bitmap.getWidth() / 2.0f;
        this.J = bitmap.getHeight() / 2.0f;
    }

    public static long a(float f2, float f3, float f4, Long l2, int i2, int i3) {
        if (f4 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            if (l2 != null) {
                throw null;
            }
            if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i2 = i3;
            }
            if (f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return Long.MAX_VALUE;
            }
            double d2 = (i2 - f2) / f3;
            if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return (long) d2;
            }
            return Long.MAX_VALUE;
        }
        if (f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            i2 = i3;
        }
        if (l2 != null && l2.longValue() >= 0) {
            throw null;
        }
        float f5 = 2.0f * f4;
        double dSqrt = Math.sqrt((f3 * f3) + ((i2 * f5) - (f5 * f2)));
        double d3 = f3;
        double d4 = f4;
        double d5 = ((-dSqrt) - d3) / d4;
        if (d5 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return (long) d5;
        }
        double d6 = (dSqrt - d3) / d4;
        if (d6 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return (long) d6;
        }
        return Long.MAX_VALUE;
    }

    public static void b(float[] fArr, long j2, float f2, float f3, float f4, Long l2, Float f5) {
        float f6 = j2;
        fArr[1] = (f4 * f6) + f3;
        if (l2 == null || j2 < l2.longValue()) {
            fArr[0] = (f4 * 0.5f * f6 * f6) + (f3 * f6) + f2;
        } else {
            fArr[0] = (f5.floatValue() * (j2 - l2.longValue())) + (f4 * 0.5f * l2.longValue() * l2.longValue()) + (f3 * l2.longValue()) + f2;
        }
    }

    public final void c(Canvas canvas, float f2, float f3, float f4) {
        canvas.save();
        canvas.clipRect(this.f32759d);
        Matrix matrix = this.f32757a;
        matrix.reset();
        int i2 = this.y;
        Paint paint = this.b;
        paint.setAlpha(i2);
        matrix.preTranslate(f2, f3);
        matrix.preRotate(f4, this.I, this.J);
        canvas.drawBitmap(this.H, matrix, paint);
        canvas.restore();
    }

    public final void d(Rect rect) {
        this.f32759d = rect;
        Long lValueOf = null;
        this.f32767l = null;
        this.f32768m = null;
        Float f2 = this.q;
        float f3 = this.o;
        float f4 = this.p;
        if (f2 != null) {
            if (f4 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                long jFloatValue = (long) ((f2.floatValue() - f3) / f4);
                if (jFloatValue <= 0) {
                    jFloatValue = 0;
                }
                lValueOf = Long.valueOf(jFloatValue);
            } else if (f2.floatValue() < f3) {
                lValueOf = 0L;
            }
        }
        this.r = lValueOf;
        long j2 = this.s;
        this.u = j2 >= 0 ? j2 : 9.223372E18f;
        float f5 = this.f32761f;
        float f6 = this.f32763h;
        float f7 = this.f32765j;
        Long l2 = this.f32767l;
        int i2 = rect.left;
        Bitmap bitmap = this.H;
        this.u = Math.min(a(f5, f6, f7, l2, i2 - bitmap.getWidth(), rect.right), this.u);
        this.u = Math.min(a(this.f32762g, this.f32764i, this.f32766k, this.f32768m, rect.top - bitmap.getHeight(), rect.bottom), this.u);
        this.b.setAlpha(this.y);
    }
}
