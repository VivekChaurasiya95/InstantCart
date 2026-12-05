package in.swiggy.android.tejas.feature.menu.header.model;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final CTA cta;
    private final in.swiggy.android.tejas.commons.gradient.b gradient;
    private final MediaItem mediaItem;

    @NotNull
    private final h tokenText;

    public a(h hVar, MediaItem mediaItem, CTA cta, in.swiggy.android.tejas.commons.gradient.b bVar) {
        this.tokenText = hVar;
        this.mediaItem = mediaItem;
        this.cta = cta;
        this.gradient = bVar;
    }

    public final in.swiggy.android.tejas.commons.gradient.b a() {
        return this.gradient;
    }

    public final MediaItem b() {
        return this.mediaItem;
    }

    public final h c() {
        return this.tokenText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.tokenText, aVar.tokenText) && Intrinsics.e(this.mediaItem, aVar.mediaItem) && Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.gradient, aVar.gradient);
    }

    public final int hashCode() {
        int iHashCode = this.tokenText.hashCode() * 31;
        MediaItem mediaItem = this.mediaItem;
        int iHashCode2 = (iHashCode + (mediaItem == null ? 0 : mediaItem.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
        in.swiggy.android.tejas.commons.gradient.b bVar = this.gradient;
        return iHashCode3 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "ChinInfo(tokenText=" + this.tokenText + ", mediaItem=" + this.mediaItem + ", cta=" + this.cta + ", gradient=" + this.gradient + ")";
    }
}
