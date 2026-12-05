package androidx.camera.core.impl;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class q1 implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f1526h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f1527a;
    public final y0 b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f1529d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f1528c = new AtomicBoolean(true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1530e = f1526h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1531f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1532g = false;

    public q1(AtomicReference atomicReference, Executor executor, y0 y0Var) {
        this.f1529d = atomicReference;
        this.f1527a = executor;
        this.b = y0Var;
    }

    public final void a(int i2) {
        synchronized (this) {
            try {
                if (this.f1528c.get()) {
                    if (i2 <= this.f1531f) {
                        return;
                    }
                    this.f1531f = i2;
                    if (this.f1532g) {
                        return;
                    }
                    this.f1532g = true;
                    try {
                        this.f1527a.execute(this);
                    } catch (Throwable unused) {
                        synchronized (this) {
                            this.f1532g = false;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this) {
            try {
                if (!this.f1528c.get()) {
                    this.f1532g = false;
                    return;
                }
                Object obj = this.f1529d.get();
                int i2 = this.f1531f;
                while (true) {
                    if (!Objects.equals(this.f1530e, obj)) {
                        this.f1530e = obj;
                        boolean z = obj instanceof f;
                        y0 y0Var = this.b;
                        if (z) {
                            y0Var.onError(null);
                        } else {
                            y0Var.a(obj);
                        }
                    }
                    synchronized (this) {
                        try {
                            if (i2 == this.f1531f || !this.f1528c.get()) {
                                break;
                                break;
                            } else {
                                obj = this.f1529d.get();
                                i2 = this.f1531f;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                this.f1532g = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
