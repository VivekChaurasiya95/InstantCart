package com.bumptech.glide.load.engine;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f15279h = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f15280a;
    public final com.moengage.firebase.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.cache.f f15281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.emoji.text.i f15282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g0 f15283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.snapshots.x f15284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.work.impl.model.j f15285g;

    public q(com.bumptech.glide.load.engine.cache.f fVar, com.bumptech.glide.load.engine.cache.a aVar, com.bumptech.glide.load.engine.executor.e eVar, com.bumptech.glide.load.engine.executor.e eVar2, com.bumptech.glide.load.engine.executor.e eVar3, com.bumptech.glide.load.engine.executor.e eVar4) throws Throwable {
        this.f15281c = fVar;
        p pVar = new p(aVar);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new b(0));
        androidx.work.impl.model.j jVar = new androidx.work.impl.model.j();
        jVar.b = new HashMap();
        jVar.f12630c = new ReferenceQueue();
        jVar.f12629a = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.execute(new androidx.appcompat.app.u(jVar, 3));
        this.f15285g = jVar;
        synchronized (this) {
            try {
                try {
                    synchronized (jVar) {
                        try {
                            jVar.f12631d = this;
                        } catch (Throwable th) {
                            th = th;
                            while (true) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                        }
                    }
                    this.b = new com.moengage.firebase.a(11);
                    this.f15280a = new h0();
                    this.f15282d = new androidx.emoji.text.i(eVar, eVar2, eVar3, eVar4, this, this);
                    androidx.compose.runtime.snapshots.x xVar = new androidx.compose.runtime.snapshots.x();
                    xVar.f6789c = com.bumptech.glide.util.pool.d.a(150, new androidx.appcompat.app.v(xVar, 17));
                    xVar.b = pVar;
                    this.f15284f = xVar;
                    this.f15283e = new g0();
                    fVar.f15189d = this;
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        }
    }

    public static void c(String str, long j2, w wVar) {
        StringBuilder sbZ = androidx.camera.camera2.internal.l.z(str, " in ");
        sbZ.append(com.bumptech.glide.util.h.a(j2));
        sbZ.append("ms, key: ");
        sbZ.append(wVar);
        LogInstrumentation.v("Engine", sbZ.toString());
    }

    public static void f(c0 c0Var) {
        if (c0Var instanceof x) {
            ((x) c0Var).e();
        } else {
            com.google.gson.internal.c.t("Cannot release anything but an EngineResource");
        }
    }

    public final com.facebook.applinks.c a(com.bumptech.glide.h hVar, Object obj, com.bumptech.glide.load.d dVar, int i2, int i3, Class cls, Class cls2, Priority priority, o oVar, com.bumptech.glide.util.c cVar, boolean z, boolean z2, com.bumptech.glide.load.g gVar, boolean z3, boolean z4, boolean z5, com.bumptech.glide.request.h hVar2, Executor executor) {
        long jElapsedRealtimeNanos;
        if (f15279h) {
            int i4 = com.bumptech.glide.util.h.b;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.b.getClass();
        w wVar = new w(obj, dVar, i2, i3, cVar, cls, cls2, gVar);
        synchronized (this) {
            try {
                x xVarB = b(wVar, z3, jElapsedRealtimeNanos);
                if (xVarB == null) {
                    return g(hVar, obj, dVar, i2, i3, cls, cls2, priority, oVar, cVar, z, z2, gVar, z3, z4, z5, hVar2, executor, wVar, jElapsedRealtimeNanos);
                }
                hVar2.j(xVarB, DataSource.MEMORY_CACHE);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final x b(w wVar, boolean z, long j2) {
        x xVar;
        Object obj;
        q qVar;
        w wVar2;
        x xVar2;
        if (z) {
            androidx.work.impl.model.j jVar = this.f15285g;
            synchronized (jVar) {
                c cVar = (c) ((HashMap) jVar.b).get(wVar);
                if (cVar == null) {
                    xVar = null;
                } else {
                    xVar = (x) cVar.get();
                    if (xVar == null) {
                        jVar.y(cVar);
                    }
                }
            }
            if (xVar != null) {
                xVar.b();
            }
            if (xVar != null) {
                if (f15279h) {
                    c("Loaded resource from active resources", j2, wVar);
                }
                return xVar;
            }
            com.bumptech.glide.load.engine.cache.f fVar = this.f15281c;
            synchronized (fVar) {
                com.bumptech.glide.util.i iVar = (com.bumptech.glide.util.i) fVar.f15612a.remove(wVar);
                if (iVar == null) {
                    obj = null;
                } else {
                    fVar.f15613c -= (long) iVar.b;
                    obj = iVar.f15611a;
                }
            }
            c0 c0Var = (c0) obj;
            if (c0Var == null) {
                qVar = this;
                wVar2 = wVar;
                xVar2 = null;
            } else if (c0Var instanceof x) {
                xVar2 = (x) c0Var;
                qVar = this;
                wVar2 = wVar;
            } else {
                qVar = this;
                wVar2 = wVar;
                xVar2 = new x(c0Var, true, true, wVar2, qVar);
            }
            if (xVar2 != null) {
                xVar2.b();
                qVar.f15285g.x(wVar2, xVar2);
            }
            if (xVar2 != null) {
                if (f15279h) {
                    c("Loaded resource from cache", j2, wVar2);
                }
                return xVar2;
            }
        }
        return null;
    }

    public final synchronized void d(v vVar, w wVar, x xVar) {
        if (xVar != null) {
            try {
                if (xVar.f15310a) {
                    this.f15285g.x(wVar, xVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        h0 h0Var = this.f15280a;
        h0Var.getClass();
        HashMap map = (HashMap) (vVar.n ? h0Var.b : h0Var.f15234a);
        if (vVar == map.get(wVar)) {
            map.remove(wVar);
        }
    }

    public final void e(com.bumptech.glide.load.d dVar, x xVar) {
        androidx.work.impl.model.j jVar = this.f15285g;
        synchronized (jVar) {
            c cVar = (c) ((HashMap) jVar.b).remove(dVar);
            if (cVar != null) {
                cVar.f15182c = null;
                cVar.clear();
            }
        }
        if (xVar.f15310a) {
        } else {
            this.f15283e.k(xVar, false);
        }
    }

    public final com.facebook.applinks.c g(com.bumptech.glide.h hVar, Object obj, com.bumptech.glide.load.d dVar, int i2, int i3, Class cls, Class cls2, Priority priority, o oVar, Map map, boolean z, boolean z2, com.bumptech.glide.load.g gVar, boolean z3, boolean z4, boolean z5, com.bumptech.glide.request.h hVar2, Executor executor, w wVar, long j2) {
        com.bumptech.glide.load.engine.executor.e eVar;
        h0 h0Var = this.f15280a;
        v vVar = (v) ((HashMap) (z5 ? h0Var.b : h0Var.f15234a)).get(wVar);
        if (vVar != null) {
            vVar.a(hVar2, executor);
            if (f15279h) {
                c("Added to existing load", j2, wVar);
            }
            return new com.facebook.applinks.c(this, hVar2, vVar);
        }
        v vVar2 = (v) ((androidx.work.impl.model.z) this.f15282d.f10551g).acquire();
        synchronized (vVar2) {
            vVar2.f15299k = wVar;
            vVar2.f15300l = z3;
            vVar2.f15301m = z4;
            vVar2.n = z5;
        }
        androidx.compose.runtime.snapshots.x xVar = this.f15284f;
        l lVar = (l) ((androidx.work.impl.model.z) xVar.f6789c).acquire();
        int i4 = xVar.f6788a;
        xVar.f6788a = i4 + 1;
        i iVar = lVar.f15257a;
        p pVar = lVar.f15259d;
        iVar.f15236c = hVar;
        iVar.f15237d = obj;
        iVar.n = dVar;
        iVar.f15238e = i2;
        iVar.f15239f = i3;
        iVar.p = oVar;
        iVar.f15240g = cls;
        iVar.f15241h = pVar;
        iVar.f15244k = cls2;
        iVar.o = priority;
        iVar.f15242i = gVar;
        iVar.f15243j = map;
        iVar.q = z;
        iVar.r = z2;
        lVar.f15263h = hVar;
        lVar.f15264i = dVar;
        lVar.f15265j = priority;
        lVar.f15266k = wVar;
        lVar.f15267l = i2;
        lVar.f15268m = i3;
        lVar.n = oVar;
        lVar.u = z5;
        lVar.o = gVar;
        lVar.p = vVar2;
        lVar.q = i4;
        lVar.s = DecodeJob$RunReason.INITIALIZE;
        lVar.v = obj;
        h0 h0Var2 = this.f15280a;
        h0Var2.getClass();
        ((HashMap) (vVar2.n ? h0Var2.b : h0Var2.f15234a)).put(wVar, vVar2);
        vVar2.a(hVar2, executor);
        synchronized (vVar2) {
            vVar2.u = lVar;
            DecodeJob$Stage decodeJob$StageH = lVar.h(DecodeJob$Stage.INITIALIZE);
            if (decodeJob$StageH == DecodeJob$Stage.RESOURCE_CACHE || decodeJob$StageH == DecodeJob$Stage.DATA_CACHE) {
                eVar = vVar2.f15295g;
            } else {
                eVar = vVar2.f15301m ? vVar2.f15297i : vVar2.f15296h;
            }
            eVar.execute(lVar);
        }
        if (f15279h) {
            c("Started new load", j2, wVar);
        }
        return new com.facebook.applinks.c(this, hVar2, vVar2);
    }
}
