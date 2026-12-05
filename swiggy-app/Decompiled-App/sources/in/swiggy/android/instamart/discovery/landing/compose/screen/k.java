package in.swiggy.android.instamart.discovery.landing.compose.screen;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.g f53771d;

    public k(int i2, in.swiggy.android.tejas.g gVar) {
        this.f53770c = i2;
        this.f53771d = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f53770c == kVar.f53770c && this.f53771d.equals(kVar.f53771d);
    }

    public final int hashCode() {
        return this.f53771d.hashCode() + (Integer.hashCode(this.f53770c) * 31);
    }

    public final String toString() {
        return "Failed(index=" + this.f53770c + ", failure=" + this.f53771d + ")";
    }
}
