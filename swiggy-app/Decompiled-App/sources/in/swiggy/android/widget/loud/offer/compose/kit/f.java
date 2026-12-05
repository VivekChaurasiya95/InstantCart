package in.swiggy.android.widget.loud.offer.compose.kit;

import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;
import in.swiggy.android.widget.compose.kit.i;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PostableOfferRequest f74842a;

    public f(PostableOfferRequest postableOfferRequest) {
        this.f74842a = postableOfferRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f74842a == ((f) obj).f74842a;
    }

    public final int hashCode() {
        return this.f74842a.hashCode();
    }

    public final String toString() {
        return "OpenLoudOfferRequestHostEvent(request=" + this.f74842a + ")";
    }
}
