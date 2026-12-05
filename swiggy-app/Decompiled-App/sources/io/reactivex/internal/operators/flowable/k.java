package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.apps.swiggy.a f86617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.apps.swiggy.a f86618d;

    public k(io.reactivex.d dVar) {
        super(dVar);
        this.f86617c = io.reactivex.internal.functions.c.f86440a;
        this.f86618d = io.reactivex.internal.functions.d.f86445a;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        boolean z = fVar instanceof io.reactivex.internal.fuseable.a;
        in.swiggy.android.apps.swiggy.a aVar = this.f86618d;
        in.swiggy.android.apps.swiggy.a aVar2 = this.f86617c;
        io.reactivex.d dVar = this.b;
        if (z) {
            dVar.n(new i((io.reactivex.internal.fuseable.a) fVar, aVar2, aVar));
        } else {
            dVar.n(new j(fVar, aVar2, aVar));
        }
    }
}
