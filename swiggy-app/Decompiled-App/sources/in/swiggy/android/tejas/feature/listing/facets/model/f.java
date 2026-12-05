package in.swiggy.android.tejas.feature.listing.facets.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final d facet;

    @NotNull
    private final String groupId;

    public f(d dVar, String str) {
        dVar.getClass();
        str.getClass();
        this.facet = dVar;
        this.groupId = str;
    }

    public final d a() {
        return this.facet;
    }

    public final String b() {
        return this.groupId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.facet, fVar.facet) && Intrinsics.e(this.groupId, fVar.groupId);
    }

    public final int hashCode() {
        return this.groupId.hashCode() + (this.facet.hashCode() * 31);
    }

    public final String toString() {
        return "FacetWithGroup(facet=" + this.facet + ", groupId=" + this.groupId + ")";
    }
}
