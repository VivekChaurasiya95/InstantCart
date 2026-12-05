package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

/* JADX INFO: loaded from: classes3.dex */
final class ObservableObserveOn$ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements io.reactivex.n, Runnable {
    private static final long serialVersionUID = 6576896619930983584L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.n f86685a;
    public final io.reactivex.r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f86686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public io.reactivex.internal.fuseable.g f86688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public io.reactivex.disposables.b f86689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Throwable f86690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f86691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f86692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f86693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f86694k;

    public ObservableObserveOn$ObserveOnObserver(io.reactivex.n nVar, io.reactivex.r rVar, boolean z, int i2) {
        this.f86685a = nVar;
        this.b = rVar;
        this.f86686c = z;
        this.f86687d = i2;
    }

    public final boolean a(boolean z, boolean z2, io.reactivex.n nVar) {
        if (this.f86692i) {
            this.f86688e.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.f86690g;
        if (this.f86686c) {
            if (!z2) {
                return false;
            }
            this.f86692i = true;
            if (th != null) {
                nVar.onError(th);
            } else {
                nVar.onComplete();
            }
            this.b.dispose();
            return true;
        }
        if (th != null) {
            this.f86692i = true;
            this.f86688e.clear();
            nVar.onError(th);
            this.b.dispose();
            return true;
        }
        if (!z2) {
            return false;
        }
        this.f86692i = true;
        nVar.onComplete();
        this.b.dispose();
        return true;
    }

    public final void b() {
        if (getAndIncrement() == 0) {
            this.b.a(this);
        }
    }

    @Override // io.reactivex.internal.fuseable.g
    public final void clear() {
        this.f86688e.clear();
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.f86692i) {
            return;
        }
        this.f86692i = true;
        this.f86689f.dispose();
        this.b.dispose();
        if (getAndIncrement() == 0) {
            this.f86688e.clear();
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86692i;
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean isEmpty() {
        return this.f86688e.isEmpty();
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        if (this.f86691h) {
            return;
        }
        this.f86691h = true;
        b();
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        if (this.f86691h) {
            com.facebook.appevents.j.G(th);
            return;
        }
        this.f86690g = th;
        this.f86691h = true;
        b();
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        if (this.f86691h) {
            return;
        }
        if (this.f86693j != 2) {
            this.f86688e.offer(obj);
        }
        b();
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.f86689f, bVar)) {
            this.f86689f = bVar;
            if (bVar instanceof io.reactivex.internal.fuseable.b) {
                io.reactivex.internal.fuseable.b bVar2 = (io.reactivex.internal.fuseable.b) bVar;
                int iRequestFusion = bVar2.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.f86693j = iRequestFusion;
                    this.f86688e = bVar2;
                    this.f86691h = true;
                    this.f86685a.onSubscribe(this);
                    b();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.f86693j = iRequestFusion;
                    this.f86688e = bVar2;
                    this.f86685a.onSubscribe(this);
                    return;
                }
            }
            this.f86688e = new io.reactivex.internal.queue.b(this.f86687d);
            this.f86685a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() {
        return this.f86688e.poll();
    }

    @Override // io.reactivex.internal.fuseable.c
    public final int requestFusion(int i2) {
        this.f86694k = true;
        return 2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.f86694k) {
            io.reactivex.internal.fuseable.g gVar = this.f86688e;
            io.reactivex.n nVar = this.f86685a;
            int iAddAndGet = 1;
            while (!a(this.f86691h, gVar.isEmpty(), nVar)) {
                while (true) {
                    boolean z = this.f86691h;
                    try {
                        Object objPoll = gVar.poll();
                        boolean z2 = objPoll == null;
                        if (a(z, z2, nVar)) {
                            return;
                        }
                        if (z2) {
                            break;
                        } else {
                            nVar.onNext(objPoll);
                        }
                    } catch (Throwable th) {
                        in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                        this.f86692i = true;
                        this.f86689f.dispose();
                        gVar.clear();
                        nVar.onError(th);
                        this.b.dispose();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            return;
        }
        int iAddAndGet2 = 1;
        while (!this.f86692i) {
            boolean z3 = this.f86691h;
            Throwable th2 = this.f86690g;
            if (!this.f86686c && z3 && th2 != null) {
                this.f86692i = true;
                this.f86685a.onError(this.f86690g);
                this.b.dispose();
                return;
            }
            this.f86685a.onNext(null);
            if (z3) {
                this.f86692i = true;
                Throwable th3 = this.f86690g;
                io.reactivex.n nVar2 = this.f86685a;
                if (th3 != null) {
                    nVar2.onError(th3);
                } else {
                    nVar2.onComplete();
                }
                this.b.dispose();
                return;
            }
            iAddAndGet2 = addAndGet(-iAddAndGet2);
            if (iAddAndGet2 == 0) {
                return;
            }
        }
    }
}
