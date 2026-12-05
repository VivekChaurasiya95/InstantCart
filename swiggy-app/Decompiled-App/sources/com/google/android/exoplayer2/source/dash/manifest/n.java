package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.util.Constants;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n extends s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f18380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f18381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f18382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f18383i;

    public n(j jVar, long j2, long j3, long j4, long j5, List list, long j6, long j7, long j8) {
        super(jVar, j2, j3);
        this.f18378d = j4;
        this.f18379e = j5;
        this.f18380f = list;
        this.f18383i = j6;
        this.f18381g = j7;
        this.f18382h = j8;
    }

    public final long b(long j2, long j3) {
        long jD = d(j2);
        return jD != -1 ? jD : (int) (f((j3 - this.f18382h) + this.f18383i, j2) - c(j2, j3));
    }

    public final long c(long j2, long j3) {
        long jD = d(j2);
        long j4 = this.f18378d;
        if (jD == -1) {
            long j5 = this.f18381g;
            if (j5 != -9223372036854775807L) {
                return Math.max(j4, f((j3 - this.f18382h) - j5, j2));
            }
        }
        return j4;
    }

    public abstract long d(long j2);

    public final long e(long j2, long j3) {
        long j4 = this.b;
        long j5 = this.f18378d;
        List list = this.f18380f;
        if (list != null) {
            return (((q) list.get((int) (j2 - j5))).b * Constants.Network.MAX_PAYLOAD_SIZE) / j4;
        }
        long jD = d(j3);
        return (jD == -1 || j2 != (j5 + jD) - 1) ? (this.f18379e * Constants.Network.MAX_PAYLOAD_SIZE) / j4 : j3 - g(j2);
    }

    public final long f(long j2, long j3) {
        long jD = d(j3);
        long j4 = this.f18378d;
        if (jD != 0) {
            if (this.f18380f != null) {
                long j5 = (jD + j4) - 1;
                long j6 = j4;
                while (j6 <= j5) {
                    long j7 = ((j5 - j6) / 2) + j6;
                    long jG = g(j7);
                    if (jG < j2) {
                        j6 = j7 + 1;
                    } else {
                        if (jG <= j2) {
                            return j7;
                        }
                        j5 = j7 - 1;
                    }
                }
                return j6 == j4 ? j6 : j5;
            }
            long j8 = (j2 / ((this.f18379e * Constants.Network.MAX_PAYLOAD_SIZE) / this.b)) + j4;
            if (j8 >= j4) {
                return jD == -1 ? j8 : Math.min(j8, (j4 + jD) - 1);
            }
        }
        return j4;
    }

    public final long g(long j2) {
        List list = this.f18380f;
        long j3 = this.f18378d;
        return x.J(list != null ? ((q) list.get((int) (j2 - j3))).f18388a - this.f18392c : (j2 - j3) * this.f18379e, Constants.Network.MAX_PAYLOAD_SIZE, this.b);
    }

    public abstract j h(k kVar, long j2);

    public boolean i() {
        return this.f18380f != null;
    }
}
