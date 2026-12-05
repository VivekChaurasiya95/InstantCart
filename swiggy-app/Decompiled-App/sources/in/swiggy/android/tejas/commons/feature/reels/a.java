package in.swiggy.android.tejas.commons.feature.reels;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final CTA cta;

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;

    @NotNull
    private final String offerCategory;

    @NotNull
    private final String text;

    public a(String str, String str2, String str3, CTA cta, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.imageId = str;
        this.text = str2;
        this.id = str3;
        this.cta = cta;
        this.offerCategory = str4;
    }

    public final CTA a() {
        return this.cta;
    }

    public final String b() {
        return this.id;
    }

    public final String c() {
        return this.offerCategory;
    }

    public final String d() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.imageId, aVar.imageId) && Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.id, aVar.id) && Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.offerCategory, aVar.offerCategory);
    }

    public final int hashCode() {
        return this.offerCategory.hashCode() + ((this.cta.hashCode() + w.b(w.b(this.imageId.hashCode() * 31, 31, this.text), 31, this.id)) * 31);
    }

    public final String toString() {
        String str = this.imageId;
        String str2 = this.text;
        String str3 = this.id;
        CTA cta = this.cta;
        String str4 = this.offerCategory;
        StringBuilder sbW = w.w("ByteOffer(imageId=", str, ", text=", str2, ", id=");
        sbW.append(str3);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", offerCategory=");
        return l.v(sbW, str4, ")");
    }
}
