package com.facebook.network.connectionclass;

import android.net.TrafficStats;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f16369e = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f16370a;
    public final AtomicInteger b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.localbroadcastmanager.content.a f16371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16372d;

    public e(c cVar) {
        this.f16370a = cVar;
        HandlerThread handlerThread = new HandlerThread("ParseThread");
        handlerThread.start();
        this.f16371c = new androidx.localbroadcastmanager.content.a(1, handlerThread.getLooper(), this);
    }

    public final void a() {
        long totalRxBytes = TrafficStats.getTotalRxBytes();
        long j2 = f16369e;
        long j3 = totalRxBytes - j2;
        if (j2 >= 0) {
            synchronized (this) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f16370a.a(j3, jElapsedRealtime - this.f16372d);
                this.f16372d = jElapsedRealtime;
            }
        }
        f16369e = totalRxBytes;
    }
}
