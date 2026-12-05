package androidx.compose.animation;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f2701a;

    static {
        float f2;
        float fA;
        float f3;
        float f4;
        float f5;
        float f6;
        float fA2;
        float f7;
        float f8;
        float f9;
        float[] fArr = new float[101];
        f2701a = fArr;
        float[] fArr2 = new float[101];
        float f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        int i2 = 0;
        float f11 = 0.0f;
        while (true) {
            float f12 = 1.0f;
            if (i2 >= 100) {
                fArr2[100] = 1.0f;
                fArr[100] = 1.0f;
                return;
            }
            float f13 = i2 / 100.0f;
            float f14 = 1.0f;
            while (true) {
                f2 = 2.0f;
                fA = androidx.camera.camera2.internal.l.a(f14, f10, 2.0f, f10);
                f3 = f12 - fA;
                f4 = fA * 3.0f * f3;
                f5 = fA * fA * fA;
                float f15 = (((fA * 0.35000002f) + (f3 * 0.175f)) * f4) + f5;
                f6 = f12;
                if (Math.abs(f15 - f13) < 1.0E-5d) {
                    break;
                }
                if (f15 > f13) {
                    f14 = fA;
                } else {
                    f10 = fA;
                }
                f12 = f6;
            }
            float f16 = 0.5f;
            fArr[i2] = (((f3 * 0.5f) + fA) * f4) + f5;
            float f17 = f6;
            while (true) {
                fA2 = androidx.camera.camera2.internal.l.a(f17, f11, f2, f11);
                f7 = f6 - fA2;
                f8 = fA2 * 3.0f * f7;
                f9 = fA2 * fA2 * fA2;
                float f18 = (((f7 * f16) + fA2) * f8) + f9;
                if (Math.abs(f18 - f13) >= 1.0E-5d) {
                    if (f18 > f13) {
                        f17 = fA2;
                    } else {
                        f11 = fA2;
                    }
                    f16 = 0.5f;
                    f2 = 2.0f;
                }
            }
            fArr2[i2] = (((fA2 * 0.35000002f) + (f7 * 0.175f)) * f8) + f9;
            i2++;
        }
    }

    public static double a(float f2, float f3) {
        return Math.log(((double) (Math.abs(f2) * 0.35f)) / ((double) f3));
    }

    public static c b(float f2) {
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float f4 = 1.0f;
        float fC = kotlin.ranges.r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        int i2 = (int) (100.0f * fC);
        if (i2 < 100) {
            float f5 = i2 / 100.0f;
            int i3 = i2 + 1;
            float[] fArr = f2701a;
            float f6 = fArr[i2];
            float f7 = (fArr[i3] - f6) / ((i3 / 100.0f) - f5);
            float fA = androidx.appcompat.widget.a1.a(fC, f5, f7, f6);
            f3 = f7;
            f4 = fA;
        }
        return new c(f4, f3);
    }
}
