package in.swiggy.android.discovery.models;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.discovery.loader.a f42011a;

    public c(in.swiggy.android.discovery.loader.a aVar) {
        this.f42011a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f42011a == ((c) obj).f42011a;
    }

    public final int hashCode() {
        return this.f42011a.hashCode();
    }

    public final String toString() {
        return "PartialScreenShimmer(shimmerViewModel=" + this.f42011a + ")";
    }
}
