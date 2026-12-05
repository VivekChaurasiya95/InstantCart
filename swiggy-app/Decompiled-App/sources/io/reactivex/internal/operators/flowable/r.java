package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends io.reactivex.internal.subscribers.b implements io.reactivex.internal.fuseable.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.functions.d f86647e;

    public r(org.reactivestreams.b bVar, io.reactivex.functions.d dVar) {
        super(bVar);
        this.f86647e = dVar;
    }

    @Override // io.reactivex.internal.fuseable.a
    public final boolean b(Object obj) {
        if (this.f86861d) {
            return false;
        }
        try {
            boolean zTest = this.f86647e.test(obj);
            if (zTest) {
                this.f86859a.onNext(obj);
            }
            return zTest;
        } catch (Throwable th) {
            a(th);
            return true;
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (b(obj)) {
            return;
        }
        this.b.request(1L);
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() {
        Object objPoll;
        io.reactivex.internal.fuseable.d dVar = this.f86860c;
        do {
            objPoll = dVar.poll();
            if (objPoll == null) {
                return null;
            }
        } while (!this.f86647e.test(objPoll));
        return objPoll;
    }
}
