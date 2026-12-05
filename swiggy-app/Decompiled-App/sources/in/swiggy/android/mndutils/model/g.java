package in.swiggy.android.mndutils.model;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57199a;
    public final String b;

    public g(String str, String str2) {
        this.f57199a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f57199a.equals(gVar.f57199a) && this.b.equals(gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57199a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("HeaderConfig(title=", this.f57199a, ", imageId=", this.b, ")");
    }
}
