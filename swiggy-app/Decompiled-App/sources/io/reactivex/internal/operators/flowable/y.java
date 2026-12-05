package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes3.dex */
public final class y extends io.reactivex.internal.subscribers.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.functions.c f86656e;

    public y(org.reactivestreams.b bVar, io.reactivex.functions.c cVar) {
        super(bVar);
        this.f86656e = cVar;
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86861d) {
            return;
        }
        try {
            Object objApply = this.f86656e.apply(obj);
            io.reactivex.internal.functions.d.b(objApply, "The mapper function returned a null value.");
            this.f86859a.onNext(objApply);
        } catch (Throwable th) {
            a(th);
        }
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() {
        Object objPoll = this.f86860c.poll();
        if (objPoll == null) {
            return null;
        }
        Object objApply = this.f86656e.apply(objPoll);
        io.reactivex.internal.functions.d.b(objApply, "The mapper function returned a null value.");
        return objApply;
    }
}
