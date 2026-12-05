package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends io.reactivex.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.internal.disposables.b f86797a;
    public final io.reactivex.disposables.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.internal.disposables.b f86798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f86799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f86800e;

    public a(c cVar) {
        this.f86799d = cVar;
        io.reactivex.internal.disposables.b bVar = new io.reactivex.internal.disposables.b();
        this.f86797a = bVar;
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        this.b = aVar;
        io.reactivex.internal.disposables.b bVar2 = new io.reactivex.internal.disposables.b();
        this.f86798c = bVar2;
        bVar2.b(bVar);
        bVar2.b(aVar);
    }

    @Override // io.reactivex.r
    public final io.reactivex.disposables.b a(Runnable runnable) {
        return this.f86800e ? EmptyDisposable.INSTANCE : this.f86799d.d(runnable, 0L, TimeUnit.MILLISECONDS, this.f86797a);
    }

    @Override // io.reactivex.r
    public final io.reactivex.disposables.b b(Runnable runnable, long j2, TimeUnit timeUnit) {
        return this.f86800e ? EmptyDisposable.INSTANCE : this.f86799d.d(runnable, j2, timeUnit, this.b);
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.f86800e) {
            return;
        }
        this.f86800e = true;
        this.f86798c.dispose();
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86800e;
    }
}
