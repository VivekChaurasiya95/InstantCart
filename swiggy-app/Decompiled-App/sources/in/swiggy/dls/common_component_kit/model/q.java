package in.swiggy.dls.common_component_kit.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f79679a;
    public final Integer b;

    public q(Boolean bool, Integer num) {
        this.f79679a = bool;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f79679a, qVar.f79679a) && Intrinsics.e(this.b, qVar.b);
    }

    public final int hashCode() {
        Boolean bool = this.f79679a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ScrollConfig(isScrollEnabled=" + this.f79679a + ", autoScrollDuration=" + this.b + ")";
    }
}
