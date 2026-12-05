package com.facebook.network.connectionclass;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16374c;
    public double b = -1.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16373a = (int) Math.ceil(20.0d);

    public final void a(double d2) {
        int i2 = this.f16374c;
        if (i2 > this.f16373a) {
            this.b = Math.exp((Math.log(d2) * 0.05d) + (Math.log(this.b) * 0.95d));
        } else if (i2 > 0) {
            double d3 = i2;
            double d4 = (0.95d * d3) / (d3 + 1.0d);
            this.b = Math.exp((Math.log(d2) * (1.0d - d4)) + (Math.log(this.b) * d4));
        } else {
            this.b = d2;
        }
        this.f16374c++;
    }
}
