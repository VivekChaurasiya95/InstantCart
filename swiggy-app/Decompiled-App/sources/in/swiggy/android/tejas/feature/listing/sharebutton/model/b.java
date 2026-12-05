package in.swiggy.android.tejas.feature.listing.sharebutton.model;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final String creativeId;
    private final CTA cta;

    public b(CTA cta, String str) {
        str.getClass();
        this.creativeId = str;
        this.cta = cta;
    }

    public final String a() {
        return this.creativeId;
    }

    public final CTA b() {
        return this.cta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.creativeId, bVar.creativeId) && Intrinsics.e(this.cta, bVar.cta);
    }

    public final int hashCode() {
        int iHashCode = this.creativeId.hashCode() * 31;
        CTA cta = this.cta;
        return iHashCode + (cta == null ? 0 : cta.hashCode());
    }

    public final String toString() {
        return "ShareButtonItem(creativeId=" + this.creativeId + ", cta=" + this.cta + ")";
    }
}
