package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final double[] s = new double[91];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f9006a;
    public double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f9007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f9008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f9009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f9010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f9011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f9012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f9013i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f9014j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f9015k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public double f9016l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double f9017m;
    public double n;
    public double o;
    public double p;
    public boolean q;
    public boolean r;

    public final double a() {
        double d2 = this.f9014j * this.p;
        double dHypot = this.n / Math.hypot(d2, (-this.f9015k) * this.o);
        return this.q ? (-d2) * dHypot : d2 * dHypot;
    }

    public final double b() {
        double d2 = this.f9014j * this.p;
        double d3 = (-this.f9015k) * this.o;
        double dHypot = this.n / Math.hypot(d2, d3);
        return this.q ? (-d3) * dHypot : d3 * dHypot;
    }

    public final double c(double d2) {
        double d3 = (d2 - this.f9007c) * this.f9013i;
        double d4 = this.f9009e;
        return ((this.f9010f - d4) * d3) + d4;
    }

    public final double d(double d2) {
        double d3 = (d2 - this.f9007c) * this.f9013i;
        double d4 = this.f9011g;
        return ((this.f9012h - d4) * d3) + d4;
    }

    public final double e() {
        return (this.f9014j * this.o) + this.f9016l;
    }

    public final double f() {
        return (this.f9015k * this.p) + this.f9017m;
    }

    public final void g(double d2) {
        double d3 = (this.q ? this.f9008d - d2 : d2 - this.f9007c) * this.f9013i;
        double d4 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (d3 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d4 = 1.0d;
            if (d3 < 1.0d) {
                double[] dArr = this.f9006a;
                double length = d3 * ((double) (dArr.length - 1));
                int i2 = (int) length;
                double d5 = dArr[i2];
                d4 = ((dArr[i2 + 1] - d5) * (length - ((double) i2))) + d5;
            }
        }
        double d6 = d4 * 1.5707963267948966d;
        this.o = Math.sin(d6);
        this.p = Math.cos(d6);
    }
}
