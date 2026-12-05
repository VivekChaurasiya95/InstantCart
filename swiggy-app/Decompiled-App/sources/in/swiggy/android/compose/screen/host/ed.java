package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;

/* JADX INFO: loaded from: classes5.dex */
public final class ed implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PostableOfferRequest f34877a;

    public ed(PostableOfferRequest postableOfferRequest) {
        this.f34877a = postableOfferRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ed) && this.f34877a == ((ed) obj).f34877a;
    }

    public final int hashCode() {
        return this.f34877a.hashCode();
    }

    public final String toString() {
        return "OpenOfferRequest(request=" + this.f34877a + ")";
    }
}
