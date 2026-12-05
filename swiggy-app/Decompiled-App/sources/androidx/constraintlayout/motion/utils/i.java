package androidx.constraintlayout.motion.utils;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseArray f9213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f9214g;

    @Override // androidx.constraintlayout.motion.utils.l
    public final void b(float f2, int i2) {
        throw new RuntimeException("call of custom attribute setPoint");
    }

    @Override // androidx.constraintlayout.motion.utils.l
    public final void c(View view, float f2) {
        this.f9216a.s(f2, this.f9214g);
        com.facebook.appevents.ml.g.N((androidx.constraintlayout.widget.a) this.f9213f.valueAt(0), view, this.f9214g);
    }

    @Override // androidx.constraintlayout.motion.utils.l
    public final void d(int i2) {
        SparseArray sparseArray = this.f9213f;
        int size = sparseArray.size();
        int iC = ((androidx.constraintlayout.widget.a) sparseArray.valueAt(0)).c();
        double[] dArr = new double[size];
        this.f9214g = new float[iC];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iC);
        for (int i3 = 0; i3 < size; i3++) {
            int iKeyAt = sparseArray.keyAt(i3);
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) sparseArray.valueAt(i3);
            dArr[i3] = ((double) iKeyAt) * 0.01d;
            aVar.b(this.f9214g);
            int i4 = 0;
            while (true) {
                float[] fArr = this.f9214g;
                if (i4 < fArr.length) {
                    dArr2[i3][i4] = fArr[i4];
                    i4++;
                }
            }
        }
        this.f9216a = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.o(i2, dArr, dArr2);
    }
}
