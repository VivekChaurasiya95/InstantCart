package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.i0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes.dex */
public final class o extends b {
    public static final androidx.compose.ui.graphics.a r = new androidx.compose.ui.graphics.a(21);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f7061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f7064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f7065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f7066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f7067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f7068k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f7069l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f7070m;
    public final h n;
    public final Function1 o;
    public final l p;
    public final boolean q;

    /* JADX WARN: Code duplicated, block: B:42:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:45:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:47:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:53:0x0212  */
    /* JADX WARN: Code duplicated, block: B:56:0x021b  */
    /* JADX WARN: Code duplicated, block: B:63:0x022f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0247  */
    /* JADX WARN: Code duplicated, block: B:68:0x0261  */
    /* JADX WARN: Code duplicated, block: B:77:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0263 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0261 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public o(String str, float[] fArr, q qVar, float[] fArr2, h hVar, h hVar2, float f2, float f3, p pVar, int i2) {
        int i3;
        float f4;
        float f5;
        boolean z;
        float[] fArr3;
        o oVar;
        double d2;
        int i4;
        super(i2, str, 12884901888L);
        this.f7061d = qVar;
        this.f7062e = f2;
        this.f7063f = f3;
        this.f7064g = pVar;
        this.f7068k = hVar;
        this.f7069l = new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$oetf$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                double dDoubleValue = ((Number) obj).doubleValue();
                o oVar2 = this.b;
                return Double.valueOf(r.b(oVar2.f7068k.a(dDoubleValue), oVar2.f7062e, oVar2.f7063f));
            }
        };
        this.f7070m = new l(this, 0);
        this.n = hVar2;
        this.o = new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$eotf$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                double dDoubleValue = ((Number) obj).doubleValue();
                o oVar2 = this.b;
                return Double.valueOf(oVar2.n.a(r.b(dDoubleValue, oVar2.f7062e, oVar2.f7063f)));
            }
        };
        this.p = new l(this, 1);
        if (fArr.length != 6 && fArr.length != 9) {
            com.google.gson.internal.c.t("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
            throw null;
        }
        if (f2 >= f3) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.n("Invalid range: min=", f2, ", max=", f3, "; min must be strictly < max"));
            throw null;
        }
        float[] fArr4 = new float[6];
        if (fArr.length == 9) {
            float f6 = fArr[0];
            float f7 = fArr[1];
            float f8 = f6 + f7 + fArr[2];
            fArr4[0] = f6 / f8;
            fArr4[1] = f7 / f8;
            float f9 = fArr[3];
            float f10 = fArr[4];
            float f11 = f9 + f10 + fArr[5];
            fArr4[2] = f9 / f11;
            fArr4[3] = f10 / f11;
            float f12 = fArr[6];
            float f13 = fArr[7];
            float f14 = f12 + f13 + fArr[8];
            fArr4[4] = f12 / f14;
            fArr4[5] = f13 / f14;
        } else {
            System.arraycopy(fArr, 0, fArr4, 0, 6);
        }
        this.f7065h = fArr4;
        if (fArr2 == null) {
            float f15 = fArr4[0];
            float f16 = fArr4[1];
            float f17 = fArr4[2];
            float f18 = fArr4[3];
            float f19 = fArr4[4];
            float f20 = fArr4[5];
            f4 = 1.0f;
            float f21 = qVar.f7077a;
            i3 = 0;
            float f22 = qVar.b;
            float f23 = 1.0f - f15;
            float f24 = f23 / f16;
            float f25 = 1.0f - f17;
            float f26 = 1.0f - f19;
            float f27 = (1.0f - f21) / f22;
            float f28 = f15 / f16;
            float f29 = (f17 / f18) - f28;
            float f30 = (f21 / f22) - f28;
            float f31 = (f25 / f18) - f24;
            float f32 = (f19 / f20) - f28;
            float f33 = (((f27 - f24) * f29) - (f30 * f31)) / ((((f26 / f20) - f24) * f29) - (f31 * f32));
            float f34 = (f30 - (f32 * f33)) / f29;
            float f35 = (1.0f - f34) - f33;
            float f36 = f35 / f16;
            float f37 = f34 / f18;
            float f38 = f33 / f20;
            this.f7066i = new float[]{f15 * f36, f35, (f23 - f16) * f36, f17 * f37, f34, (f25 - f18) * f37, f19 * f38, f33, (f26 - f20) * f38};
        } else {
            i3 = 0;
            f4 = 1.0f;
            if (fArr2.length != 9) {
                com.google.gson.internal.c.h(fArr2.length, "Transform must have 9 entries! Has ");
                throw null;
            }
            this.f7066i = fArr2;
        }
        this.f7067j = com.facebook.appevents.f.G(this.f7066i);
        float fJ = com.facebook.appevents.j.j(fArr4);
        float[] fArr5 = c.f7030a;
        if (fJ / com.facebook.appevents.j.j(c.b) > 0.9f) {
            float[] fArr6 = c.f7030a;
            float f39 = fArr4[i3];
            float f40 = fArr6[i3];
            float f41 = fArr4[1];
            float f42 = fArr6[1];
            float f43 = fArr4[2];
            float f44 = fArr6[2];
            float f45 = fArr4[3];
            float f46 = fArr6[3];
            float f47 = fArr4[4];
            float f48 = fArr6[4];
            float f49 = fArr4[5];
            float f50 = fArr6[5];
            f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float[] fArr7 = new float[6];
            fArr7[i3] = f39 - f40;
            fArr7[1] = f41 - f42;
            fArr7[2] = f43 - f44;
            fArr7[3] = f45 - f46;
            fArr7[4] = f47 - f48;
            fArr7[5] = f49 - f50;
            float f51 = fArr7[i3];
            float f52 = fArr7[1];
            if (((f42 - f50) * f51) - ((f40 - f48) * f52) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && ((f40 - f44) * f52) - ((f42 - f46) * f51) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                float f53 = fArr7[2];
                float f54 = fArr7[3];
                if (((f46 - f42) * f53) - ((f44 - f40) * f54) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && ((f44 - f48) * f54) - ((f46 - f50) * f53) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float f55 = fArr7[4];
                    float f56 = fArr7[5];
                    if (((f50 - f46) * f55) - ((f48 - f44) * f56) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || ((f48 - f40) * f56) - ((f50 - f42) * f55) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    }
                }
            }
            if (i2 != 0) {
                fArr3 = c.f7030a;
                if (fArr4 == fArr3) {
                    i4 = i3;
                    while (true) {
                        if (i4 < 6) {
                            if (Float.compare(fArr4[i4], fArr3[i4]) != 0 || Math.abs(fArr4[i4] - fArr3[i4]) <= 0.001f) {
                                i4++;
                            }
                        } else if (com.facebook.appevents.f.g(qVar, i.f7051d)) {
                            float[] fArr8 = c.f7030a;
                            oVar = c.f7033e;
                            d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                            while (true) {
                                if (d2 <= 1.0d) {
                                    z = 1;
                                } else if (Math.abs(hVar.a(d2) - oVar.f7068k.a(d2)) > 0.001d) {
                                }
                                d2 += 0.00392156862745098d;
                            }
                        }
                    }
                } else if (com.facebook.appevents.f.g(qVar, i.f7051d) && f2 == f5 && f3 == f4) {
                    float[] fArr9 = c.f7030a;
                    oVar = c.f7033e;
                    d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    while (true) {
                        if (d2 <= 1.0d) {
                            z = 1;
                        } else if (Math.abs(hVar.a(d2) - oVar.f7068k.a(d2)) > 0.001d && Math.abs(hVar2.a(d2) - oVar.n.a(d2)) <= 0.001d) {
                            d2 += 0.00392156862745098d;
                        }
                    }
                }
                z = i3;
            } else {
                z = 1;
            }
            this.q = z;
        }
        f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        int i5 = (f2 > f5 ? 1 : (f2 == f5 ? 0 : -1));
        if (i2 != 0) {
            fArr3 = c.f7030a;
            if (fArr4 == fArr3) {
                i4 = i3;
                while (true) {
                    if (i4 < 6) {
                        if (Float.compare(fArr4[i4], fArr3[i4]) != 0) {
                        }
                        i4++;
                    } else if (com.facebook.appevents.f.g(qVar, i.f7051d)) {
                        float[] fArr10 = c.f7030a;
                        oVar = c.f7033e;
                        d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        while (true) {
                            if (d2 <= 1.0d) {
                                z = 1;
                            } else if (Math.abs(hVar.a(d2) - oVar.f7068k.a(d2)) > 0.001d) {
                            }
                            d2 += 0.00392156862745098d;
                        }
                    }
                }
            } else if (com.facebook.appevents.f.g(qVar, i.f7051d)) {
                float[] fArr11 = c.f7030a;
                oVar = c.f7033e;
                d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                while (true) {
                    if (d2 <= 1.0d) {
                        z = 1;
                    } else if (Math.abs(hVar.a(d2) - oVar.f7068k.a(d2)) > 0.001d) {
                    }
                    d2 += 0.00392156862745098d;
                }
            }
            z = i3;
        } else {
            z = 1;
        }
        this.q = z;
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final float a(int i2) {
        return this.f7063f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final float b(int i2) {
        return this.f7062e;
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final boolean c() {
        return this.q;
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final long d(float f2, float f3, float f4) {
        double d2 = f2;
        l lVar = this.p;
        float fA = (float) lVar.a(d2);
        float fA2 = (float) lVar.a(f3);
        float fA3 = (float) lVar.a(f4);
        float[] fArr = this.f7066i;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits((fArr[6] * fA3) + ((fArr[3] * fA2) + (fArr[0] * fA)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((fArr[7] * fA3) + (fArr[4] * fA2) + (fArr[1] * fA))));
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final float e(float f2, float f3, float f4) {
        double d2 = f2;
        l lVar = this.p;
        float fA = (float) lVar.a(d2);
        float fA2 = (float) lVar.a(f3);
        float fA3 = (float) lVar.a(f4);
        float[] fArr = this.f7066i;
        return (fArr[8] * fA3) + (fArr[5] * fA2) + (fArr[2] * fA);
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        o oVar = (o) obj;
        if (Float.compare(oVar.f7062e, this.f7062e) != 0 || Float.compare(oVar.f7063f, this.f7063f) != 0 || !Intrinsics.e(this.f7061d, oVar.f7061d) || !Arrays.equals(this.f7065h, oVar.f7065h)) {
            return false;
        }
        p pVar = oVar.f7064g;
        p pVar2 = this.f7064g;
        if (pVar2 != null) {
            return Intrinsics.e(pVar2, pVar);
        }
        if (pVar == null) {
            return true;
        }
        if (Intrinsics.e(this.f7068k, oVar.f7068k)) {
            return Intrinsics.e(this.n, oVar.n);
        }
        return false;
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final long f(float f2, float f3, float f4, float f5, b bVar) {
        float[] fArr = this.f7067j;
        float f6 = (fArr[6] * f4) + (fArr[3] * f3) + (fArr[0] * f2);
        float f7 = (fArr[7] * f4) + (fArr[4] * f3) + (fArr[1] * f2);
        float f8 = (fArr[8] * f4) + (fArr[5] * f3) + (fArr[2] * f2);
        l lVar = this.f7070m;
        return i0.a((float) lVar.a(f6), (float) lVar.a(f7), (float) lVar.a(f8), f5, bVar);
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f7065h) + ((this.f7061d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f2 = this.f7062e;
        int iFloatToIntBits = (iHashCode + (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : Float.floatToIntBits(f2))) * 31;
        float f3 = this.f7063f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : Float.floatToIntBits(f3))) * 31;
        p pVar = this.f7064g;
        int iHashCode2 = iFloatToIntBits2 + (pVar != null ? pVar.hashCode() : 0);
        if (pVar != null) {
            return iHashCode2;
        }
        return this.n.hashCode() + ((this.f7068k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    public o(String str, float[] fArr, q qVar, final p pVar, int i2) {
        double d2;
        h hVar;
        h hVar2;
        double d3 = pVar.f7071a;
        final int i3 = 0;
        final int i4 = 1;
        boolean z = d3 == -3.0d;
        double d4 = pVar.f7076g;
        double d5 = pVar.f7075f;
        if (z) {
            d2 = -3.0d;
            final int i5 = 4;
            hVar = new h() { // from class: androidx.compose.ui.graphics.colorspace.n
                @Override // androidx.compose.ui.graphics.colorspace.h
                public final double a(double d6) {
                    int i6 = i5;
                    p pVar2 = pVar;
                    switch (i6) {
                        case 0:
                            float[] fArr2 = c.f7030a;
                            return c.a(pVar2, d6);
                        case 1:
                            float[] fArr3 = c.f7030a;
                            return c.c(pVar2, d6);
                        case 2:
                            double d7 = pVar2.b;
                            return d6 >= pVar2.f7074e ? Math.pow((d7 * d6) + pVar2.f7072c, pVar2.f7071a) : pVar2.f7073d * d6;
                        case 3:
                            double d8 = pVar2.b;
                            double d9 = pVar2.f7072c;
                            double d10 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e ? Math.pow((d8 * d6) + d9, pVar2.f7071a) + pVar2.f7075f : (d10 * d6) + pVar2.f7076g;
                        case 4:
                            float[] fArr4 = c.f7030a;
                            return c.b(pVar2, d6);
                        case 5:
                            float[] fArr5 = c.f7030a;
                            return c.d(pVar2, d6);
                        case 6:
                            double d11 = pVar2.b;
                            double d12 = pVar2.f7072c;
                            double d13 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e * d13 ? (Math.pow(d6, 1.0d / pVar2.f7071a) - d12) / d11 : d6 / d13;
                        default:
                            double d14 = pVar2.b;
                            double d15 = pVar2.f7072c;
                            double d16 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e * d16 ? (Math.pow(d6 - pVar2.f7075f, 1.0d / pVar2.f7071a) - d15) / d14 : (d6 - pVar2.f7076g) / d16;
                    }
                }
            };
        } else {
            d2 = -3.0d;
            if (d3 == -2.0d) {
                final int i6 = 5;
                hVar = new h() { // from class: androidx.compose.ui.graphics.colorspace.n
                    @Override // androidx.compose.ui.graphics.colorspace.h
                    public final double a(double d6) {
                        int i7 = i6;
                        p pVar2 = pVar;
                        switch (i7) {
                            case 0:
                                float[] fArr2 = c.f7030a;
                                return c.a(pVar2, d6);
                            case 1:
                                float[] fArr3 = c.f7030a;
                                return c.c(pVar2, d6);
                            case 2:
                                double d7 = pVar2.b;
                                return d6 >= pVar2.f7074e ? Math.pow((d7 * d6) + pVar2.f7072c, pVar2.f7071a) : pVar2.f7073d * d6;
                            case 3:
                                double d8 = pVar2.b;
                                double d9 = pVar2.f7072c;
                                double d10 = pVar2.f7073d;
                                return d6 >= pVar2.f7074e ? Math.pow((d8 * d6) + d9, pVar2.f7071a) + pVar2.f7075f : (d10 * d6) + pVar2.f7076g;
                            case 4:
                                float[] fArr4 = c.f7030a;
                                return c.b(pVar2, d6);
                            case 5:
                                float[] fArr5 = c.f7030a;
                                return c.d(pVar2, d6);
                            case 6:
                                double d11 = pVar2.b;
                                double d12 = pVar2.f7072c;
                                double d13 = pVar2.f7073d;
                                return d6 >= pVar2.f7074e * d13 ? (Math.pow(d6, 1.0d / pVar2.f7071a) - d12) / d11 : d6 / d13;
                            default:
                                double d14 = pVar2.b;
                                double d15 = pVar2.f7072c;
                                double d16 = pVar2.f7073d;
                                return d6 >= pVar2.f7074e * d16 ? (Math.pow(d6 - pVar2.f7075f, 1.0d / pVar2.f7071a) - d15) / d14 : (d6 - pVar2.f7076g) / d16;
                        }
                    }
                };
            } else if (d5 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d4 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                final int i7 = 6;
                hVar = new h() { // from class: androidx.compose.ui.graphics.colorspace.n
                    @Override // androidx.compose.ui.graphics.colorspace.h
                    public final double a(double d6) {
                        int i8 = i7;
                        p pVar2 = pVar;
                        switch (i8) {
                            case 0:
                                float[] fArr2 = c.f7030a;
                                return c.a(pVar2, d6);
                            case 1:
                                float[] fArr3 = c.f7030a;
                                return c.c(pVar2, d6);
                            case 2:
                                double d7 = pVar2.b;
                                return d6 >= pVar2.f7074e ? Math.pow((d7 * d6) + pVar2.f7072c, pVar2.f7071a) : pVar2.f7073d * d6;
                            case 3:
                                double d8 = pVar2.b;
                                double d9 = pVar2.f7072c;
                                double d10 = pVar2.f7073d;
                                return d6 >= pVar2.f7074e ? Math.pow((d8 * d6) + d9, pVar2.f7071a) + pVar2.f7075f : (d10 * d6) + pVar2.f7076g;
                            case 4:
                                float[] fArr4 = c.f7030a;
                                return c.b(pVar2, d6);
                            case 5:
                                float[] fArr5 = c.f7030a;
                                return c.d(pVar2, d6);
                            case 6:
                                double d11 = pVar2.b;
                                double d12 = pVar2.f7072c;
                                double d13 = pVar2.f7073d;
                                return d6 >= pVar2.f7074e * d13 ? (Math.pow(d6, 1.0d / pVar2.f7071a) - d12) / d11 : d6 / d13;
                            default:
                                double d14 = pVar2.b;
                                double d15 = pVar2.f7072c;
                                double d16 = pVar2.f7073d;
                                return d6 >= pVar2.f7074e * d16 ? (Math.pow(d6 - pVar2.f7075f, 1.0d / pVar2.f7071a) - d15) / d14 : (d6 - pVar2.f7076g) / d16;
                        }
                    }
                };
            } else {
                final int i8 = 7;
                hVar = new h() { // from class: androidx.compose.ui.graphics.colorspace.n
                    @Override // androidx.compose.ui.graphics.colorspace.h
                    public final double a(double d6) {
                        int i9 = i8;
                        p pVar2 = pVar;
                        switch (i9) {
                            case 0:
                                float[] fArr2 = c.f7030a;
                                return c.a(pVar2, d6);
                            case 1:
                                float[] fArr3 = c.f7030a;
                                return c.c(pVar2, d6);
                            case 2:
                                double d7 = pVar2.b;
                                return d6 >= pVar2.f7074e ? Math.pow((d7 * d6) + pVar2.f7072c, pVar2.f7071a) : pVar2.f7073d * d6;
                            case 3:
                                double d8 = pVar2.b;
                                double d9 = pVar2.f7072c;
                                double d10 = pVar2.f7073d;
                                return d6 >= pVar2.f7074e ? Math.pow((d8 * d6) + d9, pVar2.f7071a) + pVar2.f7075f : (d10 * d6) + pVar2.f7076g;
                            case 4:
                                float[] fArr4 = c.f7030a;
                                return c.b(pVar2, d6);
                            case 5:
                                float[] fArr5 = c.f7030a;
                                return c.d(pVar2, d6);
                            case 6:
                                double d11 = pVar2.b;
                                double d12 = pVar2.f7072c;
                                double d13 = pVar2.f7073d;
                                return d6 >= pVar2.f7074e * d13 ? (Math.pow(d6, 1.0d / pVar2.f7071a) - d12) / d11 : d6 / d13;
                            default:
                                double d14 = pVar2.b;
                                double d15 = pVar2.f7072c;
                                double d16 = pVar2.f7073d;
                                return d6 >= pVar2.f7074e * d16 ? (Math.pow(d6 - pVar2.f7075f, 1.0d / pVar2.f7071a) - d15) / d14 : (d6 - pVar2.f7076g) / d16;
                        }
                    }
                };
            }
        }
        if (d3 == d2) {
            hVar2 = new h() { // from class: androidx.compose.ui.graphics.colorspace.n
                @Override // androidx.compose.ui.graphics.colorspace.h
                public final double a(double d6) {
                    int i9 = i3;
                    p pVar2 = pVar;
                    switch (i9) {
                        case 0:
                            float[] fArr2 = c.f7030a;
                            return c.a(pVar2, d6);
                        case 1:
                            float[] fArr3 = c.f7030a;
                            return c.c(pVar2, d6);
                        case 2:
                            double d7 = pVar2.b;
                            return d6 >= pVar2.f7074e ? Math.pow((d7 * d6) + pVar2.f7072c, pVar2.f7071a) : pVar2.f7073d * d6;
                        case 3:
                            double d8 = pVar2.b;
                            double d9 = pVar2.f7072c;
                            double d10 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e ? Math.pow((d8 * d6) + d9, pVar2.f7071a) + pVar2.f7075f : (d10 * d6) + pVar2.f7076g;
                        case 4:
                            float[] fArr4 = c.f7030a;
                            return c.b(pVar2, d6);
                        case 5:
                            float[] fArr5 = c.f7030a;
                            return c.d(pVar2, d6);
                        case 6:
                            double d11 = pVar2.b;
                            double d12 = pVar2.f7072c;
                            double d13 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e * d13 ? (Math.pow(d6, 1.0d / pVar2.f7071a) - d12) / d11 : d6 / d13;
                        default:
                            double d14 = pVar2.b;
                            double d15 = pVar2.f7072c;
                            double d16 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e * d16 ? (Math.pow(d6 - pVar2.f7075f, 1.0d / pVar2.f7071a) - d15) / d14 : (d6 - pVar2.f7076g) / d16;
                    }
                }
            };
        } else if (d3 == -2.0d) {
            hVar2 = new h() { // from class: androidx.compose.ui.graphics.colorspace.n
                @Override // androidx.compose.ui.graphics.colorspace.h
                public final double a(double d6) {
                    int i9 = i4;
                    p pVar2 = pVar;
                    switch (i9) {
                        case 0:
                            float[] fArr2 = c.f7030a;
                            return c.a(pVar2, d6);
                        case 1:
                            float[] fArr3 = c.f7030a;
                            return c.c(pVar2, d6);
                        case 2:
                            double d7 = pVar2.b;
                            return d6 >= pVar2.f7074e ? Math.pow((d7 * d6) + pVar2.f7072c, pVar2.f7071a) : pVar2.f7073d * d6;
                        case 3:
                            double d8 = pVar2.b;
                            double d9 = pVar2.f7072c;
                            double d10 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e ? Math.pow((d8 * d6) + d9, pVar2.f7071a) + pVar2.f7075f : (d10 * d6) + pVar2.f7076g;
                        case 4:
                            float[] fArr4 = c.f7030a;
                            return c.b(pVar2, d6);
                        case 5:
                            float[] fArr5 = c.f7030a;
                            return c.d(pVar2, d6);
                        case 6:
                            double d11 = pVar2.b;
                            double d12 = pVar2.f7072c;
                            double d13 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e * d13 ? (Math.pow(d6, 1.0d / pVar2.f7071a) - d12) / d11 : d6 / d13;
                        default:
                            double d14 = pVar2.b;
                            double d15 = pVar2.f7072c;
                            double d16 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e * d16 ? (Math.pow(d6 - pVar2.f7075f, 1.0d / pVar2.f7071a) - d15) / d14 : (d6 - pVar2.f7076g) / d16;
                    }
                }
            };
        } else if (d5 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d4 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            final int i9 = 2;
            hVar2 = new h() { // from class: androidx.compose.ui.graphics.colorspace.n
                @Override // androidx.compose.ui.graphics.colorspace.h
                public final double a(double d6) {
                    int i10 = i9;
                    p pVar2 = pVar;
                    switch (i10) {
                        case 0:
                            float[] fArr2 = c.f7030a;
                            return c.a(pVar2, d6);
                        case 1:
                            float[] fArr3 = c.f7030a;
                            return c.c(pVar2, d6);
                        case 2:
                            double d7 = pVar2.b;
                            return d6 >= pVar2.f7074e ? Math.pow((d7 * d6) + pVar2.f7072c, pVar2.f7071a) : pVar2.f7073d * d6;
                        case 3:
                            double d8 = pVar2.b;
                            double d9 = pVar2.f7072c;
                            double d10 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e ? Math.pow((d8 * d6) + d9, pVar2.f7071a) + pVar2.f7075f : (d10 * d6) + pVar2.f7076g;
                        case 4:
                            float[] fArr4 = c.f7030a;
                            return c.b(pVar2, d6);
                        case 5:
                            float[] fArr5 = c.f7030a;
                            return c.d(pVar2, d6);
                        case 6:
                            double d11 = pVar2.b;
                            double d12 = pVar2.f7072c;
                            double d13 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e * d13 ? (Math.pow(d6, 1.0d / pVar2.f7071a) - d12) / d11 : d6 / d13;
                        default:
                            double d14 = pVar2.b;
                            double d15 = pVar2.f7072c;
                            double d16 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e * d16 ? (Math.pow(d6 - pVar2.f7075f, 1.0d / pVar2.f7071a) - d15) / d14 : (d6 - pVar2.f7076g) / d16;
                    }
                }
            };
        } else {
            final int i10 = 3;
            hVar2 = new h() { // from class: androidx.compose.ui.graphics.colorspace.n
                @Override // androidx.compose.ui.graphics.colorspace.h
                public final double a(double d6) {
                    int i11 = i10;
                    p pVar2 = pVar;
                    switch (i11) {
                        case 0:
                            float[] fArr2 = c.f7030a;
                            return c.a(pVar2, d6);
                        case 1:
                            float[] fArr3 = c.f7030a;
                            return c.c(pVar2, d6);
                        case 2:
                            double d7 = pVar2.b;
                            return d6 >= pVar2.f7074e ? Math.pow((d7 * d6) + pVar2.f7072c, pVar2.f7071a) : pVar2.f7073d * d6;
                        case 3:
                            double d8 = pVar2.b;
                            double d9 = pVar2.f7072c;
                            double d10 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e ? Math.pow((d8 * d6) + d9, pVar2.f7071a) + pVar2.f7075f : (d10 * d6) + pVar2.f7076g;
                        case 4:
                            float[] fArr4 = c.f7030a;
                            return c.b(pVar2, d6);
                        case 5:
                            float[] fArr5 = c.f7030a;
                            return c.d(pVar2, d6);
                        case 6:
                            double d11 = pVar2.b;
                            double d12 = pVar2.f7072c;
                            double d13 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e * d13 ? (Math.pow(d6, 1.0d / pVar2.f7071a) - d12) / d11 : d6 / d13;
                        default:
                            double d14 = pVar2.b;
                            double d15 = pVar2.f7072c;
                            double d16 = pVar2.f7073d;
                            return d6 >= pVar2.f7074e * d16 ? (Math.pow(d6 - pVar2.f7075f, 1.0d / pVar2.f7071a) - d15) / d14 : (d6 - pVar2.f7076g) / d16;
                    }
                }
            };
        }
        this(str, fArr, qVar, null, hVar, hVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, pVar, i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(String str, float[] fArr, q qVar, final double d2, float f2, float f3, int i2) {
        h hVar;
        h hVar2 = r;
        if (d2 == 1.0d) {
            hVar = hVar2;
        } else {
            final int i3 = 0;
            hVar = new h() { // from class: androidx.compose.ui.graphics.colorspace.m
                @Override // androidx.compose.ui.graphics.colorspace.h
                public final double a(double d3) {
                    switch (i3) {
                        case 0:
                            if (d3 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                d3 = 0.0d;
                            }
                            return Math.pow(d3, 1.0d / d2);
                        default:
                            if (d3 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                d3 = 0.0d;
                            }
                            return Math.pow(d3, d2);
                    }
                }
            };
        }
        if (d2 != 1.0d) {
            final int i4 = 1;
            hVar2 = new h() { // from class: androidx.compose.ui.graphics.colorspace.m
                @Override // androidx.compose.ui.graphics.colorspace.h
                public final double a(double d3) {
                    switch (i4) {
                        case 0:
                            if (d3 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                d3 = 0.0d;
                            }
                            return Math.pow(d3, 1.0d / d2);
                        default:
                            if (d3 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                d3 = 0.0d;
                            }
                            return Math.pow(d3, d2);
                    }
                }
            };
        }
        h hVar3 = hVar2;
        this(str, fArr, qVar, null, hVar, hVar3, f2, f3, new p(d2, 1.0d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), i2);
    }
}
