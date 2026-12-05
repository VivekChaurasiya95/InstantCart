package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.i0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f7054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[] f7055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float[] f7056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float[] f7057g;

    static {
        float[] fArrI = com.facebook.appevents.f.I(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, com.facebook.appevents.f.f(a.b.f7027a, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f7054d = fArrI;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f7055e = fArr;
        f7056f = com.facebook.appevents.f.G(fArrI);
        f7057g = com.facebook.appevents.f.G(fArr);
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final float a(int i2) {
        return i2 == 0 ? 1.0f : 0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final float b(int i2) {
        if (i2 == 0) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        return -0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final long d(float f2, float f3, float f4) {
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f3 < -0.5f) {
            f3 = -0.5f;
        }
        if (f3 > 0.5f) {
            f3 = 0.5f;
        }
        if (f4 < -0.5f) {
            f4 = -0.5f;
        }
        float f5 = f4 <= 0.5f ? f4 : 0.5f;
        float[] fArr = f7057g;
        float f6 = (fArr[6] * f5) + (fArr[3] * f3) + (fArr[0] * f2);
        float f7 = (fArr[7] * f5) + (fArr[4] * f3) + (fArr[1] * f2);
        float f8 = (fArr[8] * f5) + (fArr[5] * f3) + (fArr[2] * f2);
        float f9 = f6 * f6 * f6;
        float f10 = f7 * f7 * f7;
        float f11 = f8 * f8 * f8;
        float[] fArr2 = f7056f;
        return (((long) Float.floatToRawIntBits((fArr2[6] * f11) + ((fArr2[3] * f10) + (fArr2[0] * f9)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((fArr2[7] * f11) + (fArr2[4] * f10) + (fArr2[1] * f9))));
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final float e(float f2, float f3, float f4) {
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f3 < -0.5f) {
            f3 = -0.5f;
        }
        if (f3 > 0.5f) {
            f3 = 0.5f;
        }
        if (f4 < -0.5f) {
            f4 = -0.5f;
        }
        float f5 = f4 <= 0.5f ? f4 : 0.5f;
        float[] fArr = f7057g;
        float f6 = (fArr[6] * f5) + (fArr[3] * f3) + (fArr[0] * f2);
        float f7 = (fArr[7] * f5) + (fArr[4] * f3) + (fArr[1] * f2);
        float f8 = (fArr[8] * f5) + (fArr[5] * f3) + (fArr[2] * f2);
        float f9 = f6 * f6 * f6;
        float f10 = f7 * f7 * f7;
        float f11 = f8 * f8 * f8;
        float[] fArr2 = f7056f;
        return (fArr2[8] * f11) + (fArr2[5] * f10) + (fArr2[2] * f9);
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final long f(float f2, float f3, float f4, float f5, b bVar) {
        float[] fArr = f7054d;
        float f6 = (fArr[6] * f4) + (fArr[3] * f3) + (fArr[0] * f2);
        float f7 = (fArr[7] * f4) + (fArr[4] * f3) + (fArr[1] * f2);
        float f8 = (fArr[8] * f4) + (fArr[5] * f3) + (fArr[2] * f2);
        float fX = in.swiggy.android.widget.list.expandable.cta.di.a.x(f6);
        float fX2 = in.swiggy.android.widget.list.expandable.cta.di.a.x(f7);
        float fX3 = in.swiggy.android.widget.list.expandable.cta.di.a.x(f8);
        float[] fArr2 = f7055e;
        return i0.a((fArr2[6] * fX3) + (fArr2[3] * fX2) + (fArr2[0] * fX), (fArr2[7] * fX3) + (fArr2[4] * fX2) + (fArr2[1] * fX), (fArr2[8] * fX3) + (fArr2[5] * fX2) + (fArr2[2] * fX), f5, bVar);
    }
}
