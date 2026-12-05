package in.swiggy.dls.componentkit.overlay;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f81472a;

    public d(o oVar) {
        this.f81472a = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f81472a == ((d) obj).f81472a;
    }

    public final int hashCode() {
        return this.f81472a.hashCode();
    }

    public final String toString() {
        return "OfferData(type=" + this.f81472a + ")";
    }
}
