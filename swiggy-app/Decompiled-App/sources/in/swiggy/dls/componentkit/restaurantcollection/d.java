package in.swiggy.dls.componentkit.restaurantcollection;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f81811a;
    public final boolean b;

    public d(boolean z, Integer num) {
        this.f81811a = num;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f81811a, dVar.f81811a) && this.b == dVar.b;
    }

    public final int hashCode() {
        Integer num = this.f81811a;
        return Boolean.hashCode(this.b) + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toString() {
        return "WithTrending(rank=" + this.f81811a + ", isPromoted=" + this.b + ")";
    }
}
