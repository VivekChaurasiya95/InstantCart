package in.swiggy.address.searchLocation.sources.data;

import in.swiggy.address.searchLocation.sources.common.AddressType;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AddressType f28597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ItemBackground f28598d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AddressType addressType) {
        super("ViewAllItem");
        ItemBackground itemBackground = ItemBackground.BOTTOM_ROUNDED;
        addressType.getClass();
        itemBackground.getClass();
        this.f28597c = addressType;
        this.f28598d = itemBackground;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f28597c == kVar.f28597c && this.f28598d == kVar.f28598d;
    }

    public final int hashCode() {
        return this.f28598d.hashCode() + (this.f28597c.hashCode() * 31);
    }

    public final String toString() {
        return "ViewAllItem(addressType=" + this.f28597c + ", itemBackground=" + this.f28598d + ")";
    }
}
