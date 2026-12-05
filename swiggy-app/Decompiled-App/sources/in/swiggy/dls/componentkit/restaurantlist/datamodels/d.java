package in.swiggy.dls.componentkit.restaurantlist.datamodels;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends in.swiggy.android.feature.egregiouscart.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.rxcards.viewmodels.k f81857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f81858f;

    public d(in.swiggy.android.widget.rxcards.viewmodels.k kVar, String str) {
        this.f81857e = kVar;
        this.f81858f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f81857e.equals(dVar.f81857e) && this.f81858f.equals(dVar.f81858f);
    }

    public final int hashCode() {
        return this.f81858f.hashCode() + (this.f81857e.hashCode() * 31);
    }

    public final String toString() {
        return "ItemLogo(itemLogoImage=" + this.f81857e + ", description=" + this.f81858f + ")";
    }
}
