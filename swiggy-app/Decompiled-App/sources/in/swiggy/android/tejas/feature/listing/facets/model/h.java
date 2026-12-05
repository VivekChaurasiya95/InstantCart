package in.swiggy.android.tejas.feature.listing.facets.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h {
    private final boolean isRectangle;

    @NotNull
    private final o tooltip;

    public h(boolean z, o oVar) {
        this.isRectangle = z;
        this.tooltip = oVar;
    }

    public final o a() {
        return this.tooltip;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.isRectangle == hVar.isRectangle && Intrinsics.e(this.tooltip, hVar.tooltip);
    }

    public final int hashCode() {
        return this.tooltip.hashCode() + (Boolean.hashCode(this.isRectangle) * 31);
    }

    public final String toString() {
        return "FixedFacetConfig(isRectangle=" + this.isRectangle + ", tooltip=" + this.tooltip + ")";
    }
}
