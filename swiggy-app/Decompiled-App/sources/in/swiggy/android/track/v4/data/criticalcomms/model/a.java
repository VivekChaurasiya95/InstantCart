package in.swiggy.android.track.v4.data.criticalcomms.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f66437a;
    public final List b;

    public a(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f66437a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f66437a, aVar.f66437a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f66437a.hashCode() * 31);
    }

    public final String toString() {
        return "TrackCriticalCommsBorderData(colors=" + this.f66437a + ", opacities=" + this.b + ")";
    }
}
