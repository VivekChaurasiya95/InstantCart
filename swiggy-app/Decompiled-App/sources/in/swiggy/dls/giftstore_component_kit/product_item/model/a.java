package in.swiggy.dls.giftstore_component_kit.product_item.model;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83361a;
    public final String b;

    public a(in.swiggy.android.dls.imageloading.e eVar, String str) {
        this.f83361a = eVar;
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
        return this.f83361a.equals(aVar.f83361a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f83361a.hashCode() * 31);
    }

    public final String toString() {
        return "ItemTag(imageData=" + this.f83361a + ", name=" + this.b + ")";
    }
}
