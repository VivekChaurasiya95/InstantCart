package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends io.reactivex.internal.subscribers.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.functions.b f86620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.functions.b f86621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.reactivex.functions.a f86622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.functions.a f86623h;

    public l(io.reactivex.internal.fuseable.a aVar, io.reactivex.functions.b bVar, io.reactivex.functions.b bVar2, io.reactivex.internal.functions.a aVar2, io.reactivex.internal.functions.a aVar3) {
        super(aVar);
        this.f86620e = bVar;
        this.f86621f = bVar2;
        this.f86622g = aVar2;
        this.f86623h = aVar3;
    }

    @Override // io.reactivex.internal.fuseable.a
    public final boolean b(Object obj) {
        if (this.f86858d) {
            return false;
        }
        try {
            this.f86620e.accept(obj);
            return this.f86856a.b(obj);
        } catch (Throwable th) {
            a(th);
            return false;
        }
    }

    @Override // io.reactivex.internal.subscribers.a, org.reactivestreams.b
    public final void onComplete() {
        if (this.f86858d) {
            return;
        }
        try {
            this.f86622g.run();
            this.f86858d = true;
            this.f86856a.onComplete();
            try {
                this.f86623h.run();
            } catch (Throwable th) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                com.facebook.appevents.j.G(th);
            }
        } catch (Throwable th2) {
            a(th2);
        }
    }

    @Override // io.reactivex.internal.subscribers.a, org.reactivestreams.b
    public final void onError(Throwable th) {
        io.reactivex.internal.fuseable.a aVar = this.f86856a;
        if (this.f86858d) {
            com.facebook.appevents.j.G(th);
            return;
        }
        this.f86858d = true;
        try {
            this.f86621f.accept(th);
            aVar.onError(th);
        } catch (Throwable th2) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
            aVar.onError(new CompositeException(th, th2));
        }
        try {
            this.f86623h.run();
        } catch (Throwable th3) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th3);
            com.facebook.appevents.j.G(th3);
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86858d) {
            return;
        }
        try {
            this.f86620e.accept(obj);
            this.f86856a.onNext(obj);
        } catch (Throwable th) {
            a(th);
        }
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() throws Exception {
        io.reactivex.functions.b bVar = this.f86621f;
        io.reactivex.functions.a aVar = this.f86623h;
        try {
            Object objPoll = this.f86857c.poll();
            if (objPoll == null) {
                return objPoll;
            }
            try {
                this.f86620e.accept(objPoll);
                aVar.run();
                return objPoll;
            } catch (Throwable th) {
                try {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    try {
                        bVar.accept(th);
                        Throwable th2 = io.reactivex.internal.util.b.f86876a;
                        if (th instanceof Exception) {
                            throw th;
                        }
                        throw th;
                    } catch (Throwable th3) {
                        throw new CompositeException(th, th3);
                    }
                } catch (Throwable th4) {
                    aVar.run();
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th5);
            try {
                bVar.accept(th5);
                Throwable th6 = io.reactivex.internal.util.b.f86876a;
                if (th5 instanceof Exception) {
                    throw th5;
                }
                throw th5;
            } catch (Throwable th7) {
                throw new CompositeException(th5, th7);
            }
        }
    }
}
