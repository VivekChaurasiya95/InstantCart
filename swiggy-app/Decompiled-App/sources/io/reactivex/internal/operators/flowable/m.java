package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends io.reactivex.internal.subscribers.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.functions.b f86626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.functions.b f86627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.reactivex.functions.a f86628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.functions.a f86629h;

    public m(org.reactivestreams.b bVar, io.reactivex.functions.b bVar2, io.reactivex.functions.b bVar3, io.reactivex.internal.functions.a aVar, io.reactivex.internal.functions.a aVar2) {
        super(bVar);
        this.f86626e = bVar2;
        this.f86627f = bVar3;
        this.f86628g = aVar;
        this.f86629h = aVar2;
    }

    @Override // io.reactivex.internal.subscribers.b, org.reactivestreams.b
    public final void onComplete() {
        if (this.f86861d) {
            return;
        }
        try {
            this.f86628g.run();
            this.f86861d = true;
            this.f86859a.onComplete();
            try {
                this.f86629h.run();
            } catch (Throwable th) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                com.facebook.appevents.j.G(th);
            }
        } catch (Throwable th2) {
            a(th2);
        }
    }

    @Override // io.reactivex.internal.subscribers.b, org.reactivestreams.b
    public final void onError(Throwable th) {
        org.reactivestreams.b bVar = this.f86859a;
        if (this.f86861d) {
            com.facebook.appevents.j.G(th);
            return;
        }
        this.f86861d = true;
        try {
            this.f86627f.accept(th);
            bVar.onError(th);
        } catch (Throwable th2) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
            bVar.onError(new CompositeException(th, th2));
        }
        try {
            this.f86629h.run();
        } catch (Throwable th3) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th3);
            com.facebook.appevents.j.G(th3);
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86861d) {
            return;
        }
        try {
            this.f86626e.accept(obj);
            this.f86859a.onNext(obj);
        } catch (Throwable th) {
            a(th);
        }
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() throws Exception {
        io.reactivex.functions.b bVar = this.f86627f;
        io.reactivex.functions.a aVar = this.f86629h;
        try {
            Object objPoll = this.f86860c.poll();
            if (objPoll == null) {
                return objPoll;
            }
            try {
                this.f86626e.accept(objPoll);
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
