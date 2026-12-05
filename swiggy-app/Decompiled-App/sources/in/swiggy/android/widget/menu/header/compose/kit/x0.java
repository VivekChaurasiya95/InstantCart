package in.swiggy.android.widget.menu.header.compose.kit;

import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;

/* JADX INFO: loaded from: classes8.dex */
public final class x0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PostableOfferRequest f75614a;

    public x0(PostableOfferRequest postableOfferRequest) {
        this.f75614a = postableOfferRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x0) && this.f75614a == ((x0) obj).f75614a;
    }

    public final int hashCode() {
        return this.f75614a.hashCode();
    }

    public final String toString() {
        return "OpenOfferRequest(request=" + this.f75614a + ")";
    }
}
