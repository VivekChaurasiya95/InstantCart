package com.google.android.exoplayer2.source;

import android.os.Looper;
import com.google.android.exoplayer2.c2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f18146a = new ArrayList(1);
    public final HashSet b = new HashSet(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.android.volley.toolbox.d f18147c = new com.android.volley.toolbox.d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.staggeredgrid.j f18148d = new androidx.compose.foundation.lazy.staggeredgrid.j(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Looper f18149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c2 f18150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.exoplayer2.analytics.x f18151g;

    public final com.android.volley.toolbox.d g(h0 h0Var) {
        return new com.android.volley.toolbox.d((CopyOnWriteArrayList) this.f18147c.f14935d, 0, h0Var, 0L);
    }

    public final void h(i0 i0Var) {
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(i0Var);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        i();
    }

    public void i() {
    }

    public final void k(i0 i0Var) {
        this.f18149e.getClass();
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(i0Var);
        if (zIsEmpty) {
            l();
        }
    }

    public void l() {
    }

    public final void n(i0 i0Var, com.google.android.exoplayer2.upstream.q qVar, com.google.android.exoplayer2.analytics.x xVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f18149e;
        com.google.android.exoplayer2.util.c.e(looper == null || looper == looperMyLooper);
        this.f18151g = xVar;
        c2 c2Var = this.f18150f;
        this.f18146a.add(i0Var);
        if (this.f18149e == null) {
            this.f18149e = looperMyLooper;
            this.b.add(i0Var);
            o(qVar);
        } else if (c2Var != null) {
            k(i0Var);
            i0Var.a(this, c2Var);
        }
    }

    public abstract void o(com.google.android.exoplayer2.upstream.q qVar);

    public final void p(c2 c2Var) {
        this.f18150f = c2Var;
        Iterator it = this.f18146a.iterator();
        while (it.hasNext()) {
            ((i0) it.next()).a(this, c2Var);
        }
    }

    public final void q(i0 i0Var) {
        ArrayList arrayList = this.f18146a;
        arrayList.remove(i0Var);
        if (!arrayList.isEmpty()) {
            h(i0Var);
            return;
        }
        this.f18149e = null;
        this.f18150f = null;
        this.f18151g = null;
        this.b.clear();
        r();
    }

    public abstract void r();

    public final void s(com.google.android.exoplayer2.drm.d dVar) {
        CopyOnWriteArrayList<com.google.android.exoplayer2.drm.c> copyOnWriteArrayList = (CopyOnWriteArrayList) this.f18148d.f4174c;
        for (com.google.android.exoplayer2.drm.c cVar : copyOnWriteArrayList) {
            if (cVar.f17174a == dVar) {
                copyOnWriteArrayList.remove(cVar);
            }
        }
    }

    public final void u(n0 n0Var) {
        CopyOnWriteArrayList<m0> copyOnWriteArrayList = (CopyOnWriteArrayList) this.f18147c.f14935d;
        for (m0 m0Var : copyOnWriteArrayList) {
            if (m0Var.b == n0Var) {
                copyOnWriteArrayList.remove(m0Var);
            }
        }
    }
}
