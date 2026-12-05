package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2688a;
    public double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2689c;

    public final long a(float f2, float f3, long j2) {
        double dSin;
        double dCos;
        double dExp;
        double dExp2;
        float f4 = f2 - this.f2688a;
        double d2 = j2 / 1000.0d;
        float f5 = this.f2689c;
        double d3 = ((double) f5) * ((double) f5);
        double d4 = this.b;
        double d5 = ((double) (-f5)) * d4;
        if (f5 <= 1.0f) {
            if (f5 == 1.0f) {
                double d6 = f4;
                double d7 = (d4 * d6) + ((double) f3);
                double d8 = (-d4) * d2;
                double d9 = (d2 * d7) + d6;
                dSin = Math.exp(d8) * d9;
                dExp = Math.exp(d8) * d9 * (-this.b);
                dExp2 = Math.exp(d8) * d7;
            } else {
                double dSqrt = Math.sqrt(1.0d - d3) * d4;
                double d10 = f4;
                double d11 = (((-d5) * d10) + ((double) f3)) * (1.0d / dSqrt);
                double d12 = dSqrt * d2;
                double d13 = d2 * d5;
                dSin = ((Math.sin(d12) * d11) + (Math.cos(d12) * d10)) * Math.exp(d13);
                dCos = (((Math.cos(d12) * dSqrt * d11) + (Math.sin(d12) * (-dSqrt) * d10)) * Math.exp(d13)) + (d5 * dSin);
            }
            return (((long) Float.floatToRawIntBits((float) dCos)) & 4294967295L) | (Float.floatToRawIntBits((float) (dSin + ((double) this.f2688a))) << 32);
        }
        double dSqrt2 = Math.sqrt(d3 - 1.0d) * d4;
        double d14 = d5 + dSqrt2;
        double d15 = d5 - dSqrt2;
        double d16 = f4;
        double d17 = ((d15 * d16) - ((double) f3)) / (d15 - d14);
        double d18 = d16 - d17;
        double d19 = d15 * d2;
        double d20 = d2 * d14;
        dSin = (Math.exp(d20) * d17) + (Math.exp(d19) * d18);
        dExp = Math.exp(d19) * d18 * d15;
        dExp2 = Math.exp(d20) * d17 * d14;
        dCos = dExp2 + dExp;
        return (((long) Float.floatToRawIntBits((float) dCos)) & 4294967295L) | (Float.floatToRawIntBits((float) (dSin + ((double) this.f2688a))) << 32);
    }
}
