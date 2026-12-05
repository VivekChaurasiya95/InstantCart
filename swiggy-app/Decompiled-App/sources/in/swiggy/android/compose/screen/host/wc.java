package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;

/* JADX INFO: loaded from: classes5.dex */
public final class wc implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PostableOfferRequest f35847a;

    public wc(PostableOfferRequest postableOfferRequest) {
        this.f35847a = postableOfferRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wc) && this.f35847a == ((wc) obj).f35847a;
    }

    public final int hashCode() {
        return this.f35847a.hashCode();
    }

    public final String toString() {
        return "OpenDishOffer(request=" + this.f35847a + ")";
    }
}
