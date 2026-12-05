package in.swiggy.android.imshoppinglist.shoppingListV2.listing;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53087a;

    public d(int i2) {
        this.f53087a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f53087a == ((d) obj).f53087a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f53087a);
    }

    public final String toString() {
        return l.j(this.f53087a, "ShowAddToCartPopup(overlappingQuantity=", ")");
    }
}
