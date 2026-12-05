package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 extends io.reactivex.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.d f86619a;

    public k0(io.reactivex.d dVar) {
        this.f86619a = dVar;
    }

    @Override // io.reactivex.t
    public final void d(io.reactivex.u uVar) {
        this.f86619a.n(new j0(uVar));
    }

    public final io.reactivex.d f() {
        return new i0(this.f86619a);
    }
}
