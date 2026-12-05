package com.android.volley;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f14903a;
    public final HashSet b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PriorityBlockingQueue f14904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PriorityBlockingQueue f14905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.android.volley.toolbox.d f14906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a f14907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.airbnb.lottie.network.d f14908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d[] f14909h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f14910i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f14911j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f14912k;

    public i(com.android.volley.toolbox.d dVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) {
        com.airbnb.lottie.network.d dVar2 = new com.airbnb.lottie.network.d(new Handler(Looper.getMainLooper()));
        this.f14903a = new AtomicInteger();
        this.b = new HashSet();
        this.f14904c = new PriorityBlockingQueue();
        this.f14905d = new PriorityBlockingQueue();
        this.f14911j = new ArrayList();
        this.f14912k = new ArrayList();
        this.f14906e = dVar;
        this.f14907f = aVar;
        this.f14909h = new d[4];
        this.f14908g = dVar2;
    }

    public final void a(h hVar) {
        hVar.setRequestQueue(this);
        synchronized (this.b) {
            this.b.add(hVar);
        }
        hVar.setSequence(this.f14903a.incrementAndGet());
        hVar.addMarker("add-to-queue");
        b();
        if (hVar.shouldCache()) {
            this.f14904c.add(hVar);
        } else {
            this.f14905d.add(hVar);
        }
    }

    public final void b() {
        synchronized (this.f14912k) {
            try {
                Iterator it = this.f14912k.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
