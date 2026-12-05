package in.swiggy.android.widget.stores.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78747a;
    public final StoreOfferIcon b;

    public a(String str, StoreOfferIcon storeOfferIcon) {
        storeOfferIcon.getClass();
        this.f78747a = str;
        this.b = storeOfferIcon;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f78747a.equals(aVar.f78747a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f78747a.hashCode() * 31);
    }

    public final String toString() {
        return "StoreOfferUiModel(text=" + this.f78747a + ", icon=" + this.b + ")";
    }
}
