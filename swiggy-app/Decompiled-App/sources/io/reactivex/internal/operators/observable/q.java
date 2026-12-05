package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends io.reactivex.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.j f86730a;

    public q(io.reactivex.j jVar) {
        this.f86730a = jVar;
    }

    @Override // io.reactivex.g
    public final void b(io.reactivex.h hVar) {
        this.f86730a.subscribe(new p(hVar, 0));
    }
}
