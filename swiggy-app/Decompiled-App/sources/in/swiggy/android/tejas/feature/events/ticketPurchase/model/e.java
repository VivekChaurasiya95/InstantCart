package in.swiggy.android.tejas.feature.events.ticketPurchase.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    private final String imageId;

    @NotNull
    private final a imageStyle;
    private final TextInfoV2 subtitle;
    private final TextInfoV2 title;

    public e(TextInfoV2 textInfoV2, String str, a aVar, TextInfoV2 textInfoV3) {
        str.getClass();
        this.title = textInfoV2;
        this.imageId = str;
        this.imageStyle = aVar;
        this.subtitle = textInfoV3;
    }

    public final String a() {
        return this.imageId;
    }

    public final a b() {
        return this.imageStyle;
    }

    public final TextInfoV2 c() {
        return this.subtitle;
    }

    public final TextInfoV2 d() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.title, eVar.title) && Intrinsics.e(this.imageId, eVar.imageId) && Intrinsics.e(this.imageStyle, eVar.imageStyle) && Intrinsics.e(this.subtitle, eVar.subtitle);
    }

    public final int hashCode() {
        TextInfoV2 textInfoV2 = this.title;
        int iHashCode = (this.imageStyle.hashCode() + w.b((textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31, 31, this.imageId)) * 31;
        TextInfoV2 textInfoV3 = this.subtitle;
        return iHashCode + (textInfoV3 != null ? textInfoV3.hashCode() : 0);
    }

    public final String toString() {
        return "OfferDetailsV2(title=" + this.title + ", imageId=" + this.imageId + ", imageStyle=" + this.imageStyle + ", subtitle=" + this.subtitle + ")";
    }
}
