package in.swiggy.android.mndutils.model;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57219a;
    public final String b;

    public k(String str, String str2) {
        this.f57219a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f57219a.equals(kVar.f57219a) && this.b.equals(kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57219a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("Tab(title=", this.f57219a, ", deeplink=", this.b, ")");
    }
}
