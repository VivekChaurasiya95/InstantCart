package in.swiggy.android.widget.searchsuggestion.loading.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78245a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f78246c;

    public g(String str, int i2, int i3) {
        this.f78245a = str;
        this.b = i2;
        this.f78246c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f78245a.equals(gVar.f78245a) && this.b == gVar.b && this.f78246c == gVar.f78246c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f78246c) + androidx.camera.camera2.internal.l.b(this.b, this.f78245a.hashCode() * 31, 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(androidx.activity.a.r(this.b, "Lottie(url=", this.f78245a, ", rawAssetRes=", ", repeatCount="), this.f78246c, ")");
    }
}
