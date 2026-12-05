package androidx.constraintlayout.motion.utils;

import android.view.View;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget.list.unserviceable.restaurant.di.b f9225a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9229f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9232i;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f9226c = new int[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[][] f9227d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f9230g = new float[3];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9231h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9233j = Float.NaN;

    public final float a(float f2) {
        switch (this.b) {
            case 1:
                return Math.signum(f2 * 6.2831855f);
            case 2:
                return 1.0f - Math.abs(f2);
            case 3:
                return (((f2 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                return 1.0f - (((f2 * 2.0f) + 1.0f) % 2.0f);
            case 5:
                return (float) Math.cos(f2 * 6.2831855f);
            case 6:
                float fAbs = 1.0f - Math.abs(((f2 * 4.0f) % 4.0f) - 2.0f);
                return 1.0f - (fAbs * fAbs);
            default:
                return (float) Math.sin(f2 * 6.2831855f);
        }
    }

    public final float b(float f2, long j2, View view, androidx.constraintlayout.core.motion.utils.e eVar) {
        this.f9225a.s(f2, this.f9230g);
        float[] fArr = this.f9230g;
        boolean z = true;
        float f3 = fArr[1];
        if (f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            this.f9231h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f9233j)) {
            float fC = eVar.c(view, this.f9229f);
            this.f9233j = fC;
            if (Float.isNaN(fC)) {
                this.f9233j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
        }
        float f4 = (float) (((((j2 - this.f9232i) * 1.0E-9d) * ((double) f3)) + ((double) this.f9233j)) % 1.0d);
        this.f9233j = f4;
        String str = this.f9229f;
        HashMap map = (HashMap) eVar.b;
        if (map.containsKey(view)) {
            HashMap map2 = (HashMap) map.get(view);
            if (map2 == null) {
                map2 = new HashMap();
            }
            if (map2.containsKey(str)) {
                float[] fArrCopyOf = (float[]) map2.get(str);
                if (fArrCopyOf == null) {
                    fArrCopyOf = new float[0];
                }
                if (fArrCopyOf.length <= 0) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, 1);
                }
                fArrCopyOf[0] = f4;
                map2.put(str, fArrCopyOf);
            } else {
                map2.put(str, new float[]{f4});
                map.put(view, map2);
            }
        } else {
            HashMap map3 = new HashMap();
            map3.put(str, new float[]{f4});
            map.put(view, map3);
        }
        this.f9232i = j2;
        float f5 = this.f9230g[0];
        float fA = (a(this.f9233j) * f5) + this.f9230g[2];
        if (f5 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            z = false;
        }
        this.f9231h = z;
        return fA;
    }

    public void c(float f2, float f3, float f4, int i2, int i3) {
        int[] iArr = this.f9226c;
        int i4 = this.f9228e;
        iArr[i4] = i2;
        float[] fArr = this.f9227d[i4];
        fArr[0] = f2;
        fArr[1] = f3;
        fArr[2] = f4;
        this.b = Math.max(this.b, i3);
        this.f9228e++;
    }

    public abstract boolean d(float f2, long j2, View view, androidx.constraintlayout.core.motion.utils.e eVar);

    public void e(int i2) {
        float[][] fArr = this.f9227d;
        int[] iArr = this.f9226c;
        int i3 = this.f9228e;
        if (i3 == 0) {
            System.err.println("Error no points added to " + this.f9229f);
            return;
        }
        int[] iArr2 = new int[iArr.length + 10];
        iArr2[0] = i3 - 1;
        iArr2[1] = 0;
        int i4 = 2;
        while (i4 > 0) {
            int i5 = i4 - 1;
            int i6 = iArr2[i5];
            int i7 = i4 - 2;
            int i8 = iArr2[i7];
            if (i6 < i8) {
                int i9 = iArr[i8];
                int i10 = i6;
                int i11 = i10;
                while (i10 < i8) {
                    int i12 = iArr[i10];
                    if (i12 <= i9) {
                        int i13 = iArr[i11];
                        iArr[i11] = i12;
                        iArr[i10] = i13;
                        float[] fArr2 = fArr[i11];
                        fArr[i11] = fArr[i10];
                        fArr[i10] = fArr2;
                        i11++;
                    }
                    i10++;
                }
                int i14 = iArr[i11];
                iArr[i11] = iArr[i8];
                iArr[i8] = i14;
                float[] fArr3 = fArr[i11];
                fArr[i11] = fArr[i8];
                fArr[i8] = fArr3;
                iArr2[i7] = i11 - 1;
                iArr2[i5] = i6;
                int i15 = i4 + 1;
                iArr2[i4] = i8;
                i4 += 2;
                iArr2[i15] = i11 + 1;
            } else {
                i4 = i7;
            }
        }
        int i16 = 0;
        for (int i17 = 1; i17 < iArr.length; i17++) {
            if (iArr[i17] != iArr[i17 - 1]) {
                i16++;
            }
        }
        if (i16 == 0) {
            i16 = 1;
        }
        double[] dArr = new double[i16];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i16, 3);
        int i18 = 0;
        for (int i19 = 0; i19 < this.f9228e; i19++) {
            if (i19 <= 0 || iArr[i19] != iArr[i19 - 1]) {
                dArr[i18] = ((double) iArr[i19]) * 0.01d;
                double[] dArr3 = dArr2[i18];
                float[] fArr4 = fArr[i19];
                dArr3[0] = fArr4[0];
                dArr3[1] = fArr4[1];
                dArr3[2] = fArr4[2];
                i18++;
            }
        }
        this.f9225a = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.o(i2, dArr, dArr2);
    }

    public final String toString() {
        String string = this.f9229f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i2 = 0; i2 < this.f9228e; i2++) {
            StringBuilder sbZ = androidx.camera.camera2.internal.l.z(string, "[");
            sbZ.append(this.f9226c[i2]);
            sbZ.append(" , ");
            sbZ.append(decimalFormat.format(this.f9227d[i2]));
            sbZ.append("] ");
            string = sbZ.toString();
        }
        return string;
    }
}
