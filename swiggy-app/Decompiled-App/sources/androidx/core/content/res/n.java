package androidx.core.content.res;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final n f9738k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9739a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f9744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f9745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f9746i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f9747j;

    static {
        float fD = (float) ((((double) b.d()) * 63.66197723675813d) / 100.0d);
        float[] fArr = b.f9717c;
        float f2 = fArr[0];
        float[][] fArr2 = b.f9716a;
        float[] fArr3 = fArr2[0];
        float f3 = fArr3[0] * f2;
        float f4 = fArr[1];
        float f5 = (fArr3[1] * f4) + f3;
        float f6 = fArr[2];
        float f7 = (fArr3[2] * f6) + f5;
        float[] fArr4 = fArr2[1];
        float f8 = (fArr4[2] * f6) + (fArr4[1] * f4) + (fArr4[0] * f2);
        float[] fArr5 = fArr2[2];
        float f9 = (f6 * fArr5[2]) + (f4 * fArr5[1]) + (f2 * fArr5[0]);
        float fExp = (1.0f - (((float) Math.exp(((-fD) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d2 = fExp;
        if (d2 > 1.0d) {
            fExp = 1.0f;
        } else if (d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            fExp = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float[] fArr6 = {(((100.0f / f7) * fExp) + 1.0f) - fExp, (((100.0f / f8) * fExp) + 1.0f) - fExp, (((100.0f / f9) * fExp) + 1.0f) - fExp};
        float f10 = 1.0f / ((5.0f * fD) + 1.0f);
        float f11 = f10 * f10 * f10 * f10;
        float f12 = 1.0f - f11;
        float fCbrt = (0.1f * f12 * f12 * ((float) Math.cbrt(((double) fD) * 5.0d))) + (f11 * fD);
        float fD2 = b.d() / fArr[1];
        double d3 = fD2;
        float fSqrt = ((float) Math.sqrt(d3)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d3, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f7)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f8)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f9)) / 100.0d, 0.42d)};
        float f13 = fArr7[0];
        float f14 = (f13 * 400.0f) / (f13 + 27.13f);
        float f15 = fArr7[1];
        float f16 = (f15 * 400.0f) / (f15 + 27.13f);
        float f17 = fArr7[2];
        float[] fArr8 = {f14, f16, (400.0f * f17) / (f17 + 27.13f)};
        f9738k = new n(fD2, ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * fPow, fPow, fPow, 0.69f, 1.0f, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public n(float f2, float f3, float f4, float f5, float f6, float f7, float[] fArr, float f8, float f9, float f10) {
        this.f9743f = f2;
        this.f9739a = f3;
        this.b = f4;
        this.f9740c = f5;
        this.f9741d = f6;
        this.f9742e = f7;
        this.f9744g = fArr;
        this.f9745h = f8;
        this.f9746i = f9;
        this.f9747j = f10;
    }
}
