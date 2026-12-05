package coil.decode;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.sync.f f13125a = kotlinx.coroutines.sync.g.a(4);

    @Override // coil.decode.g
    public final h a(coil.fetch.l lVar, coil.request.n nVar, coil.g gVar) {
        return new d(lVar.f13205a, nVar, this.f13125a);
    }

    public final boolean equals(Object obj) {
        return obj instanceof c;
    }

    public final int hashCode() {
        return c.class.hashCode();
    }
}
