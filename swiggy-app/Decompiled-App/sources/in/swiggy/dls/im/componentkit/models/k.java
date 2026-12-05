package in.swiggy.dls.im.componentkit.models;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.c f84234a;
    public final boolean b;

    public k(in.swiggy.android.dls.c cVar, boolean z) {
        this.f84234a = cVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f84234a.equals(kVar.f84234a) && this.b == kVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f84234a.hashCode() * 31);
    }

    public final String toString() {
        return "WishlistInfo(favoriteInfo=" + this.f84234a + ", isFeatureEnabled=" + this.b + ")";
    }
}
