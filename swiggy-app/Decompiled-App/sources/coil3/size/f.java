package coil3.size;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f13848c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f13849a;
    public final c b;

    static {
        b bVar = b.f13847a;
        f13848c = new f(bVar, bVar);
    }

    public f(c cVar, c cVar2) {
        this.f13849a = cVar;
        this.b = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f13849a.equals(fVar.f13849a) && this.b.equals(fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f13849a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.f13849a + ", height=" + this.b + ")";
    }
}
