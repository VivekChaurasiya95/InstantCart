package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f9022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f9023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f9024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f9025h;

    public d(String str) {
        super(0);
        this.b = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f9022e = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i2 = iIndexOf2 + 1;
        int iIndexOf3 = str.indexOf(44, i2);
        this.f9023f = Double.parseDouble(str.substring(i2, iIndexOf3).trim());
        int i3 = iIndexOf3 + 1;
        int iIndexOf4 = str.indexOf(44, i3);
        this.f9024g = Double.parseDouble(str.substring(i3, iIndexOf4).trim());
        int i4 = iIndexOf4 + 1;
        this.f9025h = Double.parseDouble(str.substring(i4, str.indexOf(41, i4)).trim());
    }

    @Override // androidx.constraintlayout.core.motion.utils.e
    public final double a(double d2) {
        if (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        if (d2 >= 1.0d) {
            return 1.0d;
        }
        double d3 = 0.5d;
        double d4 = 0.5d;
        while (d3 > 0.01d) {
            d3 *= 0.5d;
            d4 = e(d4) < d2 ? d4 + d3 : d4 - d3;
        }
        double d5 = d4 - d3;
        double dE = e(d5);
        double d6 = d4 + d3;
        double dE2 = e(d6);
        double dF = f(d5);
        return (((d2 - dE) * (f(d6) - dF)) / (dE2 - dE)) + dF;
    }

    @Override // androidx.constraintlayout.core.motion.utils.e
    public final double b(double d2) {
        double d3 = 0.5d;
        double d4 = 0.5d;
        while (d3 > 1.0E-4d) {
            d3 *= 0.5d;
            d4 = e(d4) < d2 ? d4 + d3 : d4 - d3;
        }
        double d5 = d4 - d3;
        double d6 = d4 + d3;
        return (f(d6) - f(d5)) / (e(d6) - e(d5));
    }

    public final double e(double d2) {
        double d3 = 1.0d - d2;
        double d4 = 3.0d * d3;
        double d5 = d3 * d4 * d2;
        double d6 = d4 * d2 * d2;
        return (this.f9024g * d6) + (this.f9022e * d5) + (d2 * d2 * d2);
    }

    public final double f(double d2) {
        double d3 = 1.0d - d2;
        double d4 = 3.0d * d3;
        double d5 = d3 * d4 * d2;
        double d6 = d4 * d2 * d2;
        return (this.f9025h * d6) + (this.f9023f * d5) + (d2 * d2 * d2);
    }
}
