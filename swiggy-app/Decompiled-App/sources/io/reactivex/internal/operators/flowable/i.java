package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends io.reactivex.internal.subscribers.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.functions.c f86605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.apps.swiggy.a f86606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f86607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f86608h;

    public i(io.reactivex.internal.fuseable.a aVar, in.swiggy.android.apps.swiggy.a aVar2, in.swiggy.android.apps.swiggy.a aVar3) {
        super(aVar);
        this.f86605e = aVar2;
        this.f86606f = aVar3;
    }

    @Override // io.reactivex.internal.fuseable.a
    public final boolean b(Object obj) {
        if (this.f86858d) {
            return false;
        }
        try {
            Object objApply = this.f86605e.apply(obj);
            if (this.f86608h) {
                in.swiggy.android.apps.swiggy.a aVar = this.f86606f;
                Object obj2 = this.f86607g;
                aVar.getClass();
                boolean zA = io.reactivex.internal.functions.d.a(obj2, objApply);
                this.f86607g = objApply;
                if (zA) {
                    return false;
                }
            } else {
                this.f86608h = true;
                this.f86607g = objApply;
            }
            this.f86856a.onNext(obj);
            return true;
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
        while (true) {
            Object objPoll = this.f86857c.poll();
            if (objPoll == null) {
                return null;
            }
            Object objApply = this.f86605e.apply(objPoll);
            if (!this.f86608h) {
                this.f86608h = true;
                this.f86607g = objApply;
                return objPoll;
            }
            Object obj = this.f86607g;
            this.f86606f.getClass();
            if (!io.reactivex.internal.functions.d.a(obj, objApply)) {
                this.f86607g = objApply;
                return objPoll;
            }
            this.f86607g = objApply;
            this.b.request(1L);
        }
    }

    @Override // io.reactivex.internal.subscribers.a, io.reactivex.internal.fuseable.c
    public final int requestFusion(int i2) {
        return 0;
    }
}
