package androidx.constraintlayout.motion.utils;

import android.view.View;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.f f9207a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9208c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9209d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9210e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f9211f = new ArrayList();

    public static g b(String str) {
        if (str.startsWith("CUSTOM")) {
            d dVar = new d();
            dVar.f9204g = new float[1];
            return dVar;
        }
        switch (str) {
            case "rotationX":
                return new c(3);
            case "rotationY":
                return new c(4);
            case "translationX":
                return new c(7);
            case "translationY":
                return new c(8);
            case "translationZ":
                return new c(9);
            case "progress":
                f fVar = new f();
                fVar.f9206g = false;
                return fVar;
            case "scaleX":
                return new c(5);
            case "scaleY":
                return new c(6);
            case "waveVariesBy":
                return new c(0);
            case "rotation":
                return new c(2);
            case "elevation":
                return new c(1);
            case "transitionPathRotate":
                return new e();
            case "alpha":
                return new c(0);
            case "waveOffset":
                return new c(0);
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:20:0x00af  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ec  */
    public final float a(float f2) {
        double d2;
        double d3;
        double dSignum;
        double dAbs;
        androidx.constraintlayout.core.motion.utils.f fVar = this.f9207a;
        in.swiggy.android.widget.list.unserviceable.restaurant.di.b bVar = (in.swiggy.android.widget.list.unserviceable.restaurant.di.b) fVar.f9036i;
        double[] dArr = (double[]) fVar.f9035h;
        char c2 = 2;
        if (bVar != null) {
            bVar.r(f2, dArr);
        } else {
            dArr[0] = ((float[]) fVar.f9032e)[0];
            dArr[1] = ((float[]) fVar.f9033f)[0];
            dArr[2] = ((float[]) fVar.f9030c)[0];
        }
        double[] dArr2 = (double[]) fVar.f9035h;
        double d4 = dArr2[0];
        double d5 = dArr2[1];
        androidx.camera.camera2.internal.concurrent.a aVar = (androidx.camera.camera2.internal.concurrent.a) fVar.b;
        double d6 = f2;
        aVar.getClass();
        double d7 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (d6 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            if (d6 >= 1.0d) {
                d7 = 1.0d;
            } else {
                int iBinarySearch = Arrays.binarySearch((double[]) aVar.f1042d, d6);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                float[] fArr = (float[]) aVar.f1041c;
                float f3 = fArr[iBinarySearch];
                int i2 = iBinarySearch - 1;
                float f4 = fArr[i2];
                c2 = 2;
                double[] dArr3 = (double[]) aVar.f1042d;
                double d8 = dArr3[iBinarySearch];
                double d9 = dArr3[i2];
                double d10 = ((double) (f3 - f4)) / (d8 - d9);
                d2 = 2.0d;
                d7 = ((((d6 * d6) - (d9 * d9)) * d10) / 2.0d) + ((d6 - d9) * (((double) f4) - (d10 * d9))) + ((double[]) aVar.f1043e)[i2];
            }
            d3 = d7 + d5;
            switch (aVar.b) {
                case 1:
                    dSignum = Math.signum(0.5d - (d3 % 1.0d));
                    break;
                case 2:
                    dAbs = Math.abs((((d3 * 4.0d) + 1.0d) % 4.0d) - d2);
                    dSignum = 1.0d - dAbs;
                    break;
                case 3:
                    dSignum = (((d3 * d2) + 1.0d) % d2) - 1.0d;
                    break;
                case 4:
                    dSignum = 1.0d - (((d3 * d2) + 1.0d) % d2);
                    break;
                case 5:
                    dSignum = Math.cos((d5 + d3) * 6.283185307179586d);
                    break;
                case 6:
                    double dAbs2 = 1.0d - Math.abs(((d3 * 4.0d) % 4.0d) - d2);
                    dAbs = dAbs2 * dAbs2;
                    dSignum = 1.0d - dAbs;
                    break;
                case 7:
                    dSignum = ((androidx.constraintlayout.core.motion.utils.i) aVar.f1044f).q(d3 % 1.0d);
                    break;
                default:
                    dSignum = Math.sin(6.283185307179586d * d3);
                    break;
            }
            return (float) ((dSignum * ((double[]) fVar.f9035h)[c2]) + d4);
        }
        d2 = 2.0d;
        d3 = d7 + d5;
        switch (aVar.b) {
            case 1:
                dSignum = Math.signum(0.5d - (d3 % 1.0d));
                break;
            case 2:
                dAbs = Math.abs((((d3 * 4.0d) + 1.0d) % 4.0d) - d2);
                dSignum = 1.0d - dAbs;
                break;
            case 3:
                dSignum = (((d3 * d2) + 1.0d) % d2) - 1.0d;
                break;
            case 4:
                dSignum = 1.0d - (((d3 * d2) + 1.0d) % d2);
                break;
            case 5:
                dSignum = Math.cos((d5 + d3) * 6.283185307179586d);
                break;
            case 6:
                double dAbs3 = 1.0d - Math.abs(((d3 * 4.0d) % 4.0d) - d2);
                dAbs = dAbs3 * dAbs3;
                dSignum = 1.0d - dAbs;
                break;
            case 7:
                dSignum = ((androidx.constraintlayout.core.motion.utils.i) aVar.f1044f).q(d3 % 1.0d);
                break;
            default:
                dSignum = Math.sin(6.283185307179586d * d3);
                break;
        }
        return (float) ((dSignum * ((double[]) fVar.f9035h)[c2]) + d4);
    }

    public abstract void d(View view, float f2);

    public final void e() {
        int i2;
        int i3;
        double d2;
        int i4;
        ArrayList<androidx.constraintlayout.core.motion.utils.g> arrayList = this.f9211f;
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        Collections.sort(arrayList, new androidx.compose.animation.graphics.vector.d(2));
        double[] dArr = new double[size];
        Class cls = Double.TYPE;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) cls, size, 3);
        int i5 = this.f9208c;
        String str = this.f9209d;
        androidx.constraintlayout.core.motion.utils.f fVar = new androidx.constraintlayout.core.motion.utils.f(0);
        androidx.camera.camera2.internal.concurrent.a aVar = new androidx.camera.camera2.internal.concurrent.a();
        aVar.f1041c = new float[0];
        aVar.f1042d = new double[0];
        fVar.b = aVar;
        aVar.b = i5;
        if (str != null) {
            double[] dArr3 = new double[str.length() / 2];
            int iIndexOf = str.indexOf(40) + 1;
            i3 = 0;
            i2 = 1;
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            int i6 = 0;
            d2 = 1.0d;
            while (iIndexOf2 != -1) {
                dArr3[i6] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
                iIndexOf = iIndexOf2 + 1;
                iIndexOf2 = str.indexOf(44, iIndexOf);
                i6++;
            }
            dArr3[i6] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
            double[] dArrCopyOf = Arrays.copyOf(dArr3, i6 + 1);
            int length = (dArrCopyOf.length * 3) - 2;
            int length2 = dArrCopyOf.length - 1;
            double d3 = 1.0d / ((double) length2);
            double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, 1);
            double[] dArr5 = new double[length];
            int i7 = 0;
            while (i7 < dArrCopyOf.length) {
                double d4 = dArrCopyOf[i7];
                int i8 = i7 + length2;
                dArr4[i8][0] = d4;
                double d5 = d3;
                double d6 = ((double) i7) * d5;
                dArr5[i8] = d6;
                if (i7 > 0) {
                    int i9 = (length2 * 2) + i7;
                    dArr4[i9][0] = d4 + 1.0d;
                    dArr5[i9] = d6 + 1.0d;
                    int i10 = i7 - 1;
                    dArr4[i10][0] = (d4 - 1.0d) - d5;
                    dArr5[i10] = (d6 - 1.0d) - d5;
                }
                i7++;
                d3 = d5;
            }
            aVar.f1044f = new androidx.constraintlayout.core.motion.utils.i(dArr5, dArr4);
        } else {
            i2 = 1;
            i3 = 0;
            d2 = 1.0d;
        }
        fVar.f9030c = new float[size];
        fVar.f9034g = new double[size];
        fVar.f9031d = new float[size];
        fVar.f9032e = new float[size];
        fVar.f9033f = new float[size];
        float[] fArr = new float[size];
        this.f9207a = fVar;
        int i11 = i3;
        for (androidx.constraintlayout.core.motion.utils.g gVar : arrayList) {
            float f2 = gVar.f9039d;
            dArr[i11] = ((double) f2) * 0.01d;
            double[] dArr6 = dArr2[i11];
            float f3 = gVar.b;
            dArr6[i3] = f3;
            float f4 = gVar.f9038c;
            dArr6[i2] = f4;
            float f5 = gVar.f9040e;
            dArr6[r4] = f5;
            androidx.constraintlayout.core.motion.utils.f fVar2 = this.f9207a;
            ((double[]) fVar2.f9034g)[i11] = ((double) gVar.f9037a) / 100.0d;
            ((float[]) fVar2.f9031d)[i11] = f2;
            ((float[]) fVar2.f9032e)[i11] = f4;
            ((float[]) fVar2.f9033f)[i11] = f5;
            ((float[]) fVar2.f9030c)[i11] = f3;
            i11++;
        }
        androidx.constraintlayout.core.motion.utils.f fVar3 = this.f9207a;
        float[] fArr2 = (float[]) fVar3.f9031d;
        androidx.camera.camera2.internal.concurrent.a aVar2 = (androidx.camera.camera2.internal.concurrent.a) fVar3.b;
        double[] dArr7 = (double[]) fVar3.f9034g;
        int length3 = dArr7.length;
        int[] iArr = new int[2];
        iArr[i2] = 3;
        iArr[i3] = length3;
        double[][] dArr8 = (double[][]) Array.newInstance((Class<?>) cls, iArr);
        float[] fArr3 = (float[]) fVar3.f9030c;
        fVar3.f9035h = new double[fArr3.length + 2];
        double[] dArr9 = new double[fArr3.length + 2];
        double d7 = dArr7[i3];
        double d8 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (d7 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            aVar2.c(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fArr2[i3]);
        }
        int length4 = dArr7.length - 1;
        if (dArr7[length4] < d2) {
            aVar2.c(d2, fArr2[length4]);
        }
        for (int i12 = i3; i12 < dArr8.length; i12++) {
            double[] dArr10 = dArr8[i12];
            dArr10[i3] = ((float[]) fVar3.f9032e)[i12];
            dArr10[i2] = ((float[]) fVar3.f9033f)[i12];
            dArr10[2] = fArr3[i12];
            aVar2.c(dArr7[i12], fArr2[i12]);
        }
        double d9 = 0.0d;
        int i13 = i3;
        while (true) {
            float[] fArr4 = (float[]) aVar2.f1041c;
            if (i13 >= fArr4.length) {
                break;
            }
            d9 += (double) fArr4[i13];
            i13++;
        }
        double d10 = 0.0d;
        int i14 = i2;
        while (true) {
            float[] fArr5 = (float[]) aVar2.f1041c;
            if (i14 >= fArr5.length) {
                break;
            }
            int i15 = i14 - 1;
            float f6 = (fArr5[i15] + fArr5[i14]) / 2.0f;
            double[] dArr11 = (double[]) aVar2.f1042d;
            d10 = ((dArr11[i14] - dArr11[i15]) * ((double) f6)) + d10;
            i14++;
        }
        int i16 = i3;
        while (true) {
            float[] fArr6 = (float[]) aVar2.f1041c;
            if (i16 >= fArr6.length) {
                break;
            }
            fArr6[i16] = fArr6[i16] * ((float) (d9 / d10));
            i16++;
            d8 = d8;
        }
        ((double[]) aVar2.f1043e)[i3] = d8;
        int i17 = i2;
        while (true) {
            float[] fArr7 = (float[]) aVar2.f1041c;
            if (i17 >= fArr7.length) {
                break;
            }
            int i18 = i17 - 1;
            float f7 = (fArr7[i18] + fArr7[i17]) / 2.0f;
            double[] dArr12 = (double[]) aVar2.f1042d;
            double d11 = dArr12[i17] - dArr12[i18];
            double[] dArr13 = (double[]) aVar2.f1043e;
            dArr13[i17] = (d11 * ((double) f7)) + dArr13[i18];
            i17++;
        }
        if (dArr7.length > i2) {
            i4 = i3;
            fVar3.f9036i = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.o(i4, dArr7, dArr8);
        } else {
            i4 = i3;
            fVar3.f9036i = null;
        }
        in.swiggy.android.widget.list.unserviceable.restaurant.di.b.o(i4, dArr, dArr2);
    }

    public final String toString() {
        String string = this.b;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (androidx.constraintlayout.core.motion.utils.g gVar : this.f9211f) {
            StringBuilder sbZ = androidx.camera.camera2.internal.l.z(string, "[");
            sbZ.append(gVar.f9037a);
            sbZ.append(" , ");
            sbZ.append(decimalFormat.format(gVar.b));
            sbZ.append("] ");
            string = sbZ.toString();
        }
        return string;
    }

    public void c(androidx.constraintlayout.widget.a aVar) {
    }
}
