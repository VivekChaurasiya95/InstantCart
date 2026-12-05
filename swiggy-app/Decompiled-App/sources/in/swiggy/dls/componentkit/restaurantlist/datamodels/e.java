package in.swiggy.dls.componentkit.restaurantlist.datamodels;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends in.swiggy.android.feature.egregiouscart.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.rxcards.viewmodels.k f81861e;

    public e(in.swiggy.android.widget.rxcards.viewmodels.k kVar) {
        this.f81861e = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f81861e == ((e) obj).f81861e;
    }

    public final int hashCode() {
        return this.f81861e.hashCode();
    }

    public final String toString() {
        return "StoreLogo(storeLogoImage=" + this.f81861e + ")";
    }
}
