package in.swiggy.android.docamerapaybill.analytics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f45379a;

    public a(boolean z) {
        this.f45379a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f45379a == ((a) obj).f45379a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f45379a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("Enrichment(isV2Config=", ")", this.f45379a);
    }
}
