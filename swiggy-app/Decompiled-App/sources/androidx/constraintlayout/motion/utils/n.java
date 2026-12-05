package androidx.constraintlayout.motion.utils;

import android.util.SparseArray;
import android.view.View;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f9221k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SparseArray f9222l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SparseArray f9223m;
    public float[] n;

    @Override // androidx.constraintlayout.motion.utils.q
    public final void c(float f2, float f3, float f4, int i2, int i3) {
        throw new RuntimeException("Wrong call for custom attribute");
    }

    @Override // androidx.constraintlayout.motion.utils.q
    public final boolean d(float f2, long j2, View view, androidx.constraintlayout.core.motion.utils.e eVar) {
        this.f9225a.s(f2, this.n);
        float[] fArr = this.n;
        float f3 = fArr[fArr.length - 2];
        float f4 = fArr[fArr.length - 1];
        long j3 = j2 - this.f9232i;
        if (Float.isNaN(this.f9233j)) {
            float fC = eVar.c(view, this.f9221k);
            this.f9233j = fC;
            if (Float.isNaN(fC)) {
                this.f9233j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
        }
        float f5 = (float) ((((j3 * 1.0E-9d) * ((double) f3)) + ((double) this.f9233j)) % 1.0d);
        this.f9233j = f5;
        this.f9232i = j2;
        float fA = a(f5);
        this.f9231h = false;
        int i2 = 0;
        while (true) {
            float[] fArr2 = this.f9230g;
            if (i2 >= fArr2.length) {
                break;
            }
            boolean z = this.f9231h;
            float f6 = this.n[i2];
            this.f9231h = z | (((double) f6) != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            fArr2[i2] = (f6 * fA) + f4;
            i2++;
        }
        com.facebook.appevents.ml.g.N((androidx.constraintlayout.widget.a) this.f9222l.valueAt(0), view, this.f9230g);
        if (f3 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            this.f9231h = true;
        }
        return this.f9231h;
    }

    @Override // androidx.constraintlayout.motion.utils.q
    public final void e(int i2) {
        SparseArray sparseArray = this.f9222l;
        int size = sparseArray.size();
        int iC = ((androidx.constraintlayout.widget.a) sparseArray.valueAt(0)).c();
        double[] dArr = new double[size];
        int i3 = iC + 2;
        this.n = new float[i3];
        this.f9230g = new float[iC];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i3);
        for (int i4 = 0; i4 < size; i4++) {
            int iKeyAt = sparseArray.keyAt(i4);
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) sparseArray.valueAt(i4);
            float[] fArr = (float[]) this.f9223m.valueAt(i4);
            dArr[i4] = ((double) iKeyAt) * 0.01d;
            aVar.b(this.n);
            int i5 = 0;
            while (true) {
                float[] fArr2 = this.n;
                if (i5 < fArr2.length) {
                    dArr2[i4][i5] = fArr2[i5];
                    i5++;
                }
            }
            double[] dArr3 = dArr2[i4];
            dArr3[iC] = fArr[0];
            dArr3[iC + 1] = fArr[1];
        }
        this.f9225a = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.o(i2, dArr, dArr2);
    }
}
