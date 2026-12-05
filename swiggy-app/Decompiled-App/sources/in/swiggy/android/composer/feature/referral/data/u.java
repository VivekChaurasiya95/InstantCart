package in.swiggy.android.composer.feature.referral.data;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f38283a;
    public final in.swiggy.android.referral.k b;

    public u(ArrayList arrayList, in.swiggy.android.referral.k kVar) {
        this.f38283a = arrayList;
        this.b = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            return this.f38283a.equals(uVar.f38283a) && this.b == uVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f38283a.hashCode() * 31);
    }

    public final String toString() {
        return "ReferralCompactTrackerState(trackerItems=" + this.f38283a + ", logReferralCompactTrackerImpressionEvent=" + this.b + ")";
    }
}
