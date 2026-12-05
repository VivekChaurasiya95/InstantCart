package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PostableOfferRequest f56122a;

    public y(PostableOfferRequest postableOfferRequest) {
        this.f56122a = postableOfferRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && this.f56122a == ((y) obj).f56122a;
    }

    public final int hashCode() {
        return this.f56122a.hashCode() + 1215356747;
    }

    public final String toString() {
        return "LaunchOfferHalfCard(tag=MenuFragmentViewModel, offerPostableRequrst=" + this.f56122a + ")";
    }
}
