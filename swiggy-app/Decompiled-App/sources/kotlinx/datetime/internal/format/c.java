package kotlinx.datetime.internal.format;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f88360a;

    public c(j jVar) {
        this.f88360a = jVar;
    }

    @Override // kotlinx.datetime.internal.format.k
    public final kotlinx.datetime.internal.format.formatter.c a() {
        return this.f88360a.a();
    }

    @Override // kotlinx.datetime.internal.format.k
    public final kotlinx.datetime.internal.format.parser.m b() {
        return this.f88360a.b();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f88360a.equals(((c) obj).f88360a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88360a.hashCode();
    }

    public final String toString() {
        return "BasicFormatStructure(" + this.f88360a + ')';
    }
}
