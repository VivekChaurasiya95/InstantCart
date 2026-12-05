package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f9050a;
    public double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f9051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9057i;

    @Override // androidx.constraintlayout.core.motion.utils.m
    public final float a() {
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.constraintlayout.core.motion.utils.m
    public final boolean b() {
        double d2 = ((double) this.f9053e) - this.f9051c;
        double d3 = this.b;
        double d4 = this.f9054f;
        return Math.sqrt((((d3 * d2) * d2) + ((d4 * d4) * ((double) this.f9055g))) / d3) <= ((double) this.f9056h);
    }

    @Override // androidx.constraintlayout.core.motion.utils.m
    public final float getInterpolation(float f2) {
        double d2 = f2 - this.f9052d;
        if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            double d3 = this.b;
            double d4 = this.f9050a;
            int iSqrt = (int) ((9.0d / ((Math.sqrt(d3 / ((double) this.f9055g)) * d2) * 4.0d)) + 1.0d);
            double d5 = d2 / ((double) iSqrt);
            int i2 = 0;
            while (i2 < iSqrt) {
                float f3 = this.f9053e;
                double d6 = f3;
                double d7 = this.f9051c;
                double d8 = d5;
                float f4 = this.f9054f;
                double d9 = f4;
                double d10 = ((-d3) * (d6 - d7)) - (d4 * d9);
                double d11 = this.f9055g;
                double d12 = (((d10 / d11) * d8) / 2.0d) + d9;
                double d13 = ((((-((((d8 * d12) / 2.0d) + d6) - d7)) * d3) - (d12 * d4)) / d11) * d8;
                float f5 = f4 + ((float) d13);
                this.f9054f = f5;
                float f6 = f3 + ((float) (((d13 / 2.0d) + d9) * d8));
                this.f9053e = f6;
                int i3 = this.f9057i;
                if (i3 > 0) {
                    if (f6 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && (i3 & 1) == 1) {
                        this.f9053e = -f6;
                        this.f9054f = -f5;
                    }
                    float f7 = this.f9053e;
                    if (f7 > 1.0f && (i3 & 2) == 2) {
                        this.f9053e = 2.0f - f7;
                        this.f9054f = -this.f9054f;
                    }
                }
                i2++;
                d5 = d8;
            }
        }
        this.f9052d = f2;
        if (b()) {
            this.f9053e = (float) this.f9051c;
        }
        return this.f9053e;
    }
}
