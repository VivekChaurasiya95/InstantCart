package io.reactivex.internal.observers;

import io.reactivex.h;
import io.reactivex.u;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends CountDownLatch implements u, io.reactivex.b, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f86454a;
    public Throwable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.reactivex.disposables.b f86455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f86456d;

    public b() {
        super(1);
    }

    public final Object a() {
        if (getCount() != 0) {
            try {
                await();
            } catch (InterruptedException e2) {
                this.f86456d = true;
                io.reactivex.disposables.b bVar = this.f86455c;
                if (bVar != null) {
                    bVar.dispose();
                }
                throw io.reactivex.internal.util.b.d(e2);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return this.f86454a;
        }
        throw io.reactivex.internal.util.b.d(th);
    }

    @Override // io.reactivex.h
    public final void onComplete() {
        countDown();
    }

    @Override // io.reactivex.u
    public final void onError(Throwable th) {
        this.b = th;
        countDown();
    }

    @Override // io.reactivex.u
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        this.f86455c = bVar;
        if (this.f86456d) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.u
    public final void onSuccess(Object obj) {
        this.f86454a = obj;
        countDown();
    }
}
