package in.swiggy.android.composer.feature.menustuboneoffer;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38011a;
    public final int b;

    public a(String str, int i2) {
        this.f38011a = str;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f38011a.equals(aVar.f38011a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f38011a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.b, "OneOfferLabelState(offer=", this.f38011a, ", oneLogo=", ")");
    }
}
