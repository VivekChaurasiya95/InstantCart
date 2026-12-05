package in.swiggy.android.tejas.feature.listing.facets.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final String closeIcon;

    @NotNull
    private final String filterIcon;

    public c(String str, String str2) {
        this.filterIcon = str;
        this.closeIcon = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.filterIcon, cVar.filterIcon) && Intrinsics.e(this.closeIcon, cVar.closeIcon);
    }

    public final int hashCode() {
        return this.closeIcon.hashCode() + (this.filterIcon.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("CardFacetIcon(filterIcon=", this.filterIcon, ", closeIcon=", this.closeIcon, ")");
    }
}
