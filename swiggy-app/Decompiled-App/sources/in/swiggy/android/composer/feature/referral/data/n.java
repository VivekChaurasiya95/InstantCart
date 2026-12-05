package in.swiggy.android.composer.feature.referral.data;

/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38253a;
    public final boolean b;

    public n(String str, boolean z) {
        this.f38253a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f38253a.equals(nVar.f38253a) && this.b == nVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f38253a.hashCode() * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("HighlightedDataModel(text=", this.f38253a, ", isHighlighted=", this.b, ")");
    }
}
