package in.swiggy.android.imshoppinglist.shoppingListV2.listing;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.c f53094a;

    public e(in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.c cVar) {
        this.f53094a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f53094a == ((e) obj).f53094a;
    }

    public final int hashCode() {
        return this.f53094a.hashCode();
    }

    public final String toString() {
        return "ShowClearCartPopup(clearCartAction=" + this.f53094a + ")";
    }
}
