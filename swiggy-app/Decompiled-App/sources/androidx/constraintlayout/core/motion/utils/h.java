package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends in.swiggy.android.widget.list.unserviceable.restaurant.di.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[] f9041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double[][] f9042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double[] f9043e;

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
  0x000a: PHI (r3v6 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    public final double V(double d2) {
        double[] dArr = this.f9041c;
        int length = dArr.length;
        double d3 = dArr[0];
        if (d2 < d3) {
            d2 = d3;
        } else {
            d3 = dArr[length - 1];
            if (d2 >= d3) {
                d2 = d3;
            }
        }
        int i2 = 0;
        while (i2 < length - 1) {
            int i3 = i2 + 1;
            double d4 = dArr[i3];
            if (d2 <= d4) {
                double d5 = d4 - dArr[i2];
                double[][] dArr2 = this.f9042d;
                return (dArr2[i3][0] - dArr2[i2][0]) / d5;
            }
            i2 = i3;
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final double q(double d2) {
        double[][] dArr = this.f9042d;
        double[] dArr2 = this.f9041c;
        int length = dArr2.length;
        double d3 = dArr2[0];
        if (d2 <= d3) {
            return (V(d3) * (d2 - d3)) + dArr[0][0];
        }
        int i2 = length - 1;
        double d4 = dArr2[i2];
        if (d2 >= d4) {
            return (V(d4) * (d2 - d4)) + dArr[i2][0];
        }
        int i3 = 0;
        while (i3 < i2) {
            double d5 = dArr2[i3];
            if (d2 == d5) {
                return dArr[i3][0];
            }
            int i4 = i3 + 1;
            double d6 = dArr2[i4];
            if (d2 < d6) {
                double d7 = (d2 - d5) / (d6 - d5);
                return (dArr[i4][0] * d7) + ((1.0d - d7) * dArr[i3][0]);
            }
            i3 = i4;
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final void r(double d2, double[] dArr) {
        double[] dArr2 = this.f9043e;
        double[] dArr3 = this.f9041c;
        int length = dArr3.length;
        double[][] dArr4 = this.f9042d;
        int i2 = 0;
        int length2 = dArr4[0].length;
        double d3 = dArr3[0];
        if (d2 <= d3) {
            t(d3, dArr2);
            for (int i3 = 0; i3 < length2; i3++) {
                dArr[i3] = ((d2 - dArr3[0]) * dArr2[i3]) + dArr4[0][i3];
            }
            return;
        }
        int i4 = length - 1;
        double d4 = dArr3[i4];
        if (d2 >= d4) {
            t(d4, dArr2);
            while (i2 < length2) {
                dArr[i2] = ((d2 - dArr3[i4]) * dArr2[i2]) + dArr4[i4][i2];
                i2++;
            }
            return;
        }
        int i5 = 0;
        while (i5 < length - 1) {
            if (d2 == dArr3[i5]) {
                for (int i6 = 0; i6 < length2; i6++) {
                    dArr[i6] = dArr4[i5][i6];
                }
            }
            int i7 = i5 + 1;
            double d5 = dArr3[i7];
            if (d2 < d5) {
                double d6 = dArr3[i5];
                double d7 = (d2 - d6) / (d5 - d6);
                while (i2 < length2) {
                    dArr[i2] = (dArr4[i7][i2] * d7) + ((1.0d - d7) * dArr4[i5][i2]);
                    i2++;
                }
                return;
            }
            i5 = i7;
        }
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final void s(double d2, float[] fArr) {
        double[] dArr = this.f9043e;
        double[] dArr2 = this.f9041c;
        int length = dArr2.length;
        double[][] dArr3 = this.f9042d;
        int i2 = 0;
        int length2 = dArr3[0].length;
        double d3 = dArr2[0];
        if (d2 <= d3) {
            t(d3, dArr);
            for (int i3 = 0; i3 < length2; i3++) {
                fArr[i3] = (float) (((d2 - dArr2[0]) * dArr[i3]) + dArr3[0][i3]);
            }
            return;
        }
        int i4 = length - 1;
        double d4 = dArr2[i4];
        if (d2 >= d4) {
            t(d4, dArr);
            while (i2 < length2) {
                fArr[i2] = (float) (((d2 - dArr2[i4]) * dArr[i2]) + dArr3[i4][i2]);
                i2++;
            }
            return;
        }
        int i5 = 0;
        while (i5 < length - 1) {
            if (d2 == dArr2[i5]) {
                for (int i6 = 0; i6 < length2; i6++) {
                    fArr[i6] = (float) dArr3[i5][i6];
                }
            }
            int i7 = i5 + 1;
            double d5 = dArr2[i7];
            if (d2 < d5) {
                double d6 = dArr2[i5];
                double d7 = (d2 - d6) / (d5 - d6);
                while (i2 < length2) {
                    fArr[i2] = (float) ((dArr3[i7][i2] * d7) + ((1.0d - d7) * dArr3[i5][i2]));
                    i2++;
                }
                return;
            }
            i5 = i7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r4
  0x000f: PHI (r4v6 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final void t(double d2, double[] dArr) {
        double[] dArr2 = this.f9041c;
        int length = dArr2.length;
        double[][] dArr3 = this.f9042d;
        int length2 = dArr3[0].length;
        double d3 = dArr2[0];
        if (d2 <= d3) {
            d2 = d3;
        } else {
            d3 = dArr2[length - 1];
            if (d2 >= d3) {
                d2 = d3;
            }
        }
        int i2 = 0;
        while (i2 < length - 1) {
            int i3 = i2 + 1;
            double d4 = dArr2[i3];
            if (d2 <= d4) {
                double d5 = d4 - dArr2[i2];
                for (int i4 = 0; i4 < length2; i4++) {
                    dArr[i4] = (dArr3[i3][i4] - dArr3[i2][i4]) / d5;
                }
                return;
            }
            i2 = i3;
        }
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final double[] v() {
        return this.f9041c;
    }
}
