package coil3.decode;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil3.j f13540a;
    public final boolean b;

    public f(coil3.j jVar, boolean z) {
        this.f13540a = jVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f13540a.equals(fVar.f13540a) && this.b == fVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f13540a.hashCode() * 31);
    }

    public final String toString() {
        return "DecodeResult(image=" + this.f13540a + ", isSampled=" + this.b + ")";
    }
}
