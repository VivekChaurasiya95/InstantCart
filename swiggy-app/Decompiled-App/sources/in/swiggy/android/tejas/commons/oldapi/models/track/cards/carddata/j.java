package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.fyibanner.model.FYIBannerTypes;
import in.swiggy.android.tejas.commons.feature.fyibanner.model.TextLine;
import in.swiggy.android.tejas.commons.feature.listing.fyibanner.model.FreeDeliveryInfoData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010/\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0004\u001a\u0004\b0\u0010\u0006\"\u0004\b1\u0010\b¨\u00062"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/j;", "", "", "color", "Ljava/lang/String;", "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/commons/feature/fyibanner/model/FYIBannerTypes;", "bannerType", "Lin/swiggy/android/tejas/commons/feature/fyibanner/model/FYIBannerTypes;", "getBannerType", "()Lin/swiggy/android/tejas/commons/feature/fyibanner/model/FYIBannerTypes;", "setBannerType", "(Lin/swiggy/android/tejas/commons/feature/fyibanner/model/FYIBannerTypes;)V", "Lin/swiggy/android/tejas/commons/feature/fyibanner/model/TextLine;", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/feature/fyibanner/model/TextLine;", "getTitle", "()Lin/swiggy/android/tejas/commons/feature/fyibanner/model/TextLine;", "setTitle", "(Lin/swiggy/android/tejas/commons/feature/fyibanner/model/TextLine;)V", "subtitle", "getSubtitle", "setSubtitle", "", "crossButton", "Ljava/lang/Boolean;", "getCrossButton", "()Ljava/lang/Boolean;", "setCrossButton", "(Ljava/lang/Boolean;)V", "Lin/swiggy/android/tejas/commons/feature/listing/fyibanner/model/FreeDeliveryInfoData;", "info", "Lin/swiggy/android/tejas/commons/feature/listing/fyibanner/model/FreeDeliveryInfoData;", "getInfo", "()Lin/swiggy/android/tejas/commons/feature/listing/fyibanner/model/FreeDeliveryInfoData;", "setInfo", "(Lin/swiggy/android/tejas/commons/feature/listing/fyibanner/model/FreeDeliveryInfoData;)V", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "setCta", "(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "imageId", "getImageId", "setImageId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j {

    @SerializedName("color")
    private String color = null;

    @SerializedName("bannerType")
    private FYIBannerTypes bannerType = null;

    @SerializedName(EntityTileTextContainer.TITLE)
    private TextLine title = null;

    @SerializedName("subtitle")
    private TextLine subtitle = null;

    @SerializedName("crossButton")
    private Boolean crossButton = null;

    @SerializedName("info")
    private FreeDeliveryInfoData info = null;

    @SerializedName("cta")
    private CTA cta = null;

    @SerializedName("imageId")
    private String imageId = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.color, jVar.color) && this.bannerType == jVar.bannerType && Intrinsics.e(this.title, jVar.title) && Intrinsics.e(this.subtitle, jVar.subtitle) && Intrinsics.e(this.crossButton, jVar.crossButton) && Intrinsics.e(this.info, jVar.info) && Intrinsics.e(this.cta, jVar.cta) && Intrinsics.e(this.imageId, jVar.imageId);
    }

    public final int hashCode() {
        String str = this.color;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        FYIBannerTypes fYIBannerTypes = this.bannerType;
        int iHashCode2 = (iHashCode + (fYIBannerTypes == null ? 0 : fYIBannerTypes.hashCode())) * 31;
        TextLine textLine = this.title;
        int iHashCode3 = (iHashCode2 + (textLine == null ? 0 : textLine.hashCode())) * 31;
        TextLine textLine2 = this.subtitle;
        int iHashCode4 = (iHashCode3 + (textLine2 == null ? 0 : textLine2.hashCode())) * 31;
        Boolean bool = this.crossButton;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        FreeDeliveryInfoData freeDeliveryInfoData = this.info;
        int iHashCode6 = (iHashCode5 + (freeDeliveryInfoData == null ? 0 : freeDeliveryInfoData.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode7 = (iHashCode6 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str2 = this.imageId;
        return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "TrackFYIBannerCardData(color=" + this.color + ", bannerType=" + this.bannerType + ", title=" + this.title + ", subtitle=" + this.subtitle + ", crossButton=" + this.crossButton + ", info=" + this.info + ", cta=" + this.cta + ", imageId=" + this.imageId + ")";
    }
}
