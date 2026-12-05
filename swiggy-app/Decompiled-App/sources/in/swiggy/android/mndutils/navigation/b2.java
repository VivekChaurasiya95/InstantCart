package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class b2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57233a;
    public final String b;

    public b2(String str, String str2) {
        this.f57233a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        return this.f57233a.equals(b2Var.f57233a) && this.b.equals(b2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57233a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("OpenBrandOffers(productId=", this.f57233a, ", offerId=", this.b, ")");
    }
}
