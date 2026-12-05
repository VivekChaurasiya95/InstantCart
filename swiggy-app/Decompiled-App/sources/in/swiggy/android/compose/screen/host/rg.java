package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class rg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f35531a;
    public final NudgeOfferDetails b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NudgeOfferDetails f35532c;

    public rg(Restaurant restaurant, NudgeOfferDetails nudgeOfferDetails, NudgeOfferDetails nudgeOfferDetails2) {
        restaurant.getClass();
        this.f35531a = restaurant;
        this.b = nudgeOfferDetails;
        this.f35532c = nudgeOfferDetails2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rg)) {
            return false;
        }
        rg rgVar = (rg) obj;
        return Intrinsics.e(this.f35531a, rgVar.f35531a) && this.b.equals(rgVar.b) && Intrinsics.e(this.f35532c, rgVar.f35532c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f35531a.hashCode() * 31)) * 31;
        NudgeOfferDetails nudgeOfferDetails = this.f35532c;
        return iHashCode + (nudgeOfferDetails == null ? 0 : nudgeOfferDetails.hashCode());
    }

    public final String toString() {
        return "PendingProgressResponse(restaurant=" + this.f35531a + ", response=" + this.b + ", cached=" + this.f35532c + ")";
    }
}
