package kotlinx.datetime.format;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.datetime.internal.format.d f88303a;

    public a0(kotlinx.datetime.internal.format.d dVar) {
        this.f88303a = dVar;
    }

    @Override // kotlinx.datetime.format.a
    public final kotlinx.datetime.internal.format.d a() {
        return this.f88303a;
    }

    @Override // kotlinx.datetime.format.a
    public final kotlinx.datetime.internal.format.parser.b b() {
        return b0.b;
    }

    @Override // kotlinx.datetime.format.a
    public final Object d(kotlinx.datetime.internal.format.parser.b bVar) {
        q qVar = (q) bVar;
        qVar.getClass();
        return qVar.b();
    }
}
