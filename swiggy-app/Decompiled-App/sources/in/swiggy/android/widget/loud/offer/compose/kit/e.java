package in.swiggy.android.widget.loud.offer.compose.kit;

import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;
import in.swiggy.android.widget.compose.kit.i;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OfferHalfCardInfo f74841a;

    public e(OfferHalfCardInfo offerHalfCardInfo) {
        this.f74841a = offerHalfCardInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f74841a.equals(((e) obj).f74841a);
    }

    public final int hashCode() {
        return this.f74841a.hashCode();
    }

    public final String toString() {
        return "OpenLoudOfferHalfCardHostEvent(info=" + this.f74841a + ")";
    }
}
