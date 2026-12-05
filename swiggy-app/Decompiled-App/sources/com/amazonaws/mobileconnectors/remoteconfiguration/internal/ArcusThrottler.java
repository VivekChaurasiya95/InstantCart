package com.amazonaws.mobileconnectors.remoteconfiguration.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public final class ArcusThrottler {
    public static final int CAUSE_FAILED_SYNC = 20;
    public static final int CAUSE_NONE = 0;
    public static final int CAUSE_SUCCESSFUL_SYNC = 10;
    public static final int CAUSE_THROTTLED_SYNC = 30;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14839a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14840c = 0;

    public long a() {
        long j2 = 1000 << (this.b + 1);
        if (j2 <= 0 || j2 > 900000) {
            return 900000L;
        }
        return j2;
    }

    public int getCause() {
        return this.f14840c;
    }

    public long getTimeToNextSyncInMS() {
        return Math.max(0L, this.f14839a - SystemClock.elapsedRealtime());
    }

    public boolean isSyncAllowedRightNow() {
        return getTimeToNextSyncInMS() == 0;
    }

    public void updateSyncTimeAfterFailure() {
        if (a() < 900000) {
            this.b++;
        }
        this.f14839a = SystemClock.elapsedRealtime() + ((long) (Math.random() * a()));
        this.f14840c = 20;
    }

    public void updateSyncTimeAfterSuccess() {
        this.b = 0;
        this.f14839a = SystemClock.elapsedRealtime() + 900000;
        this.f14840c = 10;
    }

    public void updateSyncTimeAfterThrottle(long j2) {
        if (j2 <= 0) {
            j2 = 900000;
        }
        this.b = 0;
        this.f14839a = Math.min(j2, 900000L) + SystemClock.elapsedRealtime() + ((long) (Math.random() * 5000.0d));
        this.f14840c = 30;
    }
}
