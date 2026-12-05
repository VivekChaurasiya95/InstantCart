package androidx.work;

/* JADX INFO: loaded from: classes.dex */
public final class o extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f12901a;

    public o(g gVar) {
        this.f12901a = gVar;
    }

    @Override // androidx.work.p
    public final g a() {
        return this.f12901a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        return this.f12901a.equals(((o) obj).f12901a);
    }

    public final int hashCode() {
        return this.f12901a.hashCode() + (o.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.f12901a + '}';
    }
}
