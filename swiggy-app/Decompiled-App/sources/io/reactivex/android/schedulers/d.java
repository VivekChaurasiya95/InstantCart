package io.reactivex.android.schedulers;

import android.os.Handler;
import com.facebook.appevents.j;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Runnable, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f86429a;
    public final Runnable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f86430c;

    public d(Handler handler, Runnable runnable) {
        this.f86429a = handler;
        this.b = runnable;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        this.f86429a.removeCallbacks(this);
        this.f86430c = true;
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86430c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.run();
        } catch (Throwable th) {
            j.G(th);
        }
    }
}
