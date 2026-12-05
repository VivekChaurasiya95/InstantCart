package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends io.reactivex.internal.subscribers.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f86645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f86646f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(io.reactivex.internal.fuseable.a aVar, Object obj, int i2) {
        super(aVar);
        this.f86645e = i2;
        this.f86646f = obj;
    }

    @Override // io.reactivex.internal.fuseable.a
    public final boolean b(Object obj) {
        int i2 = this.f86645e;
        io.reactivex.internal.fuseable.a aVar = this.f86856a;
        Object obj2 = this.f86646f;
        switch (i2) {
            case 0:
                if (!this.f86858d) {
                    try {
                        if (((io.reactivex.functions.d) obj2).test(obj) && aVar.b(obj)) {
                            return true;
                        }
                    } catch (Throwable th) {
                        a(th);
                        return true;
                    }
                }
                return false;
            default:
                if (this.f86858d) {
                    return false;
                }
                try {
                    Object objApply = ((io.reactivex.functions.c) obj2).apply(obj);
                    io.reactivex.internal.functions.d.b(objApply, "The mapper function returned a null value.");
                    return aVar.b(objApply);
                } catch (Throwable th2) {
                    a(th2);
                    return true;
                }
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        switch (this.f86645e) {
            case 0:
                if (!b(obj)) {
                    this.b.request(1L);
                }
                break;
            default:
                if (!this.f86858d) {
                    try {
                        Object objApply = ((io.reactivex.functions.c) this.f86646f).apply(obj);
                        io.reactivex.internal.functions.d.b(objApply, "The mapper function returned a null value.");
                        this.f86856a.onNext(objApply);
                    } catch (Throwable th) {
                        a(th);
                    }
                    break;
                }
                break;
        }
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() {
        Object objPoll;
        int i2 = this.f86645e;
        Object obj = this.f86646f;
        switch (i2) {
            case 0:
                io.reactivex.internal.fuseable.d dVar = this.f86857c;
                io.reactivex.functions.d dVar2 = (io.reactivex.functions.d) obj;
                do {
                    objPoll = dVar.poll();
                    if (objPoll == null) {
                        return null;
                    }
                } while (!dVar2.test(objPoll));
                return objPoll;
            default:
                Object objPoll2 = this.f86857c.poll();
                if (objPoll2 == null) {
                    return null;
                }
                Object objApply = ((io.reactivex.functions.c) obj).apply(objPoll2);
                io.reactivex.internal.functions.d.b(objApply, "The mapper function returned a null value.");
                return objApply;
        }
    }
}
