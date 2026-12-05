package in.swiggy.android.widget.dish.compose.kit;

import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PostableOfferRequest f70935a;

    public o0(PostableOfferRequest postableOfferRequest) {
        this.f70935a = postableOfferRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o0) && this.f70935a == ((o0) obj).f70935a;
    }

    public final int hashCode() {
        return this.f70935a.hashCode();
    }

    public final String toString() {
        return "OpenDishOfferHostEvent(request=" + this.f70935a + ")";
    }
}
