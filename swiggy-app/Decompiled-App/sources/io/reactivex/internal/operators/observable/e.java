package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements io.reactivex.n, io.reactivex.internal.fuseable.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.n f86708a;
    public io.reactivex.disposables.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.reactivex.internal.fuseable.b f86709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f86710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f86711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f86712f;

    public e(io.reactivex.n nVar, Object obj, int i2) {
        this.f86711e = i2;
        this.f86708a = nVar;
        this.f86712f = obj;
    }

    @Override // io.reactivex.internal.fuseable.g
    public final void clear() {
        this.f86709c.clear();
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean isEmpty() {
        return this.f86709c.isEmpty();
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        if (this.f86710d) {
            return;
        }
        this.f86710d = true;
        this.f86708a.onComplete();
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        if (this.f86710d) {
            com.facebook.appevents.j.G(th);
        } else {
            this.f86710d = true;
            this.f86708a.onError(th);
        }
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        int i2 = this.f86711e;
        Object obj2 = this.f86712f;
        io.reactivex.n nVar = this.f86708a;
        switch (i2) {
            case 0:
                try {
                    if (((io.reactivex.functions.d) obj2).test(obj)) {
                        nVar.onNext(obj);
                    }
                } catch (Throwable th) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    this.b.dispose();
                    onError(th);
                    return;
                }
                break;
            default:
                if (!this.f86710d) {
                    try {
                        Object objApply = ((io.reactivex.functions.c) obj2).apply(obj);
                        io.reactivex.internal.functions.d.b(objApply, "The mapper function returned a null value.");
                        nVar.onNext(objApply);
                    } catch (Throwable th2) {
                        in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
                        this.b.dispose();
                        onError(th2);
                    }
                    break;
                }
                break;
        }
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.b, bVar)) {
            this.b = bVar;
            if (bVar instanceof io.reactivex.internal.fuseable.b) {
                this.f86709c = (io.reactivex.internal.fuseable.b) bVar;
            }
            this.f86708a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() {
        Object objPoll;
        int i2 = this.f86711e;
        Object obj = this.f86712f;
        switch (i2) {
            case 0:
                break;
            default:
                Object objPoll2 = this.f86709c.poll();
                if (objPoll2 == null) {
                    return null;
                }
                Object objApply = ((io.reactivex.functions.c) obj).apply(objPoll2);
                io.reactivex.internal.functions.d.b(objApply, "The mapper function returned a null value.");
                return objApply;
        }
        do {
            objPoll = this.f86709c.poll();
            if (objPoll != null) {
            }
            return objPoll;
        } while (!((io.reactivex.functions.d) obj).test(objPoll));
        return objPoll;
    }

    @Override // io.reactivex.internal.fuseable.c
    public int requestFusion(int i2) {
        switch (this.f86711e) {
        }
        return 0;
    }
}
