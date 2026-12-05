package in.swiggy.android.commons.liteListing;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f31892a;
    public final boolean b;

    public h(f fVar, boolean z) {
        this.f31892a = fVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f31892a.equals(hVar.f31892a) && this.b == hVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f31892a.hashCode() * 31);
    }

    public final String toString() {
        return "LiteListingState(behaviorConfig=" + this.f31892a + ", isLiteMode=" + this.b + ")";
    }
}
