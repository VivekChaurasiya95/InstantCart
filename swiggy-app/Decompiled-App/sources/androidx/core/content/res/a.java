package androidx.core.content.res;

import android.graphics.Color;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9711a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9715f;

    public /* synthetic */ a(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.f9711a = f2;
        this.b = f3;
        this.f9712c = f4;
        this.f9713d = f5;
        this.f9714e = f6;
        this.f9715f = f7;
    }

    public static a a(int i2) {
        n nVar = n.f9738k;
        float fC = b.c(Color.red(i2));
        float fC2 = b.c(Color.green(i2));
        float fC3 = b.c(Color.blue(i2));
        float[][] fArr = b.f9718d;
        float[] fArr2 = fArr[0];
        float f2 = (fArr2[2] * fC3) + (fArr2[1] * fC2) + (fArr2[0] * fC);
        float[] fArr3 = fArr[1];
        float f3 = (fArr3[2] * fC3) + (fArr3[1] * fC2) + (fArr3[0] * fC);
        float[] fArr4 = fArr[2];
        float f4 = (fC3 * fArr4[2]) + (fC2 * fArr4[1]) + (fC * fArr4[0]);
        float[][] fArr5 = b.f9716a;
        float[] fArr6 = fArr5[0];
        float f5 = (fArr6[2] * f4) + (fArr6[1] * f3) + (fArr6[0] * f2);
        float[] fArr7 = fArr5[1];
        float f6 = (fArr7[2] * f4) + (fArr7[1] * f3) + (fArr7[0] * f2);
        float[] fArr8 = fArr5[2];
        float f7 = (f4 * fArr8[2]) + (f3 * fArr8[1]) + (f2 * fArr8[0]);
        float[] fArr9 = nVar.f9744g;
        float f8 = nVar.f9746i;
        float f9 = nVar.f9741d;
        float f10 = nVar.f9739a;
        float f11 = fArr9[0] * f5;
        float f12 = fArr9[1] * f6;
        float f13 = fArr9[2] * f7;
        float f14 = nVar.f9745h;
        float fPow = (float) Math.pow(((double) (Math.abs(f11) * f14)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f12) * f14)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f13) * f14)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f11) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f12) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f13) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d2 = fSignum3;
        float f15 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d2)) / 11.0f;
        float f16 = ((float) (((double) (fSignum + fSignum2)) - (d2 * 2.0d))) / 9.0f;
        float f17 = fSignum2 * 20.0f;
        float f18 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f17)) / 20.0f;
        float f19 = (((fSignum * 40.0f) + f17) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f16, f15)) * 180.0f) / 3.1415927f;
        if (fAtan2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f20 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f19 * nVar.b) / f10, nVar.f9747j * f9)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f21 = f10 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, nVar.f9743f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * nVar.f9742e) * nVar.f9740c) * ((float) Math.sqrt((f16 * f16) + (f15 * f15)))) / (f18 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        Math.sqrt((fPow5 * f9) / f21);
        float f22 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f8 * fSqrt * 0.0228f) + 1.0f)) * 43.85965f;
        double d3 = f20;
        return new a(fAtan2, fSqrt, fPow4, f22, fLog * ((float) Math.cos(d3)), fLog * ((float) Math.sin(d3)));
    }

    public static a b(float f2, float f3, float f4) {
        n nVar = n.f9738k;
        float f5 = nVar.f9741d;
        double d2 = ((double) f2) / 100.0d;
        Math.sqrt(d2);
        float f6 = nVar.f9739a + 4.0f;
        float f7 = nVar.f9746i * f3;
        Math.sqrt(((f3 / ((float) Math.sqrt(d2))) * nVar.f9741d) / f6);
        float f8 = (1.7f * f2) / ((0.007f * f2) + 1.0f);
        float fLog = ((float) Math.log((((double) f7) * 0.0228d) + 1.0d)) * 43.85965f;
        double d3 = (3.1415927f * f4) / 180.0f;
        return new a(f4, f3, f2, f8, fLog * ((float) Math.cos(d3)), fLog * ((float) Math.sin(d3)));
    }

    public static int e(float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        n nVar = n.f9738k;
        float f8 = f3;
        if (f8 < 1.0d || Math.round(f4) <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || Math.round(f4) >= 100.0d) {
            return b.b(f4);
        }
        float f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fMin = f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : Math.min(360.0f, f2);
        float fA = f8;
        float f10 = 0.0f;
        a aVar = null;
        boolean z = true;
        while (Math.abs(f10 - f8) >= 0.4f) {
            float f11 = 1000.0f;
            float f12 = f9;
            float f13 = 1000.0f;
            float f14 = 100.0f;
            a aVar2 = null;
            while (true) {
                f5 = f9;
                if (Math.abs(f12 - f14) <= 0.01f) {
                    f6 = fMin;
                    f7 = fA;
                    break;
                }
                float fA2 = androidx.camera.camera2.internal.l.a(f14, f12, 2.0f, f12);
                int iF = b(fA2, fA, fMin).f(n.f9738k);
                float fC = b.c(Color.red(iF));
                float fC2 = b.c(Color.green(iF));
                float fC3 = b.c(Color.blue(iF));
                float[] fArr = b.f9718d[1];
                float f15 = ((fC3 * fArr[2]) + ((fC2 * fArr[1]) + (fC * fArr[0]))) / 100.0f;
                float fCbrt = f15 <= 0.008856452f ? f15 * 903.2963f : (((float) Math.cbrt(f15)) * 116.0f) - 16.0f;
                float fAbs = Math.abs(f4 - fCbrt);
                if (fAbs < 0.2f) {
                    a aVarA = a(iF);
                    a aVarB = b(aVarA.f9712c, aVarA.b, fMin);
                    f6 = fMin;
                    float f16 = aVarA.f9713d - aVarB.f9713d;
                    float f17 = aVarA.f9714e - aVarB.f9714e;
                    float f18 = aVarA.f9715f - aVarB.f9715f;
                    double dSqrt = Math.sqrt((f18 * f18) + (f17 * f17) + (f16 * f16));
                    f7 = fA;
                    float fPow = (float) (Math.pow(dSqrt, 0.63d) * 1.41d);
                    if (fPow <= 1.0f) {
                        f13 = fPow;
                        f11 = fAbs;
                        aVar2 = aVarA;
                    }
                } else {
                    f6 = fMin;
                    f7 = fA;
                }
                if (f11 == f5 && f13 == f5) {
                    break;
                }
                if (fCbrt < f4) {
                    f12 = fA2;
                } else {
                    f14 = fA2;
                }
                fA = f7;
                f9 = f5;
                fMin = f6;
            }
            if (!z) {
                if (aVar2 == null) {
                    f8 = f7;
                } else {
                    f10 = f7;
                    aVar = aVar2;
                }
                fA = androidx.camera.camera2.internal.l.a(f8, f10, 2.0f, f10);
            } else {
                if (aVar2 != null) {
                    return aVar2.f(nVar);
                }
                fA = androidx.camera.camera2.internal.l.a(f8, f10, 2.0f, f10);
                z = false;
            }
            f9 = f5;
            fMin = f6;
        }
        return aVar == null ? b.b(f4) : aVar.f(nVar);
    }

    public float c() {
        return this.b;
    }

    public float d() {
        return this.f9711a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public int f(n nVar) {
        float fSqrt;
        float f2 = this.b;
        double d2 = f2;
        float f3 = this.f9712c;
        if (d2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            double d3 = f3;
            if (d3 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                fSqrt = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                fSqrt = f2 / ((float) Math.sqrt(d3 / 100.0d));
            }
        } else {
            fSqrt = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float f4 = nVar.f9743f;
        float f5 = nVar.f9745h;
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, f4), 0.73d), 1.1111111111111112d);
        double d4 = (this.f9711a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d4) + 3.8d)) * 0.25f;
        float fPow2 = nVar.f9739a * ((float) Math.pow(((double) f3) / 100.0d, (1.0d / ((double) nVar.f9741d)) / ((double) nVar.f9747j)));
        float f6 = fCos * 3846.1538f * nVar.f9742e * nVar.f9740c;
        float f7 = fPow2 / nVar.b;
        float fSin = (float) Math.sin(d4);
        float fCos2 = (float) Math.cos(d4);
        float f8 = (((0.305f + f7) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f6 * 23.0f)));
        float f9 = fCos2 * f8;
        float f10 = f8 * fSin;
        float f11 = f7 * 460.0f;
        float f12 = ((288.0f * f10) + ((451.0f * f9) + f11)) / 1403.0f;
        float f13 = ((f11 - (891.0f * f9)) - (261.0f * f10)) / 1403.0f;
        float f14 = ((f11 - (f9 * 220.0f)) - (f10 * 6300.0f)) / 1403.0f;
        float f15 = 100.0f / f5;
        float fSignum = Math.signum(f12) * f15 * ((float) Math.pow((float) Math.max(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, (((double) Math.abs(f12)) * 27.13d) / (400.0d - ((double) Math.abs(f12)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f13) * f15 * ((float) Math.pow((float) Math.max(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, (((double) Math.abs(f13)) * 27.13d) / (400.0d - ((double) Math.abs(f13)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f14) * f15 * ((float) Math.pow((float) Math.max(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, (((double) Math.abs(f14)) * 27.13d) / (400.0d - ((double) Math.abs(f14)))), 2.380952380952381d));
        float[] fArr = nVar.f9744g;
        float f16 = fSignum / fArr[0];
        float f17 = fSignum2 / fArr[1];
        float f18 = fSignum3 / fArr[2];
        float[][] fArr2 = b.b;
        float[] fArr3 = fArr2[0];
        float f19 = (fArr3[2] * f18) + (fArr3[1] * f17) + (fArr3[0] * f16);
        float[] fArr4 = fArr2[1];
        float f20 = (fArr4[2] * f18) + (fArr4[1] * f17) + (fArr4[0] * f16);
        float[] fArr5 = fArr2[2];
        return androidx.core.graphics.b.a(f19, f20, (f18 * fArr5[2]) + (f17 * fArr5[1]) + (f16 * fArr5[0]));
    }
}
