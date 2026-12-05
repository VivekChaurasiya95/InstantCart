package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9059a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f9068k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9069l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9070m;
    public float n;

    @Override // androidx.constraintlayout.core.motion.utils.m
    public final float a() {
        boolean z = this.f9068k;
        float fC = c(this.n);
        return z ? -fC : fC;
    }

    @Override // androidx.constraintlayout.core.motion.utils.m
    public final boolean b() {
        return a() < 1.0E-5f && Math.abs(this.f9066i - this.f9070m) < 1.0E-5f;
    }

    public final float c(float f2) {
        float f3 = this.f9061d;
        if (f2 <= f3) {
            float f4 = this.f9059a;
            return (((this.b - f4) * f2) / f3) + f4;
        }
        int i2 = this.f9067j;
        if (i2 == 1) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float f5 = f2 - f3;
        float f6 = this.f9062e;
        if (f5 < f6) {
            float f7 = this.b;
            return (((this.f9060c - f7) * f5) / f6) + f7;
        }
        if (i2 == 2) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float f8 = f5 - f6;
        float f9 = this.f9063f;
        if (f8 >= f9) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float f10 = this.f9060c;
        return f10 - ((f8 * f10) / f9);
    }

    public final void d(float f2, float f3, float f4, float f5, float f6) {
        this.f9066i = f3;
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = 1.0E-4f;
        }
        float f7 = f2 / f4;
        float f8 = (f7 * f2) / 2.0f;
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float fSqrt = (float) Math.sqrt((f3 - ((((-f2) / f4) * f2) / 2.0f)) * f4);
            if (fSqrt < f5) {
                this.f9067j = 2;
                this.f9059a = f2;
                this.b = fSqrt;
                this.f9060c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float f9 = (fSqrt - f2) / f4;
                this.f9061d = f9;
                this.f9062e = fSqrt / f4;
                this.f9064g = ((f2 + fSqrt) * f9) / 2.0f;
                this.f9065h = f3;
                this.f9066i = f3;
                return;
            }
            this.f9067j = 3;
            this.f9059a = f2;
            this.b = f5;
            this.f9060c = f5;
            float f10 = (f5 - f2) / f4;
            this.f9061d = f10;
            float f11 = f5 / f4;
            this.f9063f = f11;
            float f12 = ((f2 + f5) * f10) / 2.0f;
            float f13 = (f11 * f5) / 2.0f;
            this.f9062e = ((f3 - f12) - f13) / f5;
            this.f9064g = f12;
            this.f9065h = f3 - f13;
            this.f9066i = f3;
            return;
        }
        if (f8 >= f3) {
            this.f9067j = 1;
            this.f9059a = f2;
            this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.f9064g = f3;
            this.f9061d = (2.0f * f3) / f2;
            return;
        }
        float f14 = f3 - f8;
        float f15 = f14 / f2;
        if (f15 + f7 < f6) {
            this.f9067j = 2;
            this.f9059a = f2;
            this.b = f2;
            this.f9060c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.f9064g = f14;
            this.f9065h = f3;
            this.f9061d = f15;
            this.f9062e = f7;
            return;
        }
        float fSqrt2 = (float) Math.sqrt(((f2 * f2) / 2.0f) + (f4 * f3));
        float f16 = (fSqrt2 - f2) / f4;
        this.f9061d = f16;
        float f17 = fSqrt2 / f4;
        this.f9062e = f17;
        if (fSqrt2 < f5) {
            this.f9067j = 2;
            this.f9059a = f2;
            this.b = fSqrt2;
            this.f9060c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.f9061d = f16;
            this.f9062e = f17;
            this.f9064g = ((f2 + fSqrt2) * f16) / 2.0f;
            this.f9065h = f3;
            return;
        }
        this.f9067j = 3;
        this.f9059a = f2;
        this.b = f5;
        this.f9060c = f5;
        float f18 = (f5 - f2) / f4;
        this.f9061d = f18;
        float f19 = f5 / f4;
        this.f9063f = f19;
        float f20 = ((f2 + f5) * f18) / 2.0f;
        float f21 = (f19 * f5) / 2.0f;
        this.f9062e = ((f3 - f20) - f21) / f5;
        this.f9064g = f20;
        this.f9065h = f3 - f21;
        this.f9066i = f3;
    }

    @Override // androidx.constraintlayout.core.motion.utils.m
    public final float getInterpolation(float f2) {
        float f3;
        float f4 = this.f9061d;
        if (f2 <= f4) {
            float f5 = this.f9059a;
            f3 = ((((this.b - f5) * f2) * f2) / (f4 * 2.0f)) + (f5 * f2);
        } else {
            int i2 = this.f9067j;
            if (i2 == 1) {
                f3 = this.f9064g;
            } else {
                float f6 = f2 - f4;
                float f7 = this.f9062e;
                if (f6 < f7) {
                    float f8 = this.f9064g;
                    float f9 = this.b;
                    f3 = ((((this.f9060c - f9) * f6) * f6) / (f7 * 2.0f)) + (f9 * f6) + f8;
                } else if (i2 == 2) {
                    f3 = this.f9065h;
                } else {
                    float f10 = f6 - f7;
                    float f11 = this.f9063f;
                    if (f10 <= f11) {
                        float f12 = this.f9065h;
                        float f13 = this.f9060c * f10;
                        f3 = (f12 + f13) - ((f13 * f10) / (f11 * 2.0f));
                    } else {
                        f3 = this.f9066i;
                    }
                }
            }
        }
        this.f9070m = f3;
        this.n = f2;
        boolean z = this.f9068k;
        float f14 = this.f9069l;
        return z ? f14 - f3 : f14 + f3;
    }
}
