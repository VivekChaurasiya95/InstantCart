package com.google.android.gms.auth.api.signin.internal;

import android.os.AsyncTask;
import androidx.loader.content.ModernAsyncTask$Status;
import androidx.work.impl.model.p;
import com.google.android.gms.common.api.n;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.loader.app.b f20509a;
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20510c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20511d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20512e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Executor f20513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile androidx.loader.content.a f20514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile androidx.loader.content.a f20515h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Semaphore f20516i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Set f20517j;

    public c(SignInHubActivity signInHubActivity, Set set) {
        signInHubActivity.getApplicationContext();
        this.f20516i = new Semaphore(0);
        this.f20517j = set;
    }

    public final void a() {
        if (this.f20514g != null) {
            boolean z = this.b;
            if (!z) {
                if (z) {
                    c();
                } else {
                    this.f20512e = true;
                }
            }
            androidx.loader.content.a aVar = this.f20515h;
            androidx.loader.content.a aVar2 = this.f20514g;
            if (aVar != null) {
                aVar2.getClass();
                this.f20514g = null;
                return;
            }
            aVar2.getClass();
            androidx.loader.content.a aVar3 = this.f20514g;
            aVar3.f10892c.set(true);
            if (aVar3.f10891a.cancel(false)) {
                this.f20515h = this.f20514g;
            }
            this.f20514g = null;
        }
    }

    public final void b() {
        if (this.f20515h != null || this.f20514g == null) {
            return;
        }
        this.f20514g.getClass();
        if (this.f20513f == null) {
            this.f20513f = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        androidx.loader.content.a aVar = this.f20514g;
        Executor executor = this.f20513f;
        if (aVar.b == ModernAsyncTask$Status.PENDING) {
            aVar.b = ModernAsyncTask$Status.RUNNING;
            executor.execute(aVar.f10891a);
            return;
        }
        int i2 = androidx.loader.content.d.f10897a[aVar.b.ordinal()];
        if (i2 == 1) {
            defpackage.e.f("Cannot execute task: the task is already running.");
        } else if (i2 != 2) {
            defpackage.e.f("We should never reach this state");
        } else {
            defpackage.e.f("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
    }

    public final void c() {
        a();
        this.f20514g = new androidx.loader.content.a(this);
        b();
    }

    public final void d() {
        Iterator it = this.f20517j.iterator();
        if (it.hasNext()) {
            ((n) it.next()).getClass();
            p.k();
            return;
        }
        try {
            this.f20516i.tryAcquire(0, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            LogInstrumentation.i("GACSignInLoader", "Unexpected InterruptedException", e2);
            Thread.currentThread().interrupt();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        Class<?> cls = getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append(" id=0}");
        return sb.toString();
    }
}
