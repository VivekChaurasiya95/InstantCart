package com.bumptech.glide.load.engine;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.view.d2;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class l implements g, Runnable, Comparable, com.bumptech.glide.util.pool.b {
    public DataSource A;
    public com.bumptech.glide.load.data.d B;
    public volatile h C;
    public volatile boolean D;
    public volatile boolean E;
    public boolean F;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f15259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.core.util.c f15260e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.bumptech.glide.h f15263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.bumptech.glide.load.d f15264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Priority f15265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public w f15266k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f15267l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f15268m;
    public o n;
    public com.bumptech.glide.load.g o;
    public v p;
    public int q;
    public DecodeJob$Stage r;
    public DecodeJob$RunReason s;
    public long t;
    public boolean u;
    public Object v;
    public Thread w;
    public com.bumptech.glide.load.d x;
    public com.bumptech.glide.load.d y;
    public Object z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f15257a = new i();
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.util.pool.e f15258c = new com.bumptech.glide.util.pool.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.work.impl.model.z f15261f = new androidx.work.impl.model.z((char) 0, 10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f15262g = new k();

    public l(p pVar, androidx.work.impl.model.z zVar) {
        this.f15259d = pVar;
        this.f15260e = zVar;
    }

    @Override // com.bumptech.glide.load.engine.g
    public final void a(com.bumptech.glide.load.d dVar, Exception exc, com.bumptech.glide.load.data.d dVar2, DataSource dataSource) {
        dVar2.c();
        GlideException glideException = new GlideException("Fetching data failed", Collections.singletonList(exc));
        Class clsA = dVar2.a();
        glideException.b = dVar;
        glideException.f15141c = dataSource;
        glideException.f15142d = clsA;
        this.b.add(glideException);
        if (Thread.currentThread() == this.w) {
            l();
            return;
        }
        this.s = DecodeJob$RunReason.SWITCH_TO_SOURCE_SERVICE;
        v vVar = this.p;
        (vVar.f15301m ? vVar.f15297i : vVar.f15296h).execute(this);
    }

    @Override // com.bumptech.glide.util.pool.b
    public final com.bumptech.glide.util.pool.e b() {
        return this.f15258c;
    }

    public final c0 c(com.bumptech.glide.load.data.d dVar, Object obj, DataSource dataSource) {
        if (obj == null) {
            dVar.c();
            return null;
        }
        try {
            int i2 = com.bumptech.glide.util.h.b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            c0 c0VarE = e(obj, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                i(jElapsedRealtimeNanos, "Decoded result " + c0VarE, null);
            }
            return c0VarE;
        } finally {
            dVar.c();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        l lVar = (l) obj;
        int iOrdinal = this.f15265j.ordinal() - lVar.f15265j.ordinal();
        return iOrdinal == 0 ? this.q - lVar.q : iOrdinal;
    }

    @Override // com.bumptech.glide.load.engine.g
    public final void d(com.bumptech.glide.load.d dVar, Object obj, com.bumptech.glide.load.data.d dVar2, DataSource dataSource, com.bumptech.glide.load.d dVar3) {
        this.x = dVar;
        this.z = obj;
        this.B = dVar2;
        this.A = dataSource;
        this.y = dVar3;
        this.F = dVar != this.f15257a.a().get(0);
        if (Thread.currentThread() == this.w) {
            f();
            return;
        }
        this.s = DecodeJob$RunReason.DECODE_DATA;
        v vVar = this.p;
        (vVar.f15301m ? vVar.f15297i : vVar.f15296h).execute(this);
    }

    public final c0 e(Object obj, DataSource dataSource) {
        Class<?> cls = obj.getClass();
        i iVar = this.f15257a;
        a0 a0VarC = iVar.c(cls);
        com.bumptech.glide.load.g gVar = this.o;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z = dataSource == DataSource.RESOURCE_DISK_CACHE || iVar.r;
            com.bumptech.glide.load.f fVar = com.bumptech.glide.load.resource.bitmap.n.f15422i;
            Boolean bool = (Boolean) gVar.c(fVar);
            if (bool == null || (bool.booleanValue() && !z)) {
                gVar = new com.bumptech.glide.load.g();
                com.bumptech.glide.util.c cVar = this.o.b;
                com.bumptech.glide.util.c cVar2 = gVar.b;
                cVar2.h(cVar);
                cVar2.put(fVar, Boolean.valueOf(z));
            }
        }
        com.bumptech.glide.load.g gVar2 = gVar;
        com.bumptech.glide.load.data.f fVarG = this.f15263h.a().g(obj);
        try {
            return a0VarC.a(this.f15267l, this.f15268m, gVar2, fVarG, new h0(this, dataSource));
        } finally {
            fVarG.c();
        }
    }

    public final void f() {
        c0 c0VarC;
        boolean zA;
        if (Log.isLoggable("DecodeJob", 2)) {
            i(this.t, "Retrieved data", "data: " + this.z + ", cache key: " + this.x + ", fetcher: " + this.B);
        }
        b0 b0Var = null;
        try {
            c0VarC = c(this.B, this.z, this.A);
        } catch (GlideException e2) {
            com.bumptech.glide.load.d dVar = this.y;
            DataSource dataSource = this.A;
            e2.b = dVar;
            e2.f15141c = dataSource;
            e2.f15142d = null;
            this.b.add(e2);
            c0VarC = null;
        }
        if (c0VarC == null) {
            l();
            return;
        }
        DataSource dataSource2 = this.A;
        if (c0VarC instanceof z) {
            ((z) c0VarC).b();
        }
        if (((b0) this.f15261f.f12686d) != null) {
            b0Var = (b0) b0.f15148e.acquire();
            b0Var.f15151d = false;
            b0Var.f15150c = true;
            b0Var.b = c0VarC;
            c0VarC = b0Var;
        }
        n();
        v vVar = this.p;
        synchronized (vVar) {
            vVar.o = c0VarC;
            vVar.p = dataSource2;
        }
        synchronized (vVar) {
            try {
                vVar.b.a();
                if (vVar.v) {
                    vVar.o.c();
                    vVar.f();
                } else {
                    if (vVar.f15290a.f15289a.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (vVar.q) {
                        throw new IllegalStateException("Already have resource");
                    }
                    com.google.android.material.shape.e eVar = vVar.f15293e;
                    c0 c0Var = vVar.o;
                    boolean z = vVar.f15300l;
                    w wVar = vVar.f15299k;
                    q qVar = vVar.f15291c;
                    eVar.getClass();
                    vVar.t = new x(c0Var, z, true, wVar, qVar);
                    vVar.q = true;
                    u uVar = vVar.f15290a;
                    uVar.getClass();
                    ArrayList<t> arrayList = new ArrayList(uVar.f15289a);
                    vVar.d(arrayList.size() + 1);
                    vVar.f15294f.d(vVar, vVar.f15299k, vVar.t);
                    for (t tVar : arrayList) {
                        tVar.b.execute(new s(vVar, tVar.f15288a));
                    }
                    vVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.r = DecodeJob$Stage.ENCODE;
        try {
            androidx.work.impl.model.z zVar = this.f15261f;
            if (((b0) zVar.f12686d) != null) {
                try {
                    this.f15259d.a().q((com.bumptech.glide.load.d) zVar.b, new com.facebook.applinks.c(9, (com.bumptech.glide.load.i) zVar.f12685c, (b0) zVar.f12686d, this.o));
                    ((b0) zVar.f12686d).e();
                } catch (Throwable th2) {
                    ((b0) zVar.f12686d).e();
                    throw th2;
                }
            }
            if (b0Var != null) {
                b0Var.e();
            }
            k kVar = this.f15262g;
            synchronized (kVar) {
                kVar.b = true;
                zA = kVar.a();
            }
            if (zA) {
                k();
            }
        } catch (Throwable th3) {
            if (b0Var == null) {
                throw th3;
            }
            b0Var.e();
            throw th3;
        }
    }

    public final h g() {
        int i2 = j.b[this.r.ordinal()];
        i iVar = this.f15257a;
        if (i2 == 1) {
            return new d0(iVar, this);
        }
        if (i2 == 2) {
            return new e(iVar.a(), iVar, this);
        }
        if (i2 == 3) {
            return new i0(iVar, this);
        }
        if (i2 == 4) {
            return null;
        }
        d2.n(this.r, "Unrecognized stage: ");
        return null;
    }

    public final DecodeJob$Stage h(DecodeJob$Stage decodeJob$Stage) {
        boolean z;
        boolean z2;
        int i2 = j.b[decodeJob$Stage.ordinal()];
        if (i2 == 1) {
            switch (this.n.f15277a) {
                case 0:
                case 2:
                default:
                    z = true;
                    break;
                case 1:
                    z = false;
                    break;
            }
            return z ? DecodeJob$Stage.DATA_CACHE : h(DecodeJob$Stage.DATA_CACHE);
        }
        if (i2 == 2) {
            return this.u ? DecodeJob$Stage.FINISHED : DecodeJob$Stage.SOURCE;
        }
        if (i2 == 3 || i2 == 4) {
            return DecodeJob$Stage.FINISHED;
        }
        if (i2 != 5) {
            com.facebook.appevents.h.g(decodeJob$Stage, "Unrecognized stage: ");
            return null;
        }
        switch (this.n.f15277a) {
            case 0:
            default:
                z2 = true;
                break;
            case 1:
            case 2:
                z2 = false;
                break;
        }
        return z2 ? DecodeJob$Stage.RESOURCE_CACHE : h(DecodeJob$Stage.RESOURCE_CACHE);
    }

    public final void i(long j2, String str, String str2) {
        StringBuilder sbZ = androidx.camera.camera2.internal.l.z(str, " in ");
        sbZ.append(com.bumptech.glide.util.h.a(j2));
        sbZ.append(", load key: ");
        sbZ.append(this.f15266k);
        sbZ.append(str2 != null ? ", ".concat(str2) : "");
        sbZ.append(", thread: ");
        sbZ.append(Thread.currentThread().getName());
        LogInstrumentation.v("DecodeJob", sbZ.toString());
    }

    public final void j() {
        boolean zA;
        n();
        GlideException glideException = new GlideException("Failed to load resource", new ArrayList(this.b));
        v vVar = this.p;
        synchronized (vVar) {
            vVar.r = glideException;
        }
        synchronized (vVar) {
            try {
                vVar.b.a();
                if (vVar.v) {
                    vVar.f();
                } else {
                    if (vVar.f15290a.f15289a.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (vVar.s) {
                        throw new IllegalStateException("Already failed once");
                    }
                    vVar.s = true;
                    w wVar = vVar.f15299k;
                    u uVar = vVar.f15290a;
                    uVar.getClass();
                    ArrayList<t> arrayList = new ArrayList(uVar.f15289a);
                    vVar.d(arrayList.size() + 1);
                    vVar.f15294f.d(vVar, wVar, null);
                    for (t tVar : arrayList) {
                        tVar.b.execute(new r(vVar, tVar.f15288a));
                    }
                    vVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        k kVar = this.f15262g;
        synchronized (kVar) {
            kVar.f15256c = true;
            zA = kVar.a();
        }
        if (zA) {
            k();
        }
    }

    public final void k() {
        k kVar = this.f15262g;
        synchronized (kVar) {
            kVar.b = false;
            kVar.f15255a = false;
            kVar.f15256c = false;
        }
        androidx.work.impl.model.z zVar = this.f15261f;
        zVar.b = null;
        zVar.f12685c = null;
        zVar.f12686d = null;
        i iVar = this.f15257a;
        iVar.f15236c = null;
        iVar.f15237d = null;
        iVar.n = null;
        iVar.f15240g = null;
        iVar.f15244k = null;
        iVar.f15242i = null;
        iVar.o = null;
        iVar.f15243j = null;
        iVar.p = null;
        iVar.f15235a.clear();
        iVar.f15245l = false;
        iVar.b.clear();
        iVar.f15246m = false;
        this.D = false;
        this.f15263h = null;
        this.f15264i = null;
        this.o = null;
        this.f15265j = null;
        this.f15266k = null;
        this.p = null;
        this.r = null;
        this.C = null;
        this.w = null;
        this.x = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.t = 0L;
        this.E = false;
        this.v = null;
        this.b.clear();
        this.f15260e.a(this);
    }

    public final void l() {
        this.w = Thread.currentThread();
        int i2 = com.bumptech.glide.util.h.b;
        this.t = SystemClock.elapsedRealtimeNanos();
        boolean zC = false;
        while (!this.E && this.C != null && !(zC = this.C.c())) {
            this.r = h(this.r);
            this.C = g();
            if (this.r == DecodeJob$Stage.SOURCE) {
                this.s = DecodeJob$RunReason.SWITCH_TO_SOURCE_SERVICE;
                v vVar = this.p;
                (vVar.f15301m ? vVar.f15297i : vVar.f15296h).execute(this);
                return;
            }
        }
        if ((this.r == DecodeJob$Stage.FINISHED || this.E) && !zC) {
            j();
        }
    }

    public final void m() {
        int i2 = j.f15253a[this.s.ordinal()];
        if (i2 == 1) {
            this.r = h(DecodeJob$Stage.INITIALIZE);
            this.C = g();
            l();
        } else if (i2 == 2) {
            l();
        } else if (i2 == 3) {
            f();
        } else {
            d2.n(this.s, "Unrecognized run reason: ");
        }
    }

    public final void n() {
        this.f15258c.a();
        if (this.D) {
            kotlinx.io.a.l("Already notified", this.b.isEmpty() ? null : (Throwable) androidx.camera.camera2.internal.l.g(1, this.b));
        } else {
            this.D = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.load.data.d dVar = this.B;
        try {
            try {
                try {
                    if (this.E) {
                        j();
                        if (dVar != null) {
                            dVar.c();
                            return;
                        }
                        return;
                    }
                    m();
                    if (dVar != null) {
                        dVar.c();
                    }
                } catch (Throwable th) {
                    if (Log.isLoggable("DecodeJob", 3)) {
                        LogInstrumentation.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.E + ", stage: " + this.r, th);
                    }
                    if (this.r != DecodeJob$Stage.ENCODE) {
                        this.b.add(th);
                        j();
                    }
                    if (!this.E) {
                        throw th;
                    }
                    throw th;
                }
            } catch (CallbackException e2) {
                throw e2;
            }
        } catch (Throwable th2) {
            if (dVar != null) {
                dVar.c();
            }
            throw th2;
        }
    }
}
