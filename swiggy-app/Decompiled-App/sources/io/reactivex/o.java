package io.reactivex;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements io.reactivex.disposables.b, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f86877a;
    public final r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Thread f86878c;

    public o(Runnable runnable, r rVar) {
        this.f86877a = runnable;
        this.b = rVar;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.f86878c == Thread.currentThread()) {
            r rVar = this.b;
            if (rVar instanceof io.reactivex.internal.schedulers.o) {
                io.reactivex.internal.schedulers.o oVar = (io.reactivex.internal.schedulers.o) rVar;
                if (oVar.b) {
                    return;
                }
                oVar.b = true;
                oVar.f86834a.shutdown();
                return;
            }
        }
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f86878c = Thread.currentThread();
        try {
            this.f86877a.run();
        } finally {
            dispose();
            this.f86878c = null;
        }
    }
}
