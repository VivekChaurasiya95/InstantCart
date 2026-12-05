package androidx.compose.animation.core;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2503a;
    public final w0 b;

    public d0(float f2, float f3, float f4) {
        this.f2503a = f4;
        w0 w0Var = new w0();
        w0Var.f2688a = 1.0f;
        w0Var.b = Math.sqrt(50.0d);
        w0Var.f2689c = 1.0f;
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            q0.a("Damping ratio must be non-negative");
        }
        w0Var.f2689c = f2;
        double d2 = w0Var.b;
        if (((float) (d2 * d2)) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            q0.a("Spring stiffness constant must be positive.");
        }
        w0Var.b = Math.sqrt(f3);
        this.b = w0Var;
    }

    @Override // androidx.compose.animation.core.c0
    public final float b(float f2, float f3, float f4) {
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.c0
    public final float c(float f2, float f3, long j2, float f4) {
        long j3 = j2 / Constants.Network.MAX_PAYLOAD_SIZE;
        w0 w0Var = this.b;
        w0Var.f2688a = f3;
        return Float.intBitsToFloat((int) (w0Var.a(f2, f4, j3) & 4294967295L));
    }

    @Override // androidx.compose.animation.core.c0
    public final float d(float f2, float f3, long j2, float f4) {
        long j3 = j2 / Constants.Network.MAX_PAYLOAD_SIZE;
        w0 w0Var = this.b;
        w0Var.f2688a = f3;
        return Float.intBitsToFloat((int) (w0Var.a(f2, f4, j3) >> 32));
    }

    @Override // androidx.compose.animation.core.c0
    public final long e(float f2, float f3, float f4) {
        double dLog;
        long j2;
        w0 w0Var = this.b;
        double d2 = w0Var.b;
        float f5 = (float) (d2 * d2);
        float f6 = w0Var.f2689c;
        float f7 = this.f2503a;
        float f8 = (f2 - f3) / f7;
        float f9 = f4 / f7;
        if (f6 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            j2 = 9223372036854L;
        } else {
            double d3 = f5;
            double d4 = f6;
            double d5 = f9;
            double d6 = f8;
            double dSqrt = Math.sqrt(d3) * d4 * 2.0d;
            double d7 = (dSqrt * dSqrt) - (d3 * 4.0d);
            double dSqrt2 = d7 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0.0d : Math.sqrt(d7);
            double d8 = -dSqrt;
            double d9 = (d8 + dSqrt2) * 0.5d;
            double dSqrt3 = (d7 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? Math.sqrt(Math.abs(d7)) : 0.0d) * 0.5d;
            double d10 = (d8 - dSqrt2) * 0.5d;
            if (d6 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d5 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                j2 = 0;
            } else {
                if (d6 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    d5 = -d5;
                }
                double dAbs = Math.abs(d6);
                double d11 = 1.0d;
                double d12 = -1.0d;
                double dAbs2 = Double.MAX_VALUE;
                if (d4 > 1.0d) {
                    double d13 = (d9 * dAbs) - d5;
                    double d14 = d9 - d10;
                    double d15 = d13 / d14;
                    double d16 = dAbs - d15;
                    dLog = Math.log(Math.abs(1.0d / d16)) / d9;
                    double dLog2 = Math.log(Math.abs(1.0d / d15)) / d10;
                    if ((Double.doubleToRawLongBits(dLog) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        dLog = dLog2;
                    } else if ((Double.doubleToRawLongBits(dLog2) & Long.MAX_VALUE) < 9218868437227405312L) {
                        dLog = Math.max(dLog, dLog2);
                    }
                    double d17 = d16 * d9;
                    double dLog3 = Math.log(d17 / ((-d15) * d10)) / (d10 - d9);
                    if (Double.isNaN(dLog3) || dLog3 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        d11 = -1.0d;
                    } else {
                        if (dLog3 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            if ((-((Math.exp(dLog3 * d10) * d15) + (Math.exp(d9 * dLog3) * d16))) < 1.0d) {
                                dLog = (d15 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d16 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? dLog : 0.0d;
                                d11 = -1.0d;
                            }
                        }
                        dLog = Math.log((-((d15 * d10) * d10)) / (d17 * d9)) / d14;
                    }
                    double d18 = d15 * d10;
                    if (Math.abs((Math.exp(d10 * dLog) * d18) + (Math.exp(d9 * dLog) * d17)) >= 1.0E-4d) {
                        int i2 = 0;
                        while (dAbs2 > 0.001d && i2 < 100) {
                            i2++;
                            double d19 = d9 * dLog;
                            double d20 = d10 * dLog;
                            double dExp = dLog - ((((Math.exp(d20) * d15) + (Math.exp(d19) * d16)) + d11) / ((Math.exp(d20) * d18) + (Math.exp(d19) * d17)));
                            dAbs2 = Math.abs(dLog - dExp);
                            dLog = dExp;
                        }
                    }
                } else if (d4 < 1.0d) {
                    double d21 = (d5 - (d9 * dAbs)) / dSqrt3;
                    dLog = Math.log(1.0d / Math.sqrt((d21 * d21) + (dAbs * dAbs))) / d9;
                } else {
                    double d22 = d9 * dAbs;
                    double d23 = d5 - d22;
                    double dLog4 = Math.log(Math.abs(1.0d / dAbs)) / d9;
                    double dLog5 = Math.log(Math.abs(1.0d / d23));
                    double dLog6 = dLog5;
                    for (int i3 = 0; i3 < 6; i3++) {
                        dLog6 = dLog5 - Math.log(Math.abs(dLog6 / d9));
                    }
                    double d24 = dLog6 / d9;
                    if ((Double.doubleToRawLongBits(dLog4) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        dLog4 = d24;
                    } else if ((Double.doubleToRawLongBits(d24) & Long.MAX_VALUE) < 9218868437227405312L) {
                        dLog4 = Math.max(dLog4, d24);
                    }
                    double d25 = (-(d22 + d23)) / (d9 * d23);
                    double d26 = d9 * d25;
                    double dExp2 = (Math.exp(d26) * d23 * d25) + (Math.exp(d26) * dAbs);
                    if (!Double.isNaN(d25) && d25 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        if (d25 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || (-dExp2) >= 1.0d) {
                            dLog4 = (-(2.0d / d9)) - (dAbs / d23);
                            d12 = 1.0d;
                        } else {
                            dLog4 = (d23 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || dAbs <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? dLog4 : 0.0d;
                        }
                    }
                    dLog = dLog4;
                    int i4 = 0;
                    while (dAbs2 > 0.001d && i4 < 100) {
                        i4++;
                        double d27 = d9 * dLog;
                        double dExp3 = dLog - (((Math.exp(d27) * ((d23 * dLog) + dAbs)) + d12) / (Math.exp(d27) * (((d27 + 1.0d) * d23) + d22)));
                        dAbs2 = Math.abs(dLog - dExp3);
                        dLog = dExp3;
                    }
                }
                j2 = (long) (dLog * 1000.0d);
            }
        }
        return j2 * Constants.Network.MAX_PAYLOAD_SIZE;
    }
}
