package coil3.decode;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.sync.f f13534a;
    public final k b;

    public b(kotlinx.coroutines.sync.f fVar, k kVar) {
        this.f13534a = fVar;
        this.b = kVar;
    }

    @Override // coil3.decode.h
    public final i a(coil3.fetch.k kVar, coil3.request.l lVar) {
        return new c(kVar.f13604a, lVar, this.f13534a, this.b);
    }
}
