package in.swiggy.android.widget.menu.header.compose.kit;

import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;

/* JADX INFO: loaded from: classes8.dex */
public final class w0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OfferHalfCardInfo f75612a;

    public w0(OfferHalfCardInfo offerHalfCardInfo) {
        this.f75612a = offerHalfCardInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w0) && this.f75612a.equals(((w0) obj).f75612a);
    }

    public final int hashCode() {
        return this.f75612a.hashCode();
    }

    public final String toString() {
        return "OpenOfferHalfCard(info=" + this.f75612a + ")";
    }
}
