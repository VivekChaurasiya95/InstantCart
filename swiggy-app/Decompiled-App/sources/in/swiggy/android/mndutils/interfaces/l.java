package in.swiggy.android.mndutils.interfaces;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DineoutOffer f57149a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f57150c;

    public l(DineoutOffer dineoutOffer, String str, BusinessLine businessLine) {
        str.getClass();
        businessLine.getClass();
        this.f57149a = dineoutOffer;
        this.b = str;
        this.f57150c = businessLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f57149a.equals(lVar.f57149a) && Intrinsics.e(this.b, lVar.b) && this.f57150c == lVar.f57150c;
    }

    public final int hashCode() {
        return this.f57150c.hashCode() + defpackage.w.b(this.f57149a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "LaunchOfferHalfCard(offer=" + this.f57149a + ", screenName=" + this.b + ", businessLine=" + this.f57150c + ")";
    }
}
