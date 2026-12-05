package in.swiggy.android.widget.rig.compose;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f77439a;
    public final boolean b;

    public e(List list, boolean z) {
        list.getClass();
        this.f77439a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f77439a, eVar.f77439a) && this.b == eVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f77439a.hashCode() * 31);
    }

    public final String toString() {
        return "RestaurantCardRenderedOfferState(visibleOfferIds=" + this.f77439a + ", expanded=" + this.b + ")";
    }
}
