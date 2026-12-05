package com.google.android.exoplayer2.util;

import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f19756a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f19757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThreadLocal f19758d = new ThreadLocal();

    public w(long j2) {
        d(j2);
    }

    public final synchronized long a(long j2) {
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (this.b == -9223372036854775807L) {
                long jLongValue = this.f19756a;
                if (jLongValue == 9223372036854775806L) {
                    Long l2 = (Long) this.f19758d.get();
                    l2.getClass();
                    jLongValue = l2.longValue();
                }
                this.b = jLongValue - j2;
                notifyAll();
            }
            this.f19757c = j2;
            return j2 + this.b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long b(long j2) {
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j3 = this.f19757c;
            if (j3 != -9223372036854775807L) {
                long j4 = (j3 * 90000) / Constants.Network.MAX_PAYLOAD_SIZE;
                long j5 = (4294967296L + j4) / 8589934592L;
                long j6 = ((j5 - 1) * 8589934592L) + j2;
                long j7 = (j5 * 8589934592L) + j2;
                j2 = Math.abs(j6 - j4) < Math.abs(j7 - j4) ? j6 : j7;
            }
            return a((j2 * Constants.Network.MAX_PAYLOAD_SIZE) / 90000);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long c() {
        long j2;
        j2 = this.f19756a;
        if (j2 == Long.MAX_VALUE || j2 == 9223372036854775806L) {
            j2 = -9223372036854775807L;
        }
        return j2;
    }

    public final synchronized void d(long j2) {
        this.f19756a = j2;
        this.b = j2 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f19757c = -9223372036854775807L;
    }
}
