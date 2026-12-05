package androidx.appcompat.app;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f297a;
    public final ArrayDeque b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f300e;

    public r(Executor executor) {
        this.f297a = 1;
        this.f300e = executor;
        this.b = new ArrayDeque();
        this.f299d = new Object();
    }

    public final void a() {
        switch (this.f297a) {
            case 0:
                synchronized (this.f299d) {
                    try {
                        Runnable runnable = (Runnable) this.b.poll();
                        this.f298c = runnable;
                        if (runnable != null) {
                            ((s) this.f300e).execute(runnable);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                Runnable runnable2 = (Runnable) this.b.poll();
                this.f298c = runnable2;
                if (runnable2 != null) {
                    this.f300e.execute(runnable2);
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        boolean z = false;
        Object[] objArr = 0;
        switch (this.f297a) {
            case 0:
                synchronized (this.f299d) {
                    try {
                        this.b.add(new q(objArr == true ? 1 : 0, this, runnable));
                        if (this.f298c == null) {
                            a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                synchronized (this.f299d) {
                    try {
                        this.b.add(new androidx.emoji.text.h(this, runnable, z, 2));
                        if (this.f298c == null) {
                            a();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    public r(s sVar) {
        this.f297a = 0;
        this.f299d = new Object();
        this.b = new ArrayDeque();
        this.f300e = sVar;
    }
}
