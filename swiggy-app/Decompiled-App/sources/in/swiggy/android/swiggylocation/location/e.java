package in.swiggy.android.swiggylocation.location;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f64775a;
    public final f b;

    public e(d dVar, f fVar) {
        this.f64775a = dVar;
        this.b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f64775a.equals(eVar.f64775a) && this.b.equals(eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f64775a.hashCode() * 31);
    }

    public final String toString() {
        return "LocationLog(cxLog=" + this.f64775a + ", objectLog=" + this.b + ")";
    }
}
