package in.swiggy.android.tejas.feature.listing.facets.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j {
    private final Boolean enabled;
    private final Boolean shouldAutoScroll;

    public j(Boolean bool, Boolean bool2) {
        this.enabled = bool;
        this.shouldAutoScroll = bool2;
    }

    public final Boolean a() {
        return this.enabled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.enabled, jVar.enabled) && Intrinsics.e(this.shouldAutoScroll, jVar.shouldAutoScroll);
    }

    public final int hashCode() {
        Boolean bool = this.enabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.shouldAutoScroll;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "FtueBehaviour(enabled=" + this.enabled + ", shouldAutoScroll=" + this.shouldAutoScroll + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j() {
        Boolean bool = Boolean.FALSE;
        this(bool, bool);
    }
}
