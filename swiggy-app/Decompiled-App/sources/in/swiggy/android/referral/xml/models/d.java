package in.swiggy.android.referral.xml.models;

import androidx.databinding.ObservableArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableArrayList f62690a = new ObservableArrayList();
    public in.swiggy.android.feature.rating.sampling.ui.e b = null;

    public final void a(in.swiggy.android.feature.rating.sampling.ui.e eVar) {
        this.b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f62690a, dVar.f62690a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f62690a.hashCode() * 31;
        in.swiggy.android.feature.rating.sampling.ui.e eVar = this.b;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "ReferralRecyclerViewDataModel(items=" + this.f62690a + ", scrollListener=" + this.b + ")";
    }
}
