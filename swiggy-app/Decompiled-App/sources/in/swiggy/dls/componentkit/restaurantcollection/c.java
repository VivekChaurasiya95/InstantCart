package in.swiggy.dls.componentkit.restaurantcollection;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f81810a;

    public c(a aVar) {
        this.f81810a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f81810a.equals(((c) obj).f81810a);
    }

    public final int hashCode() {
        return this.f81810a.hashCode();
    }

    public final String toString() {
        return "WithOfferDetails(offerOverlayDetails=" + this.f81810a + ")";
    }
}
