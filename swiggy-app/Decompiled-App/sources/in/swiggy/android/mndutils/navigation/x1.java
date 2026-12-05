package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class x1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OfferHalfCardInfo f57420a;

    public x1(OfferHalfCardInfo offerHalfCardInfo) {
        this.f57420a = offerHalfCardInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x1) && this.f57420a.equals(((x1) obj).f57420a);
    }

    public final int hashCode() {
        return this.f57420a.hashCode() - 1352855892;
    }

    public final String toString() {
        return "OfferHalfCard(tag=DiscoveryViewModel, offerHalfCardInfo=" + this.f57420a + ")";
    }
}
