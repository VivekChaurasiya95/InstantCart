package in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final Long debounce;
    private final Long interval;

    public d(Long l2, Long l3) {
        this.debounce = l2;
        this.interval = l3;
    }

    public final Long a() {
        return this.debounce;
    }

    public final Long b() {
        return this.interval;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.debounce, dVar.debounce) && Intrinsics.e(this.interval, dVar.interval);
    }

    public final int hashCode() {
        Long l2 = this.debounce;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        Long l3 = this.interval;
        return iHashCode + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        return "IPLPollingConfig(debounce=" + this.debounce + ", interval=" + this.interval + ")";
    }
}
