package com.android.volley;

import android.os.Process;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends Thread {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f14886g = p.f14920a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BlockingQueue f14887a;
    public final BlockingQueue b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.android.volley.toolbox.d f14888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.lottie.network.d f14889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f14890e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.appcompat.view.f f14891f;

    public b(PriorityBlockingQueue priorityBlockingQueue, PriorityBlockingQueue priorityBlockingQueue2, com.android.volley.toolbox.d dVar, com.airbnb.lottie.network.d dVar2) {
        this.f14887a = priorityBlockingQueue;
        this.b = priorityBlockingQueue2;
        this.f14888c = dVar;
        this.f14889d = dVar2;
        this.f14891f = new androidx.appcompat.view.f(this, priorityBlockingQueue2, dVar2);
    }

    private void a() throws InterruptedException {
        h hVar = (h) this.f14887a.take();
        hVar.addMarker("cache-queue-take");
        hVar.sendEvent(1);
        try {
            if (hVar.isCanceled()) {
                hVar.finish("cache-discard-canceled");
                hVar.sendEvent(2);
                return;
            }
            a aVarD = this.f14888c.d(hVar.getCacheKey());
            if (aVarD == null) {
                hVar.addMarker("cache-miss");
                if (!this.f14891f.Q(hVar)) {
                    this.b.put(hVar);
                }
                hVar.sendEvent(2);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = false;
            if (aVarD.f14882e < jCurrentTimeMillis) {
                hVar.addMarker("cache-hit-expired");
                hVar.setCacheEntry(aVarD);
                if (!this.f14891f.Q(hVar)) {
                    this.b.put(hVar);
                }
                hVar.sendEvent(2);
                return;
            }
            hVar.addMarker("cache-hit");
            l networkResponse = hVar.parseNetworkResponse(new e(aVarD.f14879a, aVarD.f14884g));
            hVar.addMarker("cache-hit-parsed");
            if (networkResponse.f14914c == null) {
                if (aVarD.f14883f < jCurrentTimeMillis) {
                    hVar.addMarker("cache-hit-refresh-needed");
                    hVar.setCacheEntry(aVarD);
                    networkResponse.f14915d = true;
                    boolean zQ = this.f14891f.Q(hVar);
                    com.airbnb.lottie.network.d dVar = this.f14889d;
                    if (zQ) {
                        dVar.C(hVar, networkResponse, null);
                    } else {
                        dVar.C(hVar, networkResponse, new com.google.common.util.concurrent.h(this, hVar, z, 5));
                    }
                } else {
                    this.f14889d.C(hVar, networkResponse, null);
                }
                hVar.sendEvent(2);
                return;
            }
            hVar.addMarker("cache-parsing-failed");
            com.android.volley.toolbox.d dVar2 = this.f14888c;
            String cacheKey = hVar.getCacheKey();
            synchronized (dVar2) {
                a aVarD2 = dVar2.d(cacheKey);
                if (aVarD2 != null) {
                    aVarD2.f14883f = 0L;
                    aVarD2.f14882e = 0L;
                    dVar2.s(cacheKey, aVarD2);
                }
            }
            hVar.setCacheEntry(null);
            if (!this.f14891f.Q(hVar)) {
                this.b.put(hVar);
            }
            hVar.sendEvent(2);
        } catch (Throwable th) {
            hVar.sendEvent(2);
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (f14886g) {
            p.d("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f14888c.g();
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f14890e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                p.c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
