package in.swiggy.android.tejas.feature.home.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.home.model.ListingCard;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/d;", "Lin/swiggy/android/tejas/commons/feature/home/model/ListingCard;", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "getTitle", "subtitle", "getSubtitle", "imageId", "getImageId", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d extends ListingCard {

    @SerializedName("cta")
    @NotNull
    private final CTA cta;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("imageId")
    @NotNull
    private final String imageId;

    @SerializedName("subtitle")
    @NotNull
    private final String subtitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.id, dVar.id) && Intrinsics.e(this.title, dVar.title) && Intrinsics.e(this.subtitle, dVar.subtitle) && Intrinsics.e(this.imageId, dVar.imageId) && Intrinsics.e(this.cta, dVar.cta);
    }

    public final int hashCode() {
        return this.cta.hashCode() + w.b(w.b(w.b(this.id.hashCode() * 31, 31, this.title), 31, this.subtitle), 31, this.imageId);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.imageId;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("CardDash(id=", str, ", title=", str2, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", imageId=", str4, ", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }
}
