package com.google.android.exoplayer2.source;

import android.os.Handler;
import com.google.android.exoplayer2.c2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f18415h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f18416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.exoplayer2.upstream.q f18417j;

    @Override // com.google.android.exoplayer2.source.j0
    public void d() {
        Iterator it = this.f18415h.values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).f18413a.d();
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    public void i() {
        for (g gVar : this.f18415h.values()) {
            ((a) gVar.f18413a).h(gVar.b);
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    public void l() {
        for (g gVar : this.f18415h.values()) {
            ((a) gVar.f18413a).k(gVar.b);
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    public void r() {
        HashMap map = this.f18415h;
        for (g gVar : map.values()) {
            j0 j0Var = gVar.f18413a;
            androidx.appcompat.view.f fVar = gVar.f18414c;
            ((a) j0Var).q(gVar.b);
            a aVar = (a) j0Var;
            aVar.u(fVar);
            aVar.s(fVar);
        }
        map.clear();
    }

    public h0 v(Object obj, h0 h0Var) {
        return h0Var;
    }

    public abstract void x(Object obj, a aVar, c2 c2Var);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.i0] */
    public final void y(final Object obj, j0 j0Var) {
        HashMap map = this.f18415h;
        com.google.android.exoplayer2.util.c.e(!map.containsKey(obj));
        ?? r1 = new i0() { // from class: com.google.android.exoplayer2.source.f
            @Override // com.google.android.exoplayer2.source.i0
            public final void a(a aVar, c2 c2Var) {
                this.f18408a.x(obj, aVar, c2Var);
            }
        };
        androidx.appcompat.view.f fVar = new androidx.appcompat.view.f(this, obj);
        map.put(obj, new g(j0Var, r1, fVar));
        Handler handler = this.f18416i;
        handler.getClass();
        a aVar = (a) j0Var;
        aVar.getClass();
        com.android.volley.toolbox.d dVar = aVar.f18147c;
        dVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) dVar.f14935d;
        m0 m0Var = new m0();
        m0Var.f18637a = handler;
        m0Var.b = fVar;
        copyOnWriteArrayList.add(m0Var);
        this.f18416i.getClass();
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = aVar.f18148d;
        jVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) jVar.f4174c;
        com.google.android.exoplayer2.drm.c cVar = new com.google.android.exoplayer2.drm.c();
        cVar.f17174a = fVar;
        copyOnWriteArrayList2.add(cVar);
        com.google.android.exoplayer2.upstream.q qVar = this.f18417j;
        com.google.android.exoplayer2.analytics.x xVar = this.f18151g;
        com.google.android.exoplayer2.util.c.j(xVar);
        aVar.n(r1, qVar, xVar);
        if (this.b.isEmpty()) {
            aVar.h(r1);
        }
    }

    public int w(int i2, Object obj) {
        return i2;
    }
}
