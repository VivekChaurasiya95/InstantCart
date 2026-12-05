package androidx.compose.animation.core;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2618a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f2622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f2623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f2626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f2627k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f2628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f2629m;
    public final float n;
    public final float o;
    public final boolean p;
    public final float q;
    public final float r;

    public q(int i2, float f2, float f3, float f4, float f5, float f6, float f7) {
        boolean z;
        int i3;
        float[] fArr;
        this.f2618a = f2;
        this.b = f3;
        this.f2619c = f4;
        this.f2620d = f5;
        this.f2621e = f6;
        this.f2622f = f7;
        float f8 = f6 - f4;
        float f9 = f7 - f5;
        int i4 = 1;
        boolean z2 = i2 == 1 || (i2 == 4 ? f9 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : !(i2 != 5 || f9 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        float f10 = z2 ? -1.0f : 1.0f;
        this.f2629m = f10;
        float f11 = 1.0f / (f3 - f2);
        this.f2627k = f11;
        float[] fArr2 = new float[101];
        this.f2626j = fArr2;
        boolean z3 = i2 == 3;
        if (z3 || Math.abs(f8) < 0.001f || Math.abs(f9) < 0.001f) {
            float fHypot = (float) Math.hypot(f9, f8);
            this.f2623g = fHypot;
            this.f2628l = fHypot * f11;
            this.q = f8 * f11;
            this.r = f9 * f11;
            this.n = Float.NaN;
            this.o = Float.NaN;
            z = true;
        } else {
            this.n = f8 * f10;
            this.o = f9 * (-f10);
            this.q = z2 ? f6 : f4;
            this.r = z2 ? f5 : f7;
            float f12 = f6 - f4;
            float f13 = f5 - f7;
            float f14 = f13;
            float fHypot2 = 0.0f;
            float f15 = 0.0f;
            int i5 = 1;
            while (true) {
                double d2 = (float) (((((double) i5) * 90.0d) / 90.0d) * 0.017453292519943295d);
                i3 = i4;
                float fSin = ((float) Math.sin(d2)) * f12;
                float fCos = ((float) Math.cos(d2)) * f13;
                fHypot2 += (float) Math.hypot(fSin - f15, fCos - f14);
                fArr = r.f2641a;
                fArr[i5] = fHypot2;
                if (i5 == 90) {
                    break;
                }
                i5++;
                f15 = fSin;
                f14 = fCos;
                i4 = i3;
            }
            this.f2623g = fHypot2;
            int i6 = i3;
            while (true) {
                fArr[i6] = fArr[i6] / fHypot2;
                if (i6 == 90) {
                    break;
                } else {
                    i6++;
                }
            }
            int length = fArr2.length;
            for (int i7 = 0; i7 < length; i7++) {
                float f16 = i7 / 100.0f;
                int iBinarySearch = Arrays.binarySearch(fArr, 0, 91, f16);
                if (iBinarySearch >= 0) {
                    fArr2[i7] = iBinarySearch / 90.0f;
                } else if (iBinarySearch == -1) {
                    fArr2[i7] = 0.0f;
                } else {
                    int i8 = -iBinarySearch;
                    int i9 = i8 - 2;
                    float f17 = i9;
                    float f18 = fArr[i9];
                    fArr2[i7] = (((f16 - f18) / (fArr[i8 - i3] - f18)) + f17) / 90.0f;
                }
            }
            this.f2628l = this.f2623g * this.f2627k;
            z = z3;
        }
        this.p = z;
    }

    public final float a() {
        float f2 = this.n * this.f2625i;
        return f2 * this.f2629m * (this.f2628l / ((float) Math.hypot(f2, (-this.o) * this.f2624h)));
    }

    public final float b() {
        float f2 = this.n * this.f2625i;
        float f3 = (-this.o) * this.f2624h;
        return f3 * this.f2629m * (this.f2628l / ((float) Math.hypot(f2, f3)));
    }

    public final void c(float f2) {
        float f3 = (this.f2629m == -1.0f ? this.b - f2 : f2 - this.f2618a) * this.f2627k;
        float fA = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fA = 1.0f;
            if (f3 < 1.0f) {
                float f4 = f3 * 100.0f;
                int i2 = (int) f4;
                float[] fArr = this.f2626j;
                float f5 = fArr[i2];
                fA = androidx.appcompat.widget.a1.a(fArr[i2 + 1], f5, f4 - i2, f5);
            }
        }
        double d2 = fA * 1.5707964f;
        this.f2624h = (float) Math.sin(d2);
        this.f2625i = (float) Math.cos(d2);
    }
}
