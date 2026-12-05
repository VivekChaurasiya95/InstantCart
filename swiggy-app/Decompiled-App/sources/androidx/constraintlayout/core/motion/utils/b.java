package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends in.swiggy.android.widget.list.unserviceable.restaurant.di.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double[] f9018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a[] f9019d;

    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.constraintlayout.core.motion.utils.b, java.lang.Object] */
    public b(int[] iArr, double[] dArr, double[][] dArr2) {
        boolean z;
        int i2;
        double[] dArr3;
        double[] dArr4 = dArr;
        ?? obj = new Object();
        obj.f9018c = dArr4;
        int i3 = 1;
        obj.f9019d = new a[dArr4.length - 1];
        char c2 = 0;
        int i4 = 0;
        int i5 = 1;
        int i6 = 1;
        b bVar = obj;
        while (true) {
            a[] aVarArr = bVar.f9019d;
            if (i4 >= aVarArr.length) {
                return;
            }
            int i7 = iArr[i4];
            if (i7 == 0) {
                i6 = 3;
            } else if (i7 == i3) {
                i5 = i3;
                i6 = i5;
            } else {
                if (i7 != 2) {
                    if (i7 == 3) {
                        if (i5 != i3) {
                            i5 = i3;
                        }
                        i6 = i5;
                    } else if (i7 == 4) {
                        i6 = 4;
                    } else if (i7 == 5) {
                        i6 = 5;
                    }
                }
                i5 = 2;
                i6 = i5;
            }
            double d2 = dArr4[i4];
            int i8 = i4 + 1;
            double d3 = dArr4[i8];
            double[] dArr5 = dArr2[i4];
            double d4 = dArr5[c2];
            int i9 = i3;
            int i10 = i4;
            double d5 = dArr5[i9];
            double[] dArr6 = dArr2[i8];
            boolean z2 = c2;
            double d6 = dArr6[z2 ? 1 : 0];
            double d7 = dArr6[i9];
            a aVar = new a();
            aVar.r = z2;
            int i11 = i5;
            double d8 = d6 - d4;
            double d9 = d7 - d5;
            boolean z3 = i9;
            if (i6 != z3) {
                if (i6 == 4) {
                    aVar.q = d9 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                } else if (i6 != 5) {
                    aVar.q = false;
                } else {
                    aVar.q = d9 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                }
                z = true;
            } else {
                aVar.q = z3;
                z = z3;
            }
            aVar.f9007c = r16;
            aVar.f9008d = d3;
            double d10 = d3 - d2;
            double d11 = 1.0d / d10;
            aVar.f9013i = d11;
            if (3 == i6) {
                aVar.r = z;
            }
            if (aVar.r || Math.abs(d8) < 0.001d || Math.abs(d9) < 0.001d) {
                i2 = 1;
                aVar.r = true;
                aVar.f9009e = d4;
                aVar.f9010f = d6;
                aVar.f9011g = d5;
                aVar.f9012h = d7;
                double dHypot = Math.hypot(d9, d8);
                aVar.b = dHypot;
                aVar.n = dHypot * d11;
                aVar.f9016l = d8 / d10;
                aVar.f9017m = d9 / d10;
            } else {
                double[] dArr7 = new double[101];
                aVar.f9006a = dArr7;
                boolean z4 = aVar.q;
                aVar.f9014j = ((double) (z4 ? -1 : 1)) * d8;
                aVar.f9015k = ((double) (z4 ? 1 : -1)) * d9;
                aVar.f9016l = z4 ? d6 : d4;
                aVar.f9017m = z4 ? d5 : d7;
                double d12 = d5 - d7;
                double dHypot2 = 0.0d;
                double d13 = 0.0d;
                double d14 = 0.0d;
                int i12 = 0;
                while (true) {
                    dArr3 = a.s;
                    if (i12 >= 91) {
                        break;
                    }
                    double d15 = d14;
                    double radians = Math.toRadians((((double) i12) * 90.0d) / 90.0d);
                    double dSin = Math.sin(radians) * d8;
                    double dCos = Math.cos(radians) * d12;
                    if (i12 > 0) {
                        dHypot2 += Math.hypot(dSin - d13, dCos - d15);
                        dArr3[i12] = dHypot2;
                    }
                    i12++;
                    d14 = dCos;
                    d13 = dSin;
                    dArr7 = dArr7;
                }
                double[] dArr8 = dArr7;
                aVar.b = dHypot2;
                for (int i13 = 0; i13 < 91; i13++) {
                    dArr3[i13] = dArr3[i13] / dHypot2;
                }
                for (int i14 = 0; i14 < 101; i14++) {
                    double d16 = ((double) i14) / 100.0d;
                    int iBinarySearch = Arrays.binarySearch(dArr3, d16);
                    if (iBinarySearch >= 0) {
                        dArr8[i14] = ((double) iBinarySearch) / 90.0d;
                    } else if (iBinarySearch == -1) {
                        dArr8[i14] = 0.0d;
                    } else {
                        int i15 = -iBinarySearch;
                        int i16 = i15 - 2;
                        double d17 = dArr3[i16];
                        dArr8[i14] = (((d16 - d17) / (dArr3[i15 - 1] - d17)) + ((double) i16)) / 90.0d;
                    }
                }
                aVar.n = aVar.b * aVar.f9013i;
                i2 = 1;
            }
            aVarArr[i10] = aVar;
            bVar = this;
            dArr4 = dArr;
            i3 = i2;
            i4 = i8;
            i5 = i11;
            c2 = 0;
        }
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final double q(double d2) {
        a[] aVarArr = this.f9019d;
        a aVar = aVarArr[0];
        double d3 = aVar.f9007c;
        if (d2 < d3) {
            double d4 = d2 - d3;
            if (aVar.r) {
                return (d4 * aVarArr[0].f9016l) + aVar.c(d3);
            }
            aVar.g(d3);
            return (aVarArr[0].a() * d4) + aVarArr[0].e();
        }
        if (d2 > aVarArr[aVarArr.length - 1].f9008d) {
            double d5 = aVarArr[aVarArr.length - 1].f9008d;
            double d6 = d2 - d5;
            int length = aVarArr.length - 1;
            return (d6 * aVarArr[length].f9016l) + aVarArr[length].c(d5);
        }
        for (int i2 = 0; i2 < aVarArr.length; i2++) {
            a aVar2 = aVarArr[i2];
            if (d2 <= aVar2.f9008d) {
                if (aVar2.r) {
                    return aVar2.c(d2);
                }
                aVar2.g(d2);
                return aVarArr[i2].e();
            }
        }
        return Double.NaN;
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final void r(double d2, double[] dArr) {
        a[] aVarArr = this.f9019d;
        a aVar = aVarArr[0];
        double d3 = aVar.f9007c;
        if (d2 < d3) {
            double d4 = d2 - d3;
            if (aVar.r) {
                double dC = aVar.c(d3);
                a aVar2 = aVarArr[0];
                dArr[0] = (aVar2.f9016l * d4) + dC;
                dArr[1] = (d4 * aVarArr[0].f9017m) + aVar2.d(d3);
                return;
            }
            aVar.g(d3);
            dArr[0] = (aVarArr[0].a() * d4) + aVarArr[0].e();
            dArr[1] = (aVarArr[0].b() * d4) + aVarArr[0].f();
            return;
        }
        if (d2 <= aVarArr[aVarArr.length - 1].f9008d) {
            for (int i2 = 0; i2 < aVarArr.length; i2++) {
                a aVar3 = aVarArr[i2];
                if (d2 <= aVar3.f9008d) {
                    if (aVar3.r) {
                        dArr[0] = aVar3.c(d2);
                        dArr[1] = aVarArr[i2].d(d2);
                        return;
                    } else {
                        aVar3.g(d2);
                        dArr[0] = aVarArr[i2].e();
                        dArr[1] = aVarArr[i2].f();
                        return;
                    }
                }
            }
            return;
        }
        double d5 = aVarArr[aVarArr.length - 1].f9008d;
        double d6 = d2 - d5;
        int length = aVarArr.length - 1;
        a aVar4 = aVarArr[length];
        if (aVar4.r) {
            double dC2 = aVar4.c(d5);
            a aVar5 = aVarArr[length];
            dArr[0] = (aVar5.f9016l * d6) + dC2;
            dArr[1] = (d6 * aVarArr[length].f9017m) + aVar5.d(d5);
            return;
        }
        aVar4.g(d2);
        dArr[0] = (aVarArr[length].a() * d6) + aVarArr[length].e();
        dArr[1] = (aVarArr[length].b() * d6) + aVarArr[length].f();
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final void s(double d2, float[] fArr) {
        a[] aVarArr = this.f9019d;
        a aVar = aVarArr[0];
        double d3 = aVar.f9007c;
        if (d2 < d3) {
            double d4 = d2 - d3;
            if (aVar.r) {
                double dC = aVar.c(d3);
                a aVar2 = aVarArr[0];
                fArr[0] = (float) ((aVar2.f9016l * d4) + dC);
                fArr[1] = (float) ((d4 * aVarArr[0].f9017m) + aVar2.d(d3));
                return;
            }
            aVar.g(d3);
            fArr[0] = (float) ((aVarArr[0].a() * d4) + aVarArr[0].e());
            fArr[1] = (float) ((aVarArr[0].b() * d4) + aVarArr[0].f());
            return;
        }
        if (d2 <= aVarArr[aVarArr.length - 1].f9008d) {
            for (int i2 = 0; i2 < aVarArr.length; i2++) {
                a aVar3 = aVarArr[i2];
                if (d2 <= aVar3.f9008d) {
                    if (aVar3.r) {
                        fArr[0] = (float) aVar3.c(d2);
                        fArr[1] = (float) aVarArr[i2].d(d2);
                        return;
                    } else {
                        aVar3.g(d2);
                        fArr[0] = (float) aVarArr[i2].e();
                        fArr[1] = (float) aVarArr[i2].f();
                        return;
                    }
                }
            }
            return;
        }
        double d5 = aVarArr[aVarArr.length - 1].f9008d;
        double d6 = d2 - d5;
        int length = aVarArr.length - 1;
        a aVar4 = aVarArr[length];
        if (!aVar4.r) {
            aVar4.g(d2);
            fArr[0] = (float) aVarArr[length].e();
            fArr[1] = (float) aVarArr[length].f();
        } else {
            double dC2 = aVar4.c(d5);
            a aVar5 = aVarArr[length];
            fArr[0] = (float) ((aVar5.f9016l * d6) + dC2);
            fArr[1] = (float) ((d6 * aVarArr[length].f9017m) + aVar5.d(d5));
        }
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final void t(double d2, double[] dArr) {
        a[] aVarArr = this.f9019d;
        double d3 = aVarArr[0].f9007c;
        if (d2 < d3) {
            d2 = d3;
        } else if (d2 > aVarArr[aVarArr.length - 1].f9008d) {
            d2 = aVarArr[aVarArr.length - 1].f9008d;
        }
        for (int i2 = 0; i2 < aVarArr.length; i2++) {
            a aVar = aVarArr[i2];
            if (d2 <= aVar.f9008d) {
                if (aVar.r) {
                    dArr[0] = aVar.f9016l;
                    dArr[1] = aVar.f9017m;
                    return;
                } else {
                    aVar.g(d2);
                    dArr[0] = aVarArr[i2].a();
                    dArr[1] = aVarArr[i2].b();
                    return;
                }
            }
        }
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final double[] v() {
        return this.f9018c;
    }
}
