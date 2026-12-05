package in.swiggy.android.referral.xml.models;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f62685a;
    public final Function0 b;

    public a(List list, Function0 function0) {
        list.getClass();
        function0.getClass();
        this.f62685a = list;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f62685a, aVar.f62685a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f62685a.hashCode() * 31);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
    }

    public final String toString() {
        return "ReferralCompactTrackerDataModel(trackerItems=" + this.f62685a + ", logReferralCompactTrackerImpressionEvent=" + this.b + ")";
    }
}
