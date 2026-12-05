package in.swiggy.android.tejas.oldapi.models.help;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private CTA cta;

    @NotNull
    private String iconId;

    @NotNull
    private String title;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.iconId, aVar.iconId) && Intrinsics.e(this.cta, aVar.cta);
    }

    public final int hashCode() {
        return this.cta.hashCode() + w.b(this.title.hashCode() * 31, 31, this.iconId);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.iconId;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("ActiveRefunds(title=", str, ", iconId=", str2, ", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }
}
