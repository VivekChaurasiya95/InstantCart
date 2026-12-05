package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.functions.b f86632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.functions.b f86633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.internal.functions.a f86634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.internal.functions.a f86635f;

    public n(io.reactivex.d dVar, io.reactivex.functions.b bVar, io.reactivex.functions.b bVar2) {
        super(dVar);
        this.f86632c = bVar;
        this.f86633d = bVar2;
        io.reactivex.internal.functions.a aVar = io.reactivex.internal.functions.c.f86441c;
        this.f86634e = aVar;
        this.f86635f = aVar;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        boolean z = fVar instanceof io.reactivex.internal.fuseable.a;
        io.reactivex.d dVar = this.b;
        io.reactivex.functions.b bVar = this.f86632c;
        if (z) {
            dVar.n(new l((io.reactivex.internal.fuseable.a) fVar, bVar, this.f86633d, this.f86634e, this.f86635f));
        } else {
            dVar.n(new m(fVar, bVar, this.f86633d, this.f86634e, this.f86635f));
        }
    }
}
