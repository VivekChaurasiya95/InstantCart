package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class ad implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OfferHalfCardInfo f34650a;

    public ad(OfferHalfCardInfo offerHalfCardInfo) {
        this.f34650a = offerHalfCardInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ad) && this.f34650a.equals(((ad) obj).f34650a);
    }

    public final int hashCode() {
        return this.f34650a.hashCode();
    }

    public final String toString() {
        return "OpenHalfCard(info=" + this.f34650a + ")";
    }
}
