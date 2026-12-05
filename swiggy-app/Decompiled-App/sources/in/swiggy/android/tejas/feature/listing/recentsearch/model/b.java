package in.swiggy.android.tejas.feature.listing.recentsearch.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final CTA cta;
    private final String iconId;

    @NotNull
    private final String title;

    public b(String str, CTA cta, int i2) {
        cta = (i2 & 4) != 0 ? null : cta;
        str.getClass();
        this.title = str;
        this.iconId = null;
        this.cta = cta;
    }

    public final CTA a() {
        return this.cta;
    }

    public final String b() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.iconId, bVar.iconId) && Intrinsics.e(this.cta, bVar.cta);
    }

    public final int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.iconId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CTA cta = this.cta;
        return iHashCode2 + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.iconId;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("ItemRecentSearch(title=", str, ", iconId=", str2, ", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }
}
