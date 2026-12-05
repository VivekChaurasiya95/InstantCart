package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes3.dex */
public final class z extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.functions.c f86657c;

    public z(io.reactivex.d dVar, io.reactivex.functions.c cVar) {
        super(dVar);
        this.f86657c = cVar;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        boolean z = fVar instanceof io.reactivex.internal.fuseable.a;
        io.reactivex.functions.c cVar = this.f86657c;
        io.reactivex.d dVar = this.b;
        if (z) {
            dVar.n(new q((io.reactivex.internal.fuseable.a) fVar, cVar, 1));
        } else {
            dVar.n(new y(fVar, cVar));
        }
    }
}
