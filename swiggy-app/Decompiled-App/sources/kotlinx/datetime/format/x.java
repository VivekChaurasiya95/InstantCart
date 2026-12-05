package kotlinx.datetime.format;

import kotlinx.datetime.LocalDateTime;

/* JADX INFO: loaded from: classes8.dex */
public final class x extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.datetime.internal.format.d f88352a;

    public x(kotlinx.datetime.internal.format.d dVar) {
        this.f88352a = dVar;
    }

    @Override // kotlinx.datetime.format.a
    public final kotlinx.datetime.internal.format.d a() {
        return this.f88352a;
    }

    @Override // kotlinx.datetime.format.a
    public final kotlinx.datetime.internal.format.parser.b b() {
        return y.b;
    }

    @Override // kotlinx.datetime.format.a
    public final Object d(kotlinx.datetime.internal.format.parser.b bVar) {
        p pVar = (p) bVar;
        pVar.getClass();
        return new LocalDateTime(pVar.f88332a.a(), pVar.b.b());
    }
}
