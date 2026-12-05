package in.swiggy.dls.componentkit.restaurantlist.datamodels;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f81875a;
    public final in.swiggy.android.dls.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.rxcards.explicitsignals.helper.a f81876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.rxcards.explicitsignals.helper.b f81877d;

    public h(Boolean bool, in.swiggy.android.dls.a aVar, in.swiggy.android.widget.rxcards.explicitsignals.helper.a aVar2, in.swiggy.android.widget.rxcards.explicitsignals.helper.b bVar) {
        this.f81875a = bool;
        this.b = aVar;
        this.f81876c = aVar2;
        this.f81877d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return this.f81875a.equals(hVar.f81875a) && this.b.equals(hVar.b) && this.f81876c == hVar.f81876c && this.f81877d == hVar.f81877d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f81877d.hashCode() + ((this.f81876c.hashCode() + ((this.b.hashCode() + (this.f81875a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RestaurantActionInfo(showFavoriteIcon=" + this.f81875a + ", componentAccessibilityInfo=" + this.b + ", optionsClickCallback=" + this.f81876c + ", onFavAnimationStart=" + this.f81877d + ")";
    }
}
