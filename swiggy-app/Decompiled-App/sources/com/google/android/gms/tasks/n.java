package com.google.android.gms.tasks;

import androidx.appcompat.app.y;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class n implements o, f, e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21815a;
    public final Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f21816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f21817d;

    public n(Executor executor, d dVar) {
        this.f21815a = 0;
        this.f21816c = new Object();
        this.b = executor;
        this.f21817d = dVar;
    }

    @Override // com.google.android.gms.tasks.o
    public final void a(Task task) {
        switch (this.f21815a) {
            case 0:
                if (task.p()) {
                    synchronized (this.f21816c) {
                        try {
                            if (((d) this.f21817d) != null) {
                                this.b.execute(new y(this, 28));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
            case 1:
                synchronized (this.f21816c) {
                    try {
                        if (((OnCompleteListener) this.f21817d) == null) {
                            return;
                        }
                        this.b.execute(new androidx.emoji.text.h(9, this, task));
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                if (task.r() || task.p()) {
                    return;
                }
                synchronized (this.f21816c) {
                    try {
                        if (((e) this.f21817d) != null) {
                            this.b.execute(new androidx.emoji.text.h(10, this, task));
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            case 3:
                if (task.r()) {
                    synchronized (this.f21816c) {
                        try {
                            if (((f) this.f21817d) != null) {
                                this.b.execute(new androidx.emoji.text.h(11, this, task));
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    return;
                }
                return;
            default:
                this.b.execute(new androidx.emoji.text.h(12, this, task));
                return;
        }
    }

    @Override // com.google.android.gms.tasks.d
    public void onCanceled() {
        ((q) this.f21817d).x();
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        ((q) this.f21817d).w(exc);
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        ((q) this.f21817d).u(obj);
    }

    @Override // com.google.android.gms.tasks.o
    public final void zzb() {
        switch (this.f21815a) {
            case 0:
                synchronized (this.f21816c) {
                    this.f21817d = null;
                    break;
                }
                return;
            case 1:
                synchronized (this.f21816c) {
                    this.f21817d = null;
                    break;
                }
                return;
            case 2:
                synchronized (this.f21816c) {
                    this.f21817d = null;
                    break;
                }
                return;
            case 3:
                synchronized (this.f21816c) {
                    this.f21817d = null;
                    break;
                }
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public n(Executor executor, OnCompleteListener onCompleteListener) {
        this.f21815a = 1;
        this.f21816c = new Object();
        this.b = executor;
        this.f21817d = onCompleteListener;
    }

    public n(Executor executor, e eVar) {
        this.f21815a = 2;
        this.f21816c = new Object();
        this.b = executor;
        this.f21817d = eVar;
    }

    public n(Executor executor, f fVar) {
        this.f21815a = 3;
        this.f21816c = new Object();
        this.b = executor;
        this.f21817d = fVar;
    }

    public n(Executor executor, h hVar, q qVar) {
        this.f21815a = 4;
        this.b = executor;
        this.f21816c = hVar;
        this.f21817d = qVar;
    }
}
