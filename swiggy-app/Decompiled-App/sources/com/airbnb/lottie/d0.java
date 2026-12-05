package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Executor f14277e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f14278a = new LinkedHashSet(1);
    public final LinkedHashSet b = new LinkedHashSet(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f14279c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile c0 f14280d = null;

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            f14277e = new androidx.arch.core.executor.a(1);
        } else {
            f14277e = Executors.newCachedThreadPool(new com.airbnb.lottie.utils.e());
        }
    }

    public d0(Callable callable, boolean z) {
        if (z) {
            try {
                d((c0) callable.call());
                return;
            } catch (Throwable th) {
                d(new c0(th));
                return;
            }
        }
        Executor executor = f14277e;
        androidx.loader.content.c cVar = new androidx.loader.content.c(callable);
        cVar.b = this;
        executor.execute(cVar);
    }

    public final synchronized void a(z zVar) {
        Throwable th;
        try {
            c0 c0Var = this.f14280d;
            if (c0Var != null && (th = c0Var.b) != null) {
                zVar.onResult(th);
            }
            this.b.add(zVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(z zVar) {
        j jVar;
        try {
            c0 c0Var = this.f14280d;
            if (c0Var != null && (jVar = c0Var.f14140a) != null) {
                zVar.onResult(jVar);
            }
            this.f14278a.add(zVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c() {
        c0 c0Var = this.f14280d;
        if (c0Var == null) {
            return;
        }
        j jVar = c0Var.f14140a;
        if (jVar != null) {
            synchronized (this) {
                Iterator it = new ArrayList(this.f14278a).iterator();
                while (it.hasNext()) {
                    ((z) it.next()).onResult(jVar);
                }
            }
            return;
        }
        Throwable th = c0Var.b;
        synchronized (this) {
            ArrayList arrayList = new ArrayList(this.b);
            if (arrayList.isEmpty()) {
                com.airbnb.lottie.utils.d.c("Lottie encountered an error but no failure listener was added:", th);
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((z) it2.next()).onResult(th);
            }
        }
    }

    public final void d(c0 c0Var) {
        if (this.f14280d != null) {
            defpackage.e.f("A task may only be set once.");
            return;
        }
        this.f14280d = c0Var;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c();
        } else {
            this.f14279c.post(new androidx.activity.o(this, 26));
        }
    }

    public d0(j jVar) {
        d(new c0(jVar));
    }
}
