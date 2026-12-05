package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f9048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f9049f;

    @Override // androidx.constraintlayout.core.motion.utils.e
    public final double a(double d2) {
        double d3 = this.f9049f;
        double d4 = this.f9048e;
        if (d2 < d3) {
            return (d3 * d2) / (((d3 - d2) * d4) + d2);
        }
        return ((d2 - 1.0d) * (1.0d - d3)) / ((1.0d - d2) - ((d3 - d2) * d4));
    }

    @Override // androidx.constraintlayout.core.motion.utils.e
    public final double b(double d2) {
        double d3 = this.f9049f;
        double d4 = this.f9048e;
        if (d2 < d3) {
            double d5 = d4 * d3 * d3;
            double d6 = ((d3 - d2) * d4) + d2;
            return d5 / (d6 * d6);
        }
        double d7 = d3 - 1.0d;
        double d8 = (((d3 - d2) * (-d4)) - d2) + 1.0d;
        return ((d7 * d4) * d7) / (d8 * d8);
    }
}
