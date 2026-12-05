package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends in.swiggy.android.widget.list.unserviceable.restaurant.di.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f9020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double[] f9021d;

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final double q(double d2) {
        return this.f9021d[0];
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final void r(double d2, double[] dArr) {
        double[] dArr2 = this.f9021d;
        System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final void s(double d2, float[] fArr) {
        int i2 = 0;
        while (true) {
            double[] dArr = this.f9021d;
            if (i2 >= dArr.length) {
                return;
            }
            fArr[i2] = (float) dArr[i2];
            i2++;
        }
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final void t(double d2, double[] dArr) {
        for (int i2 = 0; i2 < this.f9021d.length; i2++) {
            dArr[i2] = 0.0d;
        }
    }

    @Override // in.swiggy.android.widget.list.unserviceable.restaurant.di.b
    public final double[] v() {
        return new double[]{this.f9020c};
    }
}
