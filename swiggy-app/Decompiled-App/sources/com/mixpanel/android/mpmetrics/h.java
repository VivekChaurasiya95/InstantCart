package com.mixpanel.android.mpmetrics;

import android.os.HandlerThread;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public g b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y f23507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f23508g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23503a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f23504c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f23505d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f23506e = -1;

    public h(i iVar) {
        this.f23508g = iVar;
        HandlerThread handlerThread = new HandlerThread("com.mixpanel.android.AnalyticsWorker", 10);
        handlerThread.start();
        this.b = new g(this, handlerThread.getLooper());
    }

    public static void a(h hVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = hVar.f23504c;
        long j3 = 1 + j2;
        long j4 = hVar.f23506e;
        if (j4 > 0) {
            long j5 = ((hVar.f23505d * j2) + (jCurrentTimeMillis - j4)) / j3;
            hVar.f23505d = j5;
            i.a(hVar.f23508g, "Average send frequency approximately " + (j5 / 1000) + " seconds.");
        }
        hVar.f23506e = jCurrentTimeMillis;
        hVar.f23504c = j3;
    }

    public final void b(Message message) {
        synchronized (this.f23503a) {
            try {
                g gVar = this.b;
                if (gVar == null) {
                    i.a(this.f23508g, "Dead mixpanel worker dropping a message: " + message.what);
                } else {
                    gVar.sendMessage(message);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
