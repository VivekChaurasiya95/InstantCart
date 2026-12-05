package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f12577l = androidx.work.r.g("Processor");
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.b f12579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.impl.utils.taskexecutor.c f12580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WorkDatabase f12581e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f12583g = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f12582f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f12585i = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f12586j = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PowerManager.WakeLock f12578a = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f12587k = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f12584h = new HashMap();

    public e(Context context, androidx.work.b bVar, androidx.work.impl.utils.taskexecutor.c cVar, WorkDatabase workDatabase) {
        this.b = context;
        this.f12579c = bVar;
        this.f12580d = cVar;
        this.f12581e = workDatabase;
    }

    public static boolean d(String str, c0 c0Var, int i2) {
        String str2 = f12577l;
        if (c0Var == null) {
            androidx.work.r.e().a(str2, "WorkerWrapper could not be found for " + str);
            return false;
        }
        c0Var.n.x(new WorkerStoppedException(i2));
        androidx.work.r.e().a(str2, "WorkerWrapper interrupted for " + str);
        return true;
    }

    public final void a(a aVar) {
        synchronized (this.f12587k) {
            this.f12586j.add(aVar);
        }
    }

    public final c0 b(String str) {
        c0 c0Var = (c0) this.f12582f.remove(str);
        boolean z = c0Var != null;
        if (!z) {
            c0Var = (c0) this.f12583g.remove(str);
        }
        this.f12584h.remove(str);
        if (z) {
            synchronized (this.f12587k) {
                try {
                    if (this.f12582f.isEmpty()) {
                        try {
                            this.b.startService(androidx.work.impl.foreground.a.b(this.b));
                        } catch (Throwable th) {
                            androidx.work.r.e().d(f12577l, "Unable to stop foreground service", th);
                        }
                        PowerManager.WakeLock wakeLock = this.f12578a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.f12578a = null;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return c0Var;
    }

    public final c0 c(String str) {
        c0 c0Var = (c0) this.f12582f.get(str);
        return c0Var == null ? (c0) this.f12583g.get(str) : c0Var;
    }

    public final boolean e(String str) {
        boolean z;
        synchronized (this.f12587k) {
            z = c(str) != null;
        }
        return z;
    }

    public final void f(a aVar) {
        synchronized (this.f12587k) {
            this.f12586j.remove(aVar);
        }
    }

    public final void g(androidx.work.impl.model.k kVar) {
        this.f12580d.f12778d.execute(new androidx.appcompat.app.q(29, this, kVar));
    }

    public final boolean h(k kVar, androidx.work.impl.model.z zVar) {
        androidx.work.impl.model.k kVar2 = kVar.f12610a;
        String str = kVar2.f12632a;
        ArrayList arrayList = new ArrayList();
        androidx.work.impl.model.s sVar = (androidx.work.impl.model.s) this.f12581e.u(new androidx.compose.foundation.relocation.b(new c(this, arrayList, str), 17));
        int i2 = 0;
        if (sVar == null) {
            androidx.work.r.e().h(f12577l, "Didn't find WorkSpec for id " + kVar2);
            g(kVar2);
            return false;
        }
        synchronized (this.f12587k) {
            try {
                if (e(str)) {
                    Set set = (Set) this.f12584h.get(str);
                    if (((k) set.iterator().next()).f12610a.b == kVar2.b) {
                        set.add(kVar);
                        androidx.work.r.e().a(f12577l, "Work " + kVar2 + " is already enqueued for processing");
                    } else {
                        g(kVar2);
                    }
                    return false;
                }
                if (sVar.t != kVar2.b) {
                    g(kVar2);
                    return false;
                }
                w wVar = new w(this.b, this.f12579c, this.f12580d, this, this.f12581e, sVar, arrayList);
                if (zVar != null) {
                    wVar.f12791h = zVar;
                }
                c0 c0Var = new c0(wVar);
                androidx.concurrent.futures.m mVarJ = com.facebook.appevents.cloudbridge.c.J(c0Var.f12506e.b.plus(kotlinx.coroutines.n.b()), new WorkerWrapper$launch$1(c0Var, null));
                mVarJ.addListener(new d(i2, this, mVarJ, c0Var), this.f12580d.f12778d);
                this.f12583g.put(str, c0Var);
                HashSet hashSet = new HashSet();
                hashSet.add(kVar);
                this.f12584h.put(str, hashSet);
                androidx.work.r.e().a(f12577l, e.class.getSimpleName() + ": processing " + kVar2);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
