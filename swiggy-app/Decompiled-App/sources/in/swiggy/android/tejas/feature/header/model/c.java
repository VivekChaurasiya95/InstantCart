package in.swiggy.android.tejas.feature.header.model;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends HomeConfig {
    private final a account;
    private final d pmm;
    private final g surge;

    public c(d dVar, g gVar, a aVar) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        this.pmm = dVar;
        this.surge = gVar;
        this.account = aVar;
    }

    public final a b() {
        return this.account;
    }

    public final d c() {
        return this.pmm;
    }

    public final g d() {
        return this.surge;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.pmm, cVar.pmm) && Intrinsics.e(this.surge, cVar.surge) && Intrinsics.e(this.account, cVar.account);
    }

    public final int hashCode() {
        d dVar = this.pmm;
        int iHashCode = (dVar == null ? 0 : dVar.hashCode()) * 31;
        g gVar = this.surge;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        a aVar = this.account;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "HeaderSectionConfig(pmm=" + this.pmm + ", surge=" + this.surge + ", account=" + this.account + ")";
    }
}
