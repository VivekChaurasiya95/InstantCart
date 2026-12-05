package in.swiggy.android.tejas.feature.home.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends HomeConfig {
    private final CTA cta;

    @NotNull
    private final String imageId;
    private final int scrollThreshold;

    @NotNull
    private final String text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(String str, String str2, CTA cta, int i2) {
        super((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        str.getClass();
        str2.getClass();
        this.text = str;
        this.imageId = str2;
        this.cta = cta;
        this.scrollThreshold = i2;
    }

    public final String b() {
        return this.imageId;
    }

    public final int c() {
        return this.scrollThreshold;
    }

    public final String d() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.text, bVar.text) && Intrinsics.e(this.imageId, bVar.imageId) && Intrinsics.e(this.cta, bVar.cta) && this.scrollThreshold == bVar.scrollThreshold;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final int hashCode() {
        int iB = w.b(this.text.hashCode() * 31, 31, this.imageId);
        CTA cta = this.cta;
        return Integer.hashCode(this.scrollThreshold) + ((iB + (cta == null ? 0 : cta.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.imageId;
        CTA cta = this.cta;
        int i2 = this.scrollThreshold;
        StringBuilder sbW = w.w("BackToTop(text=", str, ", imageId=", str2, ", cta=");
        sbW.append(cta);
        sbW.append(", scrollThreshold=");
        sbW.append(i2);
        sbW.append(")");
        return sbW.toString();
    }
}
