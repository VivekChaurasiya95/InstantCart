package in.swiggy.android.imCart.models.discount;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f52404a;

    public d(LinkedHashMap linkedHashMap) {
        this.f52404a = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f52404a.equals(((d) obj).f52404a);
    }

    public final int hashCode() {
        return this.f52404a.hashCode();
    }

    public final String toString() {
        return "CouponLessOfferData(data=" + this.f52404a + ")";
    }
}
