package in.swiggy.dls.componentkit.restaurantcard.datamodel;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81765a;
    public final String b;

    public a(in.swiggy.android.dls.imageloading.e eVar, String str) {
        this.f81765a = eVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f81765a.equals(aVar.f81765a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f81765a.hashCode() * 31);
    }

    public final String toString() {
        return "BadgeInfo(imageData=" + this.f81765a + ", text=" + this.b + ")";
    }
}
