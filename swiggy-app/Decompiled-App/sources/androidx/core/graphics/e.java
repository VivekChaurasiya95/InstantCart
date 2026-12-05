package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import androidx.transition.o;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char f9776a;
    public final float[] b;

    public e(e eVar) {
        this.f9776a = eVar.f9776a;
        float[] fArr = eVar.b;
        this.b = o.o(fArr.length, fArr);
    }

    public static void a(Path path, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z, boolean z2) {
        double d2;
        double d3;
        double radians = Math.toRadians(f8);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d4 = f2;
        double d5 = f3;
        double d6 = f6;
        double d7 = ((d5 * dSin) + (d4 * dCos)) / d6;
        double d8 = f7;
        double d9 = ((d5 * dCos) + (((double) (-f2)) * dSin)) / d8;
        double d10 = f5;
        double d11 = ((d10 * dSin) + (((double) f4) * dCos)) / d6;
        double d12 = ((d10 * dCos) + (((double) (-f4)) * dSin)) / d8;
        double d13 = d7 - d11;
        double d14 = d9 - d12;
        double d15 = (d7 + d11) / 2.0d;
        double d16 = (d9 + d12) / 2.0d;
        double d17 = (d14 * d14) + (d13 * d13);
        if (d17 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d18 = (1.0d / d17) - 0.25d;
        if (d18 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            Log.w("PathParser", "Points are too far apart " + d17);
            float fSqrt = (float) (Math.sqrt(d17) / 1.99999d);
            a(path, f2, f3, f4, f5, f6 * fSqrt, fSqrt * f7, f8, z, z2);
            return;
        }
        double dSqrt = Math.sqrt(d18);
        double d19 = dSqrt * d13;
        double d20 = dSqrt * d14;
        if (z == z2) {
            d2 = d15 - d20;
            d3 = d16 + d19;
        } else {
            d2 = d15 + d20;
            d3 = d16 - d19;
        }
        double dAtan2 = Math.atan2(d9 - d3, d7 - d2);
        double dAtan3 = Math.atan2(d12 - d3, d11 - d2) - dAtan2;
        if (z2 != (dAtan3 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            dAtan3 = dAtan3 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d21 = d2 * d6;
        double d22 = d3 * d8;
        double d23 = (d21 * dCos) - (d22 * dSin);
        double d24 = (d22 * dCos) + (d21 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(radians);
        double dSin2 = Math.sin(radians);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d25 = -d6;
        double d26 = d25 * dCos2;
        double d27 = d8 * dSin2;
        double d28 = (d26 * dSin3) - (d27 * dCos3);
        double d29 = d25 * dSin2;
        double d30 = d8 * dCos2;
        double d31 = dAtan3 / ((double) iCeil);
        double d32 = (dCos3 * d30) + (dSin3 * d29);
        double d33 = d4;
        double d34 = d5;
        int i2 = 0;
        double d35 = dAtan2;
        while (i2 < iCeil) {
            double d36 = d35 + d31;
            double dSin4 = Math.sin(d36);
            double dCos4 = Math.cos(d36);
            int i3 = iCeil;
            double d37 = (((d6 * dCos2) * dCos4) + d23) - (d27 * dSin4);
            double d38 = (d30 * dSin4) + (d6 * dSin2 * dCos4) + d24;
            double d39 = (d26 * dSin4) - (d27 * dCos4);
            double d40 = (dCos4 * d30) + (dSin4 * d29);
            double d41 = d36 - d35;
            double dTan = Math.tan(d41 / 2.0d);
            double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d41)) / 3.0d;
            path.rLineTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            path.cubicTo((float) ((d28 * dSqrt2) + d33), (float) ((d32 * dSqrt2) + d34), (float) (d37 - (dSqrt2 * d39)), (float) (d38 - (dSqrt2 * d40)), (float) d37, (float) d38);
            i2++;
            d34 = d38;
            dCos2 = dCos2;
            d29 = d29;
            d35 = d36;
            d32 = d40;
            d33 = d37;
            iCeil = i3;
            d28 = d39;
            d31 = d31;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(e[] eVarArr, Path path) {
        int i2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        e[] eVarArr2 = eVarArr;
        float[] fArr = new float[6];
        int length = eVarArr2.length;
        int i3 = 0;
        int i4 = 0;
        char c2 = 'm';
        while (i4 < length) {
            e eVar = eVarArr2[i4];
            char c3 = eVar.f9776a;
            float[] fArr2 = eVar.b;
            float f12 = fArr[i3];
            float f13 = fArr[1];
            float f14 = fArr[2];
            float f15 = fArr[3];
            float f16 = fArr[4];
            int i5 = i3;
            float f17 = fArr[5];
            switch (c3) {
                case 'A':
                case 'a':
                    i2 = 7;
                    break;
                case 'C':
                case 'c':
                    i2 = 6;
                    break;
                case 'H':
                case 'V':
                case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                case 'v':
                    i2 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i2 = 4;
                    break;
                case 'Z':
                case ModuleDescriptor.MODULE_VERSION /* 122 */:
                    path.close();
                    path.moveTo(f16, f17);
                    f12 = f16;
                    f14 = f12;
                    f13 = f17;
                    f15 = f13;
                default:
                    i2 = 2;
                    break;
            }
            float f18 = f16;
            float f19 = f17;
            float f20 = f12;
            float f21 = f13;
            int i6 = i5;
            while (i6 < fArr2.length) {
                if (c3 == 'A') {
                    fArr2 = fArr2;
                    i6 = i6;
                    eVar = eVar;
                    float f22 = f21;
                    i4 = i4;
                    int i7 = i6 + 5;
                    int i8 = i6 + 6;
                    a(path, f20, f22, fArr2[i7], fArr2[i8], fArr2[i6], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3] != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : i5, fArr2[i6 + 4] != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : i5);
                    f14 = fArr2[i7];
                    f2 = fArr2[i8];
                    f15 = f2;
                    f3 = f14;
                } else if (c3 == 'C') {
                    fArr2 = fArr2;
                    i6 = i6;
                    i4 = i4;
                    eVar = eVar;
                    int i9 = i6 + 2;
                    int i10 = i6 + 3;
                    int i11 = i6 + 4;
                    int i12 = i6 + 5;
                    path.cubicTo(fArr2[i6], fArr2[i6 + 1], fArr2[i9], fArr2[i10], fArr2[i11], fArr2[i12]);
                    float f23 = fArr2[i11];
                    float f24 = fArr2[i12];
                    f14 = fArr2[i9];
                    f15 = fArr2[i10];
                    f2 = f24;
                    f3 = f23;
                } else if (c3 == 'H') {
                    fArr2 = fArr2;
                    i6 = i6;
                    eVar = eVar;
                    f2 = f21;
                    i4 = i4;
                    path.lineTo(fArr2[i6], f2);
                    f3 = fArr2[i6];
                } else if (c3 == 'Q') {
                    fArr2 = fArr2;
                    i6 = i6;
                    i4 = i4;
                    eVar = eVar;
                    int i13 = i6 + 1;
                    int i14 = i6 + 2;
                    int i15 = i6 + 3;
                    path.quadTo(fArr2[i6], fArr2[i13], fArr2[i14], fArr2[i15]);
                    float f25 = fArr2[i6];
                    float f26 = fArr2[i13];
                    float f27 = fArr2[i14];
                    float f28 = fArr2[i15];
                    f14 = f25;
                    f15 = f26;
                    f3 = f27;
                    f2 = f28;
                } else if (c3 == 'V') {
                    fArr2 = fArr2;
                    i6 = i6;
                    i4 = i4;
                    eVar = eVar;
                    f3 = f20;
                    path.lineTo(f3, fArr2[i6]);
                    f2 = fArr2[i6];
                } else if (c3 != 'a') {
                    if (c3 == 'c') {
                        fArr2 = fArr2;
                        i6 = i6;
                        int i16 = i6 + 2;
                        int i17 = i6 + 3;
                        int i18 = i6 + 4;
                        int i19 = i6 + 5;
                        path.rCubicTo(fArr2[i6], fArr2[i6 + 1], fArr2[i16], fArr2[i17], fArr2[i18], fArr2[i19]);
                        float f29 = fArr2[i16] + f20;
                        float f30 = fArr2[i17] + f21;
                        f20 += fArr2[i18];
                        f21 += fArr2[i19];
                        f14 = f29;
                        f15 = f30;
                    } else if (c3 != 'h') {
                        if (c3 != 'q') {
                            if (c3 != 'v') {
                                if (c3 == 'L') {
                                    fArr2 = fArr2;
                                    i6 = i6;
                                    int i20 = i6 + 1;
                                    path.lineTo(fArr2[i6], fArr2[i20]);
                                    f3 = fArr2[i6];
                                    f2 = fArr2[i20];
                                } else if (c3 == 'M') {
                                    fArr2 = fArr2;
                                    i6 = i6;
                                    f3 = fArr2[i6];
                                    f2 = fArr2[i6 + 1];
                                    if (i6 > 0) {
                                        path.lineTo(f3, f2);
                                    } else {
                                        path.moveTo(f3, f2);
                                        f18 = f3;
                                        f19 = f2;
                                    }
                                } else if (c3 == 'S') {
                                    fArr2 = fArr2;
                                    i6 = i6;
                                    if (c2 == 'c' || c2 == 's' || c2 == 'C' || c2 == 'S') {
                                        f20 = (f20 * 2.0f) - f14;
                                        f21 = (f21 * 2.0f) - f15;
                                    }
                                    float f31 = f20;
                                    float f32 = f21;
                                    int i21 = i6 + 1;
                                    int i22 = i6 + 2;
                                    int i23 = i6 + 3;
                                    path.cubicTo(f31, f32, fArr2[i6], fArr2[i21], fArr2[i22], fArr2[i23]);
                                    f14 = fArr2[i6];
                                    f15 = fArr2[i21];
                                    f3 = fArr2[i22];
                                    f2 = fArr2[i23];
                                } else if (c3 == 'T') {
                                    fArr2 = fArr2;
                                    i6 = i6;
                                    if (c2 == 'q' || c2 == 't' || c2 == 'Q' || c2 == 'T') {
                                        f20 = (f20 * 2.0f) - f14;
                                        f21 = (f21 * 2.0f) - f15;
                                    }
                                    int i24 = i6 + 1;
                                    path.quadTo(f20, f21, fArr2[i6], fArr2[i24]);
                                    f3 = fArr2[i6];
                                    f2 = fArr2[i24];
                                    eVar = eVar;
                                    f14 = f20;
                                    f15 = f21;
                                } else if (c3 == 'l') {
                                    fArr2 = fArr2;
                                    i6 = i6;
                                    int i25 = i6 + 1;
                                    path.rLineTo(fArr2[i6], fArr2[i25]);
                                    f20 += fArr2[i6];
                                    f7 = fArr2[i25];
                                } else if (c3 == 'm') {
                                    fArr2 = fArr2;
                                    i6 = i6;
                                    float f33 = fArr2[i6];
                                    f20 += f33;
                                    float f34 = fArr2[i6 + 1];
                                    f21 += f34;
                                    if (i6 > 0) {
                                        path.rLineTo(f33, f34);
                                    } else {
                                        path.rMoveTo(f33, f34);
                                        eVar = eVar;
                                        f3 = f20;
                                        f18 = f3;
                                        f2 = f21;
                                        f19 = f2;
                                    }
                                } else if (c3 != 's') {
                                    if (c3 != 't') {
                                        f3 = f20;
                                    } else {
                                        if (c2 == 'q' || c2 == 't' || c2 == 'Q' || c2 == 'T') {
                                            f10 = f20 - f14;
                                            f11 = f21 - f15;
                                        } else {
                                            f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                            f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                        }
                                        int i26 = i6 + 1;
                                        path.rQuadTo(f10, f11, fArr2[i6], fArr2[i26]);
                                        float f35 = f10 + f20;
                                        float f36 = f11 + f21;
                                        float f37 = f20 + fArr2[i6];
                                        f21 += fArr2[i26];
                                        f15 = f36;
                                        f3 = f37;
                                        f14 = f35;
                                    }
                                    f2 = f21;
                                } else {
                                    if (c2 == 'c' || c2 == 's' || c2 == 'C' || c2 == 'S') {
                                        f8 = f21 - f15;
                                        f9 = f20 - f14;
                                    } else {
                                        f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    }
                                    int i27 = i6;
                                    int i28 = i27 + 1;
                                    int i29 = i27 + 2;
                                    int i30 = i27 + 3;
                                    fArr2 = fArr2;
                                    i6 = i27;
                                    path.rCubicTo(f9, f8, fArr2[i27], fArr2[i28], fArr2[i29], fArr2[i30]);
                                    f4 = fArr2[i6] + f20;
                                    f5 = fArr2[i28] + f21;
                                    f20 += fArr2[i29];
                                    f6 = fArr2[i30];
                                }
                                eVar = eVar;
                            } else {
                                fArr2 = fArr2;
                                i6 = i6;
                                path.rLineTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fArr2[i6]);
                                f7 = fArr2[i6];
                            }
                            f21 += f7;
                        } else {
                            fArr2 = fArr2;
                            i6 = i6;
                            int i31 = i6 + 1;
                            int i32 = i6 + 2;
                            int i33 = i6 + 3;
                            path.rQuadTo(fArr2[i6], fArr2[i31], fArr2[i32], fArr2[i33]);
                            f4 = fArr2[i6] + f20;
                            f5 = fArr2[i31] + f21;
                            f20 += fArr2[i32];
                            f6 = fArr2[i33];
                        }
                        f21 += f6;
                        f14 = f4;
                        f15 = f5;
                    } else {
                        fArr2 = fArr2;
                        i6 = i6;
                        path.rLineTo(fArr2[i6], in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        f20 += fArr2[i6];
                    }
                    eVar = eVar;
                    f3 = f20;
                    f2 = f21;
                } else {
                    fArr2 = fArr2;
                    i6 = i6;
                    int i34 = i6 + 5;
                    float f38 = fArr2[i34] + f20;
                    int i35 = i6 + 6;
                    float f39 = fArr2[i35] + f21;
                    eVar = eVar;
                    float f40 = f20;
                    float f41 = f21;
                    i4 = i4;
                    a(path, f40, f41, f38, f39, fArr2[i6], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3] != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : i5, fArr2[i6 + 4] != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : i5);
                    f3 = f40 + fArr2[i34];
                    f2 = f41 + fArr2[i35];
                    f14 = f3;
                    f15 = f2;
                }
                i6 += i2;
                path = path;
                eVar = eVar;
                c3 = c3;
                i4 = i4;
                f20 = f3;
                f21 = f2;
                c2 = c3;
                fArr2 = fArr2;
            }
            fArr[i5] = f20;
            fArr[1] = f21;
            fArr[2] = f14;
            fArr[3] = f15;
            fArr[4] = f18;
            fArr[5] = f19;
            c2 = eVar.f9776a;
            i4++;
            eVarArr2 = eVarArr;
            i3 = i5;
        }
    }

    public e(char c2, float[] fArr) {
        this.f9776a = c2;
        this.b = fArr;
    }
}
