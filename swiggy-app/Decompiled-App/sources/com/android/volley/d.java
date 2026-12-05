package com.android.volley;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BlockingQueue f14893a;
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.android.volley.toolbox.d f14894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.lottie.network.d f14895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f14896e = false;

    public d(PriorityBlockingQueue priorityBlockingQueue, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar, com.android.volley.toolbox.d dVar, com.airbnb.lottie.network.d dVar2) {
        this.f14893a = priorityBlockingQueue;
        this.b = aVar;
        this.f14894c = dVar;
        this.f14895d = dVar2;
    }

    private void a() throws InterruptedException {
        h hVar = (h) this.f14893a.take();
        com.airbnb.lottie.network.d dVar = this.f14895d;
        SystemClock.elapsedRealtime();
        hVar.sendEvent(3);
        int i2 = 2;
        Object obj = null;
        try {
            hVar.addMarker("network-queue-take");
            if (hVar.isCanceled()) {
                hVar.finish("network-discard-cancelled");
                hVar.notifyListenerResponseNotUsable();
                return;
            }
            TrafficStats.setThreadStatsTag(hVar.getTrafficStatsTag());
            e eVarF = this.b.F(hVar);
            hVar.addMarker("network-http-complete");
            if (eVarF.f14899d && hVar.hasHadResponseDelivered()) {
                hVar.finish("not-modified");
                hVar.notifyListenerResponseNotUsable();
                return;
            }
            l networkResponse = hVar.parseNetworkResponse(eVarF);
            hVar.addMarker("network-parse-complete");
            if (hVar.shouldCache() && networkResponse.b != null) {
                this.f14894c.s(hVar.getCacheKey(), networkResponse.b);
                hVar.addMarker("network-cache-written");
            }
            hVar.markDelivered();
            dVar.C(hVar, networkResponse, null);
            hVar.notifyListenerResponseReceived(networkResponse);
        } catch (VolleyError e2) {
            SystemClock.elapsedRealtime();
            VolleyError networkError = hVar.parseNetworkError(e2);
            dVar.getClass();
            hVar.addMarker("post-error");
            ((androidx.core.os.g) dVar.b).execute(new androidx.core.provider.j(i2, hVar, new l(networkError), obj));
            hVar.notifyListenerResponseNotUsable();
        } catch (Exception e3) {
            LogInstrumentation.e("Volley", p.a("Unhandled exception %s", e3.toString()), e3);
            VolleyError volleyError = new VolleyError(e3);
            SystemClock.elapsedRealtime();
            dVar.getClass();
            hVar.addMarker("post-error");
            ((androidx.core.os.g) dVar.b).execute(new androidx.core.provider.j(i2, hVar, new l(volleyError), obj));
            hVar.notifyListenerResponseNotUsable();
        } finally {
            hVar.sendEvent(4);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f14896e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                p.c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
