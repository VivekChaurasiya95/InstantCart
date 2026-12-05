package com.bumptech.glide.request;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import androidx.camera.camera2.internal.l;
import androidx.camera.core.impl.utils.p;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.load.engine.v;
import com.bumptech.glide.util.n;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class h implements c {
    public static final boolean D = Log.isLoggable("GlideRequest", 2);
    public int A;
    public boolean B;
    public final RuntimeException C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15563a;
    public final com.bumptech.glide.util.pool.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f15565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f15566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f15567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.bumptech.glide.h f15568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f15569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Class f15570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f15571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f15572k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f15573l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Priority f15574m;
    public final com.bumptech.glide.request.target.i n;
    public final List o;
    public final com.bumptech.glide.request.transition.e p;
    public final Executor q;
    public c0 r;
    public com.facebook.applinks.c s;
    public long t;
    public volatile q u;
    public SingleRequest$Status v;
    public Drawable w;
    public Drawable x;
    public Drawable y;
    public int z;

    public h(Context context, com.bumptech.glide.h hVar, Object obj, Object obj2, Class cls, a aVar, int i2, int i3, Priority priority, com.bumptech.glide.request.target.i iVar, f fVar, ArrayList arrayList, d dVar, q qVar, com.bumptech.glide.request.transition.e eVar, Executor executor) {
        this.f15563a = D ? String.valueOf(hashCode()) : null;
        this.b = new com.bumptech.glide.util.pool.e();
        this.f15564c = obj;
        this.f15567f = context;
        this.f15568g = hVar;
        this.f15569h = obj2;
        this.f15570i = cls;
        this.f15571j = aVar;
        this.f15572k = i2;
        this.f15573l = i3;
        this.f15574m = priority;
        this.n = iVar;
        this.f15565d = fVar;
        this.o = arrayList;
        this.f15566e = dVar;
        this.u = qVar;
        this.p = eVar;
        this.q = executor;
        this.v = SingleRequest$Status.PENDING;
        if (this.C == null && ((Map) hVar.f15081h.f330a).containsKey(com.bumptech.glide.e.class)) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // com.bumptech.glide.request.c
    public final boolean a() {
        boolean z;
        synchronized (this.f15564c) {
            z = this.v == SingleRequest$Status.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean b() {
        boolean z;
        synchronized (this.f15564c) {
            z = this.v == SingleRequest$Status.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean c() {
        boolean z;
        synchronized (this.f15564c) {
            z = this.v == SingleRequest$Status.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.c
    public final void clear() {
        synchronized (this.f15564c) {
            try {
                if (this.B) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.b.a();
                SingleRequest$Status singleRequest$Status = this.v;
                SingleRequest$Status singleRequest$Status2 = SingleRequest$Status.CLEARED;
                if (singleRequest$Status == singleRequest$Status2) {
                    return;
                }
                d();
                c0 c0Var = this.r;
                if (c0Var != null) {
                    this.r = null;
                } else {
                    c0Var = null;
                }
                d dVar = this.f15566e;
                if (dVar == null || dVar.j(this)) {
                    this.n.f(e());
                }
                this.v = singleRequest$Status2;
                if (c0Var != null) {
                    this.u.getClass();
                    q.f(c0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (this.B) {
            defpackage.e.f("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            return;
        }
        this.b.a();
        this.n.c(this);
        com.facebook.applinks.c cVar = this.s;
        if (cVar != null) {
            synchronized (((q) cVar.f16242d)) {
                ((v) cVar.b).g((h) cVar.f16241c);
            }
            this.s = null;
        }
    }

    public final Drawable e() {
        int i2;
        if (this.x == null) {
            a aVar = this.f15571j;
            Drawable drawable = aVar.f15543f;
            this.x = drawable;
            if (drawable == null && (i2 = aVar.f15544g) > 0) {
                Resources.Theme theme = aVar.r;
                Context context = this.f15567f;
                if (theme == null) {
                    theme = context.getTheme();
                }
                this.x = p.t(i2, context, theme);
            }
        }
        return this.x;
    }

    public final void f(String str) {
        StringBuilder sbZ = l.z(str, " this: ");
        sbZ.append(this.f15563a);
        LogInstrumentation.v("GlideRequest", sbZ.toString());
    }

    @Override // com.bumptech.glide.request.c
    public final boolean g(c cVar) {
        int i2;
        int i3;
        Object obj;
        Class cls;
        a aVar;
        Priority priority;
        int size;
        int i4;
        int i5;
        Object obj2;
        Class cls2;
        a aVar2;
        Priority priority2;
        int size2;
        boolean zEquals;
        if (!(cVar instanceof h)) {
            return false;
        }
        synchronized (this.f15564c) {
            try {
                i2 = this.f15572k;
                i3 = this.f15573l;
                obj = this.f15569h;
                cls = this.f15570i;
                aVar = this.f15571j;
                priority = this.f15574m;
                List list = this.o;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        h hVar = (h) cVar;
        synchronized (hVar.f15564c) {
            try {
                i4 = hVar.f15572k;
                i5 = hVar.f15573l;
                obj2 = hVar.f15569h;
                cls2 = hVar.f15570i;
                aVar2 = hVar.f15571j;
                priority2 = hVar.f15574m;
                List list2 = hVar.o;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i2 == i4 && i3 == i5) {
            char[] cArr = n.f15618a;
            if (obj == null) {
                zEquals = obj2 == null;
            } else {
                zEquals = obj.equals(obj2);
            }
            if (zEquals && cls.equals(cls2) && aVar.equals(aVar2) && priority == priority2 && size == size2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.c
    public final void h() {
        synchronized (this.f15564c) {
            try {
                if (this.B) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.b.a();
                int i2 = com.bumptech.glide.util.h.b;
                this.t = SystemClock.elapsedRealtimeNanos();
                if (this.f15569h == null) {
                    if (n.j(this.f15572k, this.f15573l)) {
                        this.z = this.f15572k;
                        this.A = this.f15573l;
                    }
                    if (this.y == null) {
                        this.f15571j.getClass();
                        this.y = null;
                    }
                    i(new GlideException("Received null model"), this.y == null ? 5 : 3);
                    return;
                }
                SingleRequest$Status singleRequest$Status = this.v;
                if (singleRequest$Status == SingleRequest$Status.RUNNING) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (singleRequest$Status == SingleRequest$Status.COMPLETE) {
                    j(this.r, DataSource.MEMORY_CACHE);
                    return;
                }
                List<f> list = this.o;
                if (list != null) {
                    for (f fVar : list) {
                    }
                }
                SingleRequest$Status singleRequest$Status2 = SingleRequest$Status.WAITING_FOR_SIZE;
                this.v = singleRequest$Status2;
                if (n.j(this.f15572k, this.f15573l)) {
                    l(this.f15572k, this.f15573l);
                } else {
                    this.n.d(this);
                }
                SingleRequest$Status singleRequest$Status3 = this.v;
                if (singleRequest$Status3 == SingleRequest$Status.RUNNING || singleRequest$Status3 == singleRequest$Status2) {
                    d dVar = this.f15566e;
                    if (dVar == null || dVar.d(this)) {
                        this.n.e(e());
                    }
                }
                if (D) {
                    f("finished run method in " + com.bumptech.glide.util.h.a(this.t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    public final void i(GlideException glideException, int i2) {
        boolean zI;
        boolean z;
        int i3;
        this.b.a();
        synchronized (this.f15564c) {
            try {
                glideException.getClass();
                int i4 = this.f15568g.f15082i;
                if (i4 <= i2) {
                    LogInstrumentation.w("Glide", "Load failed for [" + this.f15569h + "] with dimensions [" + this.z + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + this.A + "]", glideException);
                    if (i4 <= 4) {
                        glideException.e();
                    }
                }
                Drawable drawableE = null;
                this.s = null;
                this.v = SingleRequest$Status.FAILED;
                d dVar = this.f15566e;
                if (dVar != null) {
                    dVar.f(this);
                }
                boolean z2 = true;
                this.B = true;
                try {
                    List<f> list = this.o;
                    if (list != null) {
                        zI = false;
                        for (f fVar : list) {
                            Object obj = this.f15569h;
                            com.bumptech.glide.request.target.i iVar = this.n;
                            d dVar2 = this.f15566e;
                            zI |= fVar.i(glideException, obj, iVar, dVar2 == null || !dVar2.getRoot().a());
                        }
                    } else {
                        zI = false;
                    }
                    f fVar2 = this.f15565d;
                    if (fVar2 != null) {
                        Object obj2 = this.f15569h;
                        com.bumptech.glide.request.target.i iVar2 = this.n;
                        d dVar3 = this.f15566e;
                        if (fVar2.i(glideException, obj2, iVar2, dVar3 == null || !dVar3.getRoot().a())) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (!(z | zI)) {
                        d dVar4 = this.f15566e;
                        if (dVar4 != null && !dVar4.d(this)) {
                            z2 = false;
                        }
                        if (z2) {
                            if (this.f15569h == null) {
                                if (this.y == null) {
                                    this.f15571j.getClass();
                                    this.y = null;
                                }
                                drawableE = this.y;
                            }
                            if (drawableE == null) {
                                if (this.w == null) {
                                    a aVar = this.f15571j;
                                    Drawable drawable = aVar.f15541d;
                                    this.w = drawable;
                                    if (drawable == null && (i3 = aVar.f15542e) > 0) {
                                        Context context = this.f15567f;
                                        Resources.Theme theme = aVar.r;
                                        if (theme == null) {
                                            theme = context.getTheme();
                                        }
                                        this.w = p.t(i3, context, theme);
                                    }
                                }
                                drawableE = this.w;
                            }
                            if (drawableE == null) {
                                drawableE = e();
                            }
                            this.n.j(drawableE);
                        }
                    }
                    this.B = false;
                } catch (Throwable th) {
                    this.B = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.c
    public final boolean isRunning() {
        boolean z;
        synchronized (this.f15564c) {
            try {
                SingleRequest$Status singleRequest$Status = this.v;
                z = singleRequest$Status == SingleRequest$Status.RUNNING || singleRequest$Status == SingleRequest$Status.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void j(c0 c0Var, DataSource dataSource) {
        this.b.a();
        c0 c0Var2 = null;
        try {
            synchronized (this.f15564c) {
                try {
                    this.s = null;
                    if (c0Var == null) {
                        i(new GlideException("Expected to receive a Resource<R> with an object of " + this.f15570i + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = c0Var.get();
                    try {
                        if (obj == null || !this.f15570i.isAssignableFrom(obj.getClass())) {
                            this.r = null;
                            StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                            sb.append(this.f15570i);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(c0Var);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            i(new GlideException(sb.toString()), 5);
                        } else {
                            d dVar = this.f15566e;
                            if (dVar == null || dVar.e(this)) {
                                k(c0Var, obj, dataSource);
                                return;
                            } else {
                                this.r = null;
                                this.v = SingleRequest$Status.COMPLETE;
                            }
                        }
                        this.u.getClass();
                        q.f(c0Var);
                    } catch (Throwable th) {
                        c0Var2 = c0Var;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (c0Var2 != null) {
                this.u.getClass();
                q.f(c0Var2);
            }
            throw th3;
        }
    }

    public final void k(c0 c0Var, Object obj, DataSource dataSource) {
        boolean zK;
        boolean z = true;
        d dVar = this.f15566e;
        boolean z2 = dVar == null || !dVar.getRoot().a();
        this.v = SingleRequest$Status.COMPLETE;
        this.r = c0Var;
        if (this.f15568g.f15082i <= 3) {
            LogInstrumentation.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + dataSource + " for " + this.f15569h + " with size [" + this.z + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + this.A + "] in " + com.bumptech.glide.util.h.a(this.t) + " ms");
        }
        if (dVar != null) {
            dVar.i(this);
        }
        this.B = true;
        try {
            List list = this.o;
            if (list != null) {
                Iterator it = list.iterator();
                zK = false;
                while (it.hasNext()) {
                    Object obj2 = obj;
                    DataSource dataSource2 = dataSource;
                    zK |= ((f) it.next()).k(obj2, this.f15569h, this.n, dataSource2, z2);
                    obj = obj2;
                    dataSource = dataSource2;
                }
            } else {
                zK = false;
            }
            Object obj3 = obj;
            DataSource dataSource3 = dataSource;
            f fVar = this.f15565d;
            if (fVar == null || !fVar.k(obj3, this.f15569h, this.n, dataSource3, z2)) {
                z = false;
            }
            if (!(zK | z)) {
                this.n.g(obj3, this.p.a(dataSource3));
            }
        } finally {
            this.B = false;
        }
    }

    public final void l(int i2, int i3) {
        Object obj;
        int iRound = i2;
        this.b.a();
        Object obj2 = this.f15564c;
        synchronized (obj2) {
            try {
                try {
                    boolean z = D;
                    if (z) {
                        f("Got onSizeReady in " + com.bumptech.glide.util.h.a(this.t));
                    }
                    if (this.v != SingleRequest$Status.WAITING_FOR_SIZE) {
                        return;
                    }
                    SingleRequest$Status singleRequest$Status = SingleRequest$Status.RUNNING;
                    this.v = singleRequest$Status;
                    this.f15571j.getClass();
                    if (iRound != Integer.MIN_VALUE) {
                        iRound = Math.round(iRound * 1.0f);
                    }
                    this.z = iRound;
                    this.A = i3 == Integer.MIN_VALUE ? i3 : Math.round(1.0f * i3);
                    if (z) {
                        f("finished setup for calling load in " + com.bumptech.glide.util.h.a(this.t));
                    }
                    q qVar = this.u;
                    com.bumptech.glide.h hVar = this.f15568g;
                    Object obj3 = this.f15569h;
                    a aVar = this.f15571j;
                    try {
                        try {
                            try {
                                try {
                                    this.s = qVar.a(hVar, obj3, aVar.f15548k, this.z, this.A, aVar.p, this.f15570i, this.f15574m, aVar.b, aVar.o, aVar.f15549l, aVar.u, aVar.n, aVar.f15545h, aVar.v, aVar.t, this, this.q);
                                    if (this.v != singleRequest$Status) {
                                        this.s = null;
                                    }
                                    if (z) {
                                        f("finished onSizeReady in " + com.bumptech.glide.util.h.a(this.t));
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    obj = obj2;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                obj = obj2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            obj = obj2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = obj2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                obj = obj2;
            }
        }
    }

    @Override // com.bumptech.glide.request.c
    public final void pause() {
        synchronized (this.f15564c) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.f15564c) {
            obj = this.f15569h;
            cls = this.f15570i;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
