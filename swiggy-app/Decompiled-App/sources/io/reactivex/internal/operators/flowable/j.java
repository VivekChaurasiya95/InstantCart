package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends io.reactivex.internal.subscribers.b implements io.reactivex.internal.fuseable.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.functions.c f86610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.apps.swiggy.a f86611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f86612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f86613h;

    public j(org.reactivestreams.b bVar, in.swiggy.android.apps.swiggy.a aVar, in.swiggy.android.apps.swiggy.a aVar2) {
        super(bVar);
        this.f86610e = aVar;
        this.f86611f = aVar2;
    }

    @Override // io.reactivex.internal.fuseable.a
    public final boolean b(Object obj) {
        if (this.f86861d) {
            return false;
        }
        try {
            Object objApply = this.f86610e.apply(obj);
            if (this.f86613h) {
                in.swiggy.android.apps.swiggy.a aVar = this.f86611f;
                Object obj2 = this.f86612g;
                aVar.getClass();
                boolean zA = io.reactivex.internal.functions.d.a(obj2, objApply);
                this.f86612g = objApply;
                if (zA) {
                    return false;
                }
            } else {
                this.f86613h = true;
                this.f86612g = objApply;
            }
            this.f86859a.onNext(obj);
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
            Object objPoll = this.f86860c.poll();
            if (objPoll == null) {
                return null;
            }
            Object objApply = this.f86610e.apply(objPoll);
            if (!this.f86613h) {
                this.f86613h = true;
                this.f86612g = objApply;
                return objPoll;
            }
            Object obj = this.f86612g;
            this.f86611f.getClass();
            if (!io.reactivex.internal.functions.d.a(obj, objApply)) {
                this.f86612g = objApply;
                return objPoll;
            }
            this.f86612g = objApply;
            this.b.request(1L);
        }
    }

    @Override // io.reactivex.internal.subscribers.b, io.reactivex.internal.fuseable.c
    public final int requestFusion(int i2) {
        return 0;
    }
}
