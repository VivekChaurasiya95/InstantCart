package io.reactivex;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements io.reactivex.disposables.b, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f86879a;
    public final r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f86880c;

    public p(Runnable runnable, r rVar) {
        this.f86879a = runnable;
        this.b = rVar;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        this.f86880c = true;
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86880c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f86880c) {
            return;
        }
        try {
            this.f86879a.run();
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
            this.b.dispose();
            throw io.reactivex.internal.util.b.d(th);
        }
    }
}
