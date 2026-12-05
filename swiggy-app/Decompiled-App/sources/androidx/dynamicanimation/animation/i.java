package androidx.dynamicanimation.animation;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f10514a;
    public double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f10516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f10517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f10518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f10519g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f10520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f10521i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.compose.material.pullrefresh.a f10522j;

    public i() {
        this.f10514a = Math.sqrt(1500.0d);
        this.b = 0.5d;
        this.f10515c = false;
        this.f10521i = Double.MAX_VALUE;
        this.f10522j = new androidx.compose.material.pullrefresh.a();
    }

    public final void a(float f2) {
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            com.google.gson.internal.c.t("Damping ratio must be non-negative");
        } else {
            this.b = f2;
            this.f10515c = false;
        }
    }

    public final void b(float f2) {
        this.f10521i = f2;
    }

    public final void c(float f2) {
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            com.google.gson.internal.c.t("Spring stiffness constant must be positive.");
        } else {
            this.f10514a = Math.sqrt(f2);
            this.f10515c = false;
        }
    }

    public final androidx.compose.material.pullrefresh.a d(double d2, double d3, long j2) {
        double dSin;
        double dCos;
        if (!this.f10515c) {
            if (this.f10521i == Double.MAX_VALUE) {
                defpackage.e.f("Error: Final position of the spring must be set before the animation starts");
                return null;
            }
            double d4 = this.b;
            if (d4 > 1.0d) {
                double d5 = this.f10514a;
                this.f10518f = (Math.sqrt((d4 * d4) - 1.0d) * d5) + ((-d4) * d5);
                double d6 = this.b;
                double d7 = this.f10514a;
                this.f10519g = ((-d6) * d7) - (Math.sqrt((d6 * d6) - 1.0d) * d7);
            } else if (d4 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d4 < 1.0d) {
                this.f10520h = Math.sqrt(1.0d - (d4 * d4)) * this.f10514a;
            }
            this.f10515c = true;
        }
        double d8 = j2 / 1000.0d;
        double d9 = d2 - this.f10521i;
        double d10 = this.b;
        if (d10 > 1.0d) {
            double d11 = this.f10519g;
            double d12 = ((d11 * d9) - d3) / (d11 - this.f10518f);
            double d13 = d9 - d12;
            dSin = (Math.pow(2.718281828459045d, this.f10518f * d8) * d12) + (Math.pow(2.718281828459045d, d11 * d8) * d13);
            double d14 = this.f10519g;
            double dPow = Math.pow(2.718281828459045d, d14 * d8) * d13 * d14;
            double d15 = this.f10518f;
            dCos = (Math.pow(2.718281828459045d, d15 * d8) * d12 * d15) + dPow;
        } else if (d10 == 1.0d) {
            double d16 = this.f10514a;
            double d17 = (d16 * d9) + d3;
            double d18 = (d17 * d8) + d9;
            double dPow2 = Math.pow(2.718281828459045d, (-d16) * d8) * d18;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f10514a) * d8) * d18;
            double d19 = -this.f10514a;
            dCos = (Math.pow(2.718281828459045d, d19 * d8) * d17) + (dPow3 * d19);
            dSin = dPow2;
        } else {
            double d20 = 1.0d / this.f10520h;
            double d21 = this.f10514a;
            double d22 = ((d10 * d21 * d9) + d3) * d20;
            dSin = ((Math.sin(this.f10520h * d8) * d22) + (Math.cos(this.f10520h * d8) * d9)) * Math.pow(2.718281828459045d, (-d10) * d21 * d8);
            double d23 = this.f10514a;
            double d24 = this.b;
            double d25 = (-d23) * dSin * d24;
            double dPow4 = Math.pow(2.718281828459045d, (-d24) * d23 * d8);
            double d26 = this.f10520h;
            double dSin2 = Math.sin(d26 * d8) * (-d26) * d9;
            double d27 = this.f10520h;
            dCos = (((Math.cos(d27 * d8) * d22 * d27) + dSin2) * dPow4) + d25;
        }
        float f2 = (float) (dSin + this.f10521i);
        androidx.compose.material.pullrefresh.a aVar = this.f10522j;
        aVar.f5831a = f2;
        aVar.b = (float) dCos;
        return aVar;
    }

    public i(float f2) {
        this.f10514a = Math.sqrt(1500.0d);
        this.b = 0.5d;
        this.f10515c = false;
        this.f10522j = new androidx.compose.material.pullrefresh.a();
        this.f10521i = f2;
    }
}
