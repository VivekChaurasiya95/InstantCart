package androidx.compose.animation.core;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public final class s implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2651a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f2655f;

    public s(float f2, float f3, float f4, float f5) {
        int iP;
        this.f2651a = f2;
        this.b = f3;
        this.f2652c = f4;
        this.f2653d = f5;
        if (!((Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4) || Float.isNaN(f5)) ? false : true)) {
            StringBuilder sbT = defpackage.w.t("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: ", f2, ", ", f3, ", ");
            sbT.append(f4);
            sbT.append(", ");
            sbT.append(f5);
            sbT.append(FilenameUtils.EXTENSION_SEPARATOR);
            q0.a(sbT.toString());
        }
        float[] fArr = new float[5];
        float f6 = (f3 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) * 3.0f;
        float f7 = (f5 - f3) * 3.0f;
        float f8 = (1.0f - f5) * 3.0f;
        double d2 = f6;
        double d3 = f7;
        double d4 = f8;
        double d5 = d3 * 2.0d;
        double d6 = (d2 - d5) + d4;
        if (d6 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            iP = d3 == d4 ? 0 : androidx.compose.ui.graphics.i0.p((float) ((d5 - d4) / (d5 - (d4 * 2.0d))), fArr, 0);
        } else {
            double d7 = -Math.sqrt((d3 * d3) - (d4 * d2));
            double d8 = (-d2) + d3;
            int iP2 = androidx.compose.ui.graphics.i0.p((float) ((-(d7 + d8)) / d6), fArr, 0);
            int iP3 = androidx.compose.ui.graphics.i0.p((float) ((d7 - d8) / d6), fArr, iP2) + iP2;
            if (iP3 > 1) {
                float f9 = fArr[0];
                float f10 = fArr[1];
                if (f9 > f10) {
                    fArr[0] = f10;
                    fArr[1] = f9;
                } else if (f9 == f10) {
                    iP = iP3 - 1;
                }
                iP = iP3;
            } else {
                iP = iP3;
            }
        }
        float f11 = (f7 - f6) * 2.0f;
        int iP4 = androidx.compose.ui.graphics.i0.p((-f11) / (((f8 - f7) * 2.0f) - f11), fArr, iP) + iP;
        float fMin = Math.min(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        float fMax = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        for (int i2 = 0; i2 < iP4; i2++) {
            float f12 = fArr[i2];
            float f13 = (((((((((f3 - f5) * 3.0f) + 1.0f) - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) * f12) + (((f5 - (f3 * 2.0f)) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) * 3.0f)) * f12) + f6) * f12) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            fMin = Math.min(fMin, f13);
            fMax = Math.max(fMax, f13);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
        this.f2654e = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        this.f2655f = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0092 A[PHI: r3
  0x0092: PHI (r3v27 float) = (r3v5 float), (r3v16 float), (r3v21 float), (r3v31 float), (r3v36 float) binds: [B:128:0x0236, B:117:0x0206, B:92:0x01bb, B:47:0x00e5, B:22:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0162 A[PHI: r12
  0x0162: PHI (r12v41 float) = (r12v25 float), (r12v36 float) binds: [B:68:0x0160, B:81:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.animation.core.w
    public final float a(float f2) {
        float f3;
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f2 >= 1.0f) {
            return f2;
        }
        float fMax = Math.max(f2, 1.1920929E-7f);
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - fMax;
        float f5 = this.f2651a;
        float f6 = f5 - fMax;
        float f7 = this.f2652c;
        float f8 = f7 - fMax;
        double d2 = f4;
        float f9 = 0.0f;
        double d3 = ((d2 - (((double) f6) * 2.0d)) + ((double) f8)) * 3.0d;
        double d4 = ((double) (f6 - f4)) * 3.0d;
        double d5 = (((double) (f6 - f8)) * 3.0d) + ((double) (-f4)) + ((double) (1.0f - fMax));
        float f10 = Float.NaN;
        if (Math.abs(d5 - FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) >= 1.0E-7d) {
            double d6 = d3 / d5;
            double d7 = d4 / d5;
            double d8 = d2 / d5;
            double d9 = ((d7 * 3.0d) - (d6 * d6)) / 9.0d;
            double d10 = ((d8 * 27.0d) + ((((2.0d * d6) * d6) * d6) - ((9.0d * d6) * d7))) / 54.0d;
            double d11 = d9 * d9 * d9;
            double d12 = (d10 * d10) + d11;
            double d13 = d6 / 3.0d;
            if (d12 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                double dSqrt = Math.sqrt(-d11);
                double d14 = (-d10) / dSqrt;
                if (d14 < -1.0d) {
                    d14 = -1.0d;
                }
                if (d14 > 1.0d) {
                    d14 = 1.0d;
                }
                double dAcos = Math.acos(d14);
                double dX = in.swiggy.android.widget.list.expandable.cta.di.a.x((float) dSqrt) * 2.0f;
                float fCos = (float) ((Math.cos(dAcos / 3.0d) * dX) - d13);
                float f11 = fCos < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : fCos;
                if (f11 > 1.0f) {
                    f11 = 1.0f;
                }
                if (Math.abs(f11 - fCos) > 1.05E-6f) {
                    f11 = Float.NaN;
                }
                if (Float.isNaN(f11)) {
                    float fCos2 = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dX) - d13);
                    f11 = fCos2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : fCos2;
                    if (f11 > 1.0f) {
                        f11 = 1.0f;
                    }
                    if (Math.abs(f11 - fCos2) > 1.05E-6f) {
                        f11 = Float.NaN;
                    }
                    if (Float.isNaN(f11)) {
                        float fCos3 = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dX) - d13);
                        if (fCos3 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            f9 = fCos3;
                        }
                        f3 = f9 > 1.0f ? 1.0f : f9;
                        if (Math.abs(f3 - fCos3) <= 1.05E-6f) {
                            f10 = f3;
                        }
                    } else {
                        f10 = f11;
                    }
                } else {
                    f10 = f11;
                }
            } else if (d12 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                float f12 = -in.swiggy.android.widget.list.expandable.cta.di.a.x((float) d10);
                float f13 = (float) d13;
                float f14 = (f12 * 2.0f) - f13;
                float f15 = f14 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : f14;
                if (f15 > 1.0f) {
                    f15 = 1.0f;
                }
                if (Math.abs(f15 - f14) > 1.05E-6f) {
                    f15 = Float.NaN;
                }
                if (Float.isNaN(f15)) {
                    float f16 = (-f12) - f13;
                    if (f16 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        f9 = f16;
                    }
                    f3 = f9 > 1.0f ? 1.0f : f9;
                    if (Math.abs(f3 - f16) <= 1.05E-6f) {
                        f10 = f3;
                    }
                } else {
                    f10 = f15;
                }
            } else {
                double dSqrt2 = Math.sqrt(d12);
                float fX = (float) (((double) (in.swiggy.android.widget.list.expandable.cta.di.a.x((float) ((-d10) + dSqrt2)) - in.swiggy.android.widget.list.expandable.cta.di.a.x((float) (d10 + dSqrt2)))) - d13);
                if (fX >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f9 = fX;
                }
                f3 = f9 > 1.0f ? 1.0f : f9;
                if (Math.abs(f3 - fX) <= 1.05E-6f) {
                    f10 = f3;
                }
            }
        } else if (Math.abs(d3 - FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) >= 1.0E-7d) {
            double dSqrt3 = Math.sqrt((d4 * d4) - ((4.0d * d3) * d2));
            double d15 = d3 * 2.0d;
            float f17 = (float) ((dSqrt3 - d4) / d15);
            float f18 = f17 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : f17;
            if (f18 > 1.0f) {
                f18 = 1.0f;
            }
            if (Math.abs(f18 - f17) > 1.05E-6f) {
                f18 = Float.NaN;
            }
            if (Float.isNaN(f18)) {
                float f19 = (float) (((-d4) - dSqrt3) / d15);
                if (f19 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f9 = f19;
                }
                f3 = f9 > 1.0f ? 1.0f : f9;
                if (Math.abs(f3 - f19) <= 1.05E-6f) {
                    f10 = f3;
                }
            } else {
                f10 = f18;
            }
        } else if (Math.abs(d4 - FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) >= 1.0E-7d) {
            float f20 = (float) ((-d2) / d4);
            if (f20 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f9 = f20;
            }
            f3 = f9 > 1.0f ? 1.0f : f9;
            if (Math.abs(f3 - f20) <= 1.05E-6f) {
                f10 = f3;
            }
        }
        boolean zIsNaN = Float.isNaN(f10);
        float f21 = this.f2653d;
        float f22 = this.b;
        if (!zIsNaN) {
            float f23 = ((((((f22 - f21) + 0.33333334f) * f10) + (f21 - (2.0f * f22))) * f10) + f22) * 3.0f * f10;
            float f24 = this.f2654e;
            if (f23 < f24) {
                f23 = f24;
            }
            float f25 = this.f2655f;
            return f23 > f25 ? f25 : f23;
        }
        throw new IllegalArgumentException("The cubic curve with parameters (" + f5 + ", " + f22 + ", " + f7 + ", " + f21 + ") has no solution at " + f2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f2651a == sVar.f2651a && this.b == sVar.b && this.f2652c == sVar.f2652c && this.f2653d == sVar.f2653d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2653d) + androidx.appcompat.widget.a1.c(this.f2652c, androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f2651a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CubicBezierEasing(a=");
        sb.append(this.f2651a);
        sb.append(", b=");
        sb.append(this.b);
        sb.append(", c=");
        sb.append(this.f2652c);
        sb.append(", d=");
        return androidx.appcompat.widget.a1.k(sb, this.f2653d, ')');
    }
}
