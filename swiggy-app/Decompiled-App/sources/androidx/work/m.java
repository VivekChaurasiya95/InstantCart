package androidx.work;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f12834a;

    public m(g gVar) {
        this.f12834a = gVar;
    }

    @Override // androidx.work.p
    public final g a() {
        return this.f12834a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        return this.f12834a.equals(((m) obj).f12834a);
    }

    public final int hashCode() {
        return this.f12834a.hashCode() + (m.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.f12834a + '}';
    }

    public m() {
        this(g.b);
    }
}
