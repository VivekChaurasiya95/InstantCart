package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81310a;
    public final androidx.compose.foundation.text.contextmenu.provider.d b;

    public d(in.swiggy.android.dls.imageloading.e eVar, androidx.compose.foundation.text.contextmenu.provider.d dVar) {
        this.f81310a = eVar;
        this.b = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return this.f81310a.equals(dVar.f81310a) && this.b == dVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f81310a.hashCode() * 31);
    }

    public final String toString() {
        return "CtaConfig(ctaImageData=" + this.f81310a + ", onClick=" + this.b + ")";
    }
}
