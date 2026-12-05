package androidx.constraintlayout.core;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8992a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8995e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SolverVariable$Type f8999i;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8993c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8994d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8996f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f8997g = new float[9];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f8998h = new float[9];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b[] f9000j = new b[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9001k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9002l = 0;

    public g(SolverVariable$Type solverVariable$Type) {
        this.f8999i = solverVariable$Type;
    }

    public final void a(b bVar) {
        int i2 = 0;
        while (true) {
            int i3 = this.f9001k;
            b[] bVarArr = this.f9000j;
            if (i2 >= i3) {
                if (i3 >= bVarArr.length) {
                    this.f9000j = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f9000j;
                int i4 = this.f9001k;
                bVarArr2[i4] = bVar;
                this.f9001k = i4 + 1;
                return;
            }
            if (bVarArr[i2] == bVar) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void b(b bVar) {
        int i2 = this.f9001k;
        int i3 = 0;
        while (i3 < i2) {
            if (this.f9000j[i3] == bVar) {
                while (i3 < i2 - 1) {
                    b[] bVarArr = this.f9000j;
                    int i4 = i3 + 1;
                    bVarArr[i3] = bVarArr[i4];
                    i3 = i4;
                }
                this.f9001k--;
                return;
            }
            i3++;
        }
    }

    public final void c() {
        this.f8999i = SolverVariable$Type.UNKNOWN;
        this.f8994d = 0;
        this.b = -1;
        this.f8993c = -1;
        this.f8995e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f8996f = false;
        int i2 = this.f9001k;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f9000j[i3] = null;
        }
        this.f9001k = 0;
        this.f9002l = 0;
        this.f8992a = false;
        Arrays.fill(this.f8998h, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.b - ((g) obj).b;
    }

    public final void d(c cVar, float f2) {
        this.f8995e = f2;
        this.f8996f = true;
        int i2 = this.f9001k;
        this.f8993c = -1;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f9000j[i3].h(cVar, this, false);
        }
        this.f9001k = 0;
    }

    public final void e(c cVar, b bVar) {
        int i2 = this.f9001k;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f9000j[i3].i(cVar, bVar, false);
        }
        this.f9001k = 0;
    }

    public final String toString() {
        return "" + this.b;
    }
}
