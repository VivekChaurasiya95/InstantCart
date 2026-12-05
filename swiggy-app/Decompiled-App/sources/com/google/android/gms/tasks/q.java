package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.appset.zzq;
import com.google.android.gms.internal.location.zzbi;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class q extends Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21818a = new Object();
    public final com.bumptech.glide.manager.q b = new com.bumptech.glide.manager.q(3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f21820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f21821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Exception f21822f;

    @Override // com.google.android.gms.tasks.Task
    public final void a(Executor executor, d dVar) {
        this.b.h(new n(executor, dVar));
        y();
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(OnCompleteListener onCompleteListener) {
        this.b.h(new n(j.f21803a, onCompleteListener));
        y();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final void b(Executor executor, OnCompleteListener onCompleteListener) {
        this.b.h(new n(executor, onCompleteListener));
        y();
    }

    @Override // com.google.android.gms.tasks.Task
    public final q c(Activity activity, in.swiggy.android.perfkit.perfprofiling.network.a aVar) {
        n nVar = new n(j.f21803a, aVar);
        this.b.h(nVar);
        p.i(activity).j(nVar);
        y();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final q d(e eVar) {
        e(j.f21803a, eVar);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final q e(Executor executor, e eVar) {
        this.b.h(new n(executor, eVar));
        y();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final q f(AppCompatActivity appCompatActivity, in.swiggy.android.searchpagecommons.l lVar) {
        n nVar = new n((Executor) j.f21803a, (f) lVar);
        this.b.h(nVar);
        p.i(appCompatActivity).j(nVar);
        y();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final q g(f fVar) {
        h(j.f21803a, fVar);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final q h(Executor executor, f fVar) {
        this.b.h(new n(executor, fVar));
        y();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task i(Executor executor, c cVar) {
        q qVar = new q();
        this.b.h(new m(executor, cVar, qVar, 0));
        y();
        return qVar;
    }

    @Override // com.google.android.gms.tasks.Task
    public final void j(zzbi zzbiVar) {
        i(j.f21803a, zzbiVar);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task k(zzq zzqVar) {
        return l(j.f21803a, zzqVar);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task l(Executor executor, c cVar) {
        q qVar = new q();
        this.b.h(new m(executor, cVar, qVar, 1));
        y();
        return qVar;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception m() {
        Exception exc;
        synchronized (this.f21818a) {
            exc = this.f21822f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object n() {
        Object obj;
        synchronized (this.f21818a) {
            try {
                c0.l(this.f21819c, "Task is not yet complete");
                if (this.f21820d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f21822f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                obj = this.f21821e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object o() {
        Object obj;
        synchronized (this.f21818a) {
            try {
                c0.l(this.f21819c, "Task is not yet complete");
                if (this.f21820d) {
                    throw new CancellationException("Task is already canceled.");
                }
                boolean zIsInstance = IOException.class.isInstance(this.f21822f);
                Exception exc = this.f21822f;
                if (zIsInstance) {
                    throw ((Throwable) IOException.class.cast(exc));
                }
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                obj = this.f21821e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean p() {
        return this.f21820d;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean q() {
        boolean z;
        synchronized (this.f21818a) {
            z = this.f21819c;
        }
        return z;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean r() {
        boolean z;
        synchronized (this.f21818a) {
            try {
                z = false;
                if (this.f21819c && !this.f21820d && this.f21822f == null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task s(h hVar) {
        androidx.work.impl.utils.taskexecutor.b bVar = j.f21803a;
        q qVar = new q();
        this.b.h(new n(bVar, hVar, qVar));
        y();
        return qVar;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task t(Executor executor, h hVar) {
        q qVar = new q();
        this.b.h(new n(executor, hVar, qVar));
        y();
        return qVar;
    }

    public final void u(Object obj) {
        synchronized (this.f21818a) {
            if (this.f21819c) {
                throw DuplicateTaskCompletionException.a(this);
            }
            this.f21819c = true;
            this.f21821e = obj;
        }
        this.b.i(this);
    }

    public final boolean v(Object obj) {
        synchronized (this.f21818a) {
            try {
                if (this.f21819c) {
                    return false;
                }
                this.f21819c = true;
                this.f21821e = obj;
                this.b.i(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(Exception exc) {
        c0.j(exc, "Exception must not be null");
        synchronized (this.f21818a) {
            if (this.f21819c) {
                throw DuplicateTaskCompletionException.a(this);
            }
            this.f21819c = true;
            this.f21822f = exc;
        }
        this.b.i(this);
    }

    public final void x() {
        synchronized (this.f21818a) {
            try {
                if (this.f21819c) {
                    return;
                }
                this.f21819c = true;
                this.f21820d = true;
                this.b.i(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y() {
        synchronized (this.f21818a) {
            try {
                if (this.f21819c) {
                    this.b.i(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
