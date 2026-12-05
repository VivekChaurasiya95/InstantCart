package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends in.swiggy.android.widget.list.unserviceable.restaurant.di.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double[] f9044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double[][] f9045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double[][] f9046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double[] f9047f;

    public i(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f9047f = new double[length2];
        int i2 = length - 1;
        Class cls = Double.TYPE;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls, i2, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, length2);
        for (int i3 = 0; i3 < length2; i3++) {
            int i4 = 0;
            while (i4 < i2) {
                int i5 = i4 + 1;
                double d2 = dArr[i5] - dArr[i4];
                double[] dArr5 = dArr3[i4];
                double d3 = (dArr2[i5][i3] - dArr2[i4][i3]) / d2;
                dArr5[i3] = d3;
                if (i4 == 0) {
                    dArr4[i4][i3] = d3;
                } else {
                    dArr4[i4][i3] = (dArr3[i4 - 1][i3] + d3) * 0.5d;
                }
                i4 = i5;
            }
            dArr4[i2][i3] = dArr3[length - 2][i3];
        }
        for (int i6 = 0; i6 < i2; i6++) {
            for (int i7 = 0; i7 < length2; i7++) {
                double d4 = dArr3[i6][i7];
                if (d4 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    dArr4[i6][i7] = 0.0d;
                    dArr4[i6 + 1][i7] = 0.0d;
                } else {
                    double d5 = dArr4[i6][i7] / d4;
                    int i8 = i6 + 1;
                    double d6 = dArr4[i8][i7] / d4;
                    double dHypot = Math.hypot(d5, d6);
                    if (dHypot > 9.0d) {
                        double d7 = 3.0d / dHypot;
                        double[] dArr6 = dArr4[i6];
                        double[] dArr7 = dArr3[i6];
                        dArr6[i7] = d5 * d7 * dArr7[i7];
                        dArr4[i8][i7] = d7 * d6 * dArr7[i7];
                    }
                }
            }
        }
        this.f9044c = dArr;
        this.f9045d = dArr2;
        this.f9046e = dArr4;
    }

    public static double V(double d2, double d3, double d4, double d5, double d6, double d7) {
        double d8 = d3 * d3;
        double d9 = d3 * 6.0d;
        double d10 = 6.0d * d8 * d4;
        double d11 = (d10 + ((d9 * d5) + (((-6.0d) * d8) * d5))) - (d9 * d4);
        double d12 = 3.0d * d2;
        return (d2 * d6) + (((((d12 * d6) * d8) + (((d12 * d7) * d8) + d11)) - (((2.0d * d2) * d7) * d3)) - (((4.0d * d2) * d6) * d3));
    }

    public static double X(double d2, double d3, double d4, double d5, double d6, double d7) {
        double d8 = d3 * d3;
        double d9 = d8 * d3;
        double d10 = 3.0d * d8;
        double d11 = d9 * 2.0d * d4;
        double d12 = ((d11 + ((d10 * d5) + (((-2.0d) * d9) * d5))) - (d10 * d4)) + d4;
        double d13 = d2 * d7;
        double d14 = (d13 * d9) + d12;
        double d15 = d2 * d6;
        return (d15 * d3) + ((((d9 * d15) + d14) - (d13 * d8)) - (((d2 * 2.0d) * d6) * d8));
    }

    public final double W(double d2) {
        double[] dArr = this.f9044c;
        int length = dArr.length;
        double d3 = dArr[0];
        if (d2 >= d3) {
            d3 = dArr[length - 1];
            if (d2 < d3) {
                d3 = d2;
            }
        }
        int i2 = 0;
        while (i2 < length - 1) {
            int i3 = i2 + 1;
            double d4 = dArr[i3];
            if (d3 <= d4) {
                double d5 = dArr[i2];
                double d6 = d4 - d5;
                double[][] dArr2 = this.f9045d;
                double d7 = dArr2[i2][0];
                double d8 = dArr2[i3][0];
                double[][] dArr3 = this.f9046e;
                return V(d6, (d3 - d5) / d6, d7, d8, dArr3[i2][0], dArr3[i3][0]) / d6;
            }
            i2 = i3;
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final double q(double d2) {
        double[] dArr = this.f9044c;
        int length = dArr.length;
        double d3 = dArr[0];
        double[][] dArr2 = this.f9045d;
        if (d2 <= d3) {
            return (W(d3) * (d2 - d3)) + dArr2[0][0];
        }
        int i2 = length - 1;
        double d4 = dArr[i2];
        if (d2 >= d4) {
            return (W(d4) * (d2 - d4)) + dArr2[i2][0];
        }
        int i3 = 0;
        while (i3 < i2) {
            double d5 = dArr[i3];
            if (d2 == d5) {
                return dArr2[i3][0];
            }
            int i4 = i3 + 1;
            double d6 = dArr[i4];
            if (d2 < d6) {
                double d7 = d6 - d5;
                double d8 = (d2 - d5) / d7;
                double d9 = dArr2[i3][0];
                double d10 = dArr2[i4][0];
                double[][] dArr3 = this.f9046e;
                return X(d7, d8, d9, d10, dArr3[i3][0], dArr3[i4][0]);
            }
            i3 = i4;
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final void r(double d2, double[] dArr) {
        double[] dArr2 = this.f9044c;
        int length = dArr2.length;
        double[][] dArr3 = this.f9045d;
        int i2 = 0;
        int length2 = dArr3[0].length;
        double d3 = dArr2[0];
        double[] dArr4 = this.f9047f;
        if (d2 <= d3) {
            t(d3, dArr4);
            for (int i3 = 0; i3 < length2; i3++) {
                dArr[i3] = ((d2 - dArr2[0]) * dArr4[i3]) + dArr3[0][i3];
            }
            return;
        }
        int i4 = length - 1;
        double d4 = dArr2[i4];
        if (d2 >= d4) {
            t(d4, dArr4);
            while (i2 < length2) {
                dArr[i2] = ((d2 - dArr2[i4]) * dArr4[i2]) + dArr3[i4][i2];
                i2++;
            }
            return;
        }
        int i5 = 0;
        while (i5 < i4) {
            if (d2 == dArr2[i5]) {
                for (int i6 = 0; i6 < length2; i6++) {
                    dArr[i6] = dArr3[i5][i6];
                }
            }
            int i7 = i5 + 1;
            double d5 = dArr2[i7];
            if (d2 < d5) {
                double d6 = dArr2[i5];
                double d7 = d5 - d6;
                double d8 = (d2 - d6) / d7;
                while (i2 < length2) {
                    double d9 = dArr3[i5][i2];
                    double d10 = dArr3[i7][i2];
                    double[][] dArr5 = this.f9046e;
                    dArr[i2] = X(d7, d8, d9, d10, dArr5[i5][i2], dArr5[i7][i2]);
                    i2++;
                }
                return;
            }
            i5 = i7;
        }
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final void s(double d2, float[] fArr) {
        double[] dArr = this.f9044c;
        int length = dArr.length;
        double[][] dArr2 = this.f9045d;
        int i2 = 0;
        int length2 = dArr2[0].length;
        double d3 = dArr[0];
        double[] dArr3 = this.f9047f;
        if (d2 <= d3) {
            t(d3, dArr3);
            for (int i3 = 0; i3 < length2; i3++) {
                fArr[i3] = (float) (((d2 - dArr[0]) * dArr3[i3]) + dArr2[0][i3]);
            }
            return;
        }
        int i4 = length - 1;
        double d4 = dArr[i4];
        if (d2 >= d4) {
            t(d4, dArr3);
            while (i2 < length2) {
                fArr[i2] = (float) (((d2 - dArr[i4]) * dArr3[i2]) + dArr2[i4][i2]);
                i2++;
            }
            return;
        }
        int i5 = 0;
        while (i5 < i4) {
            if (d2 == dArr[i5]) {
                for (int i6 = 0; i6 < length2; i6++) {
                    fArr[i6] = (float) dArr2[i5][i6];
                }
            }
            int i7 = i5 + 1;
            double d5 = dArr[i7];
            if (d2 < d5) {
                double d6 = dArr[i5];
                double d7 = d5 - d6;
                double d8 = (d2 - d6) / d7;
                while (i2 < length2) {
                    double d9 = dArr2[i5][i2];
                    double d10 = dArr2[i7][i2];
                    double[][] dArr4 = this.f9046e;
                    fArr[i2] = (float) X(d7, d8, d9, d10, dArr4[i5][i2], dArr4[i7][i2]);
                    i2++;
                }
                return;
            }
            i5 = i7;
        }
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final void t(double d2, double[] dArr) {
        double[] dArr2 = this.f9044c;
        int length = dArr2.length;
        double[][] dArr3 = this.f9045d;
        int length2 = dArr3[0].length;
        double d3 = dArr2[0];
        if (d2 > d3) {
            d3 = dArr2[length - 1];
            if (d2 < d3) {
                d3 = d2;
            }
        }
        int i2 = 0;
        while (i2 < length - 1) {
            int i3 = i2 + 1;
            double d4 = dArr2[i3];
            if (d3 <= d4) {
                double d5 = dArr2[i2];
                double d6 = d4 - d5;
                double d7 = (d3 - d5) / d6;
                for (int i4 = 0; i4 < length2; i4++) {
                    double d8 = dArr3[i2][i4];
                    double d9 = dArr3[i3][i4];
                    double[][] dArr4 = this.f9046e;
                    dArr[i4] = V(d6, d7, d8, d9, dArr4[i2][i4], dArr4[i3][i4]) / d6;
                }
                return;
            }
            i2 = i3;
        }
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final double[] v() {
        return this.f9044c;
    }
}
