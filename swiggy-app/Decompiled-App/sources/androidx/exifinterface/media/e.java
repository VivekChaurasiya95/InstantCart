package androidx.exifinterface.media;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10632a;
    public final long b;

    public e(long j2, long j3) {
        if (j3 == 0) {
            this.f10632a = 0L;
            this.b = 1L;
        } else {
            this.f10632a = j2;
            this.b = j3;
        }
    }

    public static e b(double d2) {
        long j2;
        long j3;
        long j4 = 1;
        if (d2 >= 9.223372036854776E18d || d2 <= -9.223372036854776E18d) {
            return new e(d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
        }
        double dAbs = Math.abs(d2);
        long j5 = 0;
        long j6 = 1;
        double d3 = dAbs;
        long j7 = 0;
        while (true) {
            double d4 = d3 % 1.0d;
            long j8 = (long) (d3 - d4);
            j2 = j7 + (j8 * j4);
            j3 = (j8 * j5) + j6;
            d3 = 1.0d / d4;
            long j9 = j4;
            if (Math.abs(dAbs - (j2 / j3)) <= 1.0E-8d * dAbs) {
                break;
            }
            j6 = j5;
            j4 = j2;
            j7 = j9;
            j5 = j3;
        }
        if (d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            j2 = -j2;
        }
        return new e(j2, j3);
    }

    public final double a() {
        return this.f10632a / this.b;
    }

    public final String toString() {
        return this.f10632a + RemoteSettings.FORWARD_SLASH_STRING + this.b;
    }

    public /* synthetic */ e(int i2, long j2, long j3) {
        this(j2, j3);
    }
}
