package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/DeInfo;", "Landroid/os/Parcelable;", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "getTitle", "subTitle", "getSubTitle", "type", "getType", "imageId", "getImageId", "videoId", "getVideoId", "aboutDE", "getAboutDE", "ctaMessage", "getCtaMessage", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/PLCardCTA;", "cta", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/PLCardCTA;", "getCta", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/PLCardCTA;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DeInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DeInfo> CREATOR = new a();

    @SerializedName("aboutDE")
    @NotNull
    private final String aboutDE;

    @SerializedName("cta")
    @NotNull
    private final PLCardCTA cta;

    @SerializedName("ctaMessage")
    @NotNull
    private final String ctaMessage;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("imageId")
    @NotNull
    private final String imageId;

    @SerializedName("subTitle")
    @NotNull
    private final String subTitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    @SerializedName("type")
    @NotNull
    private final String type;

    @SerializedName("videoId")
    @NotNull
    private final String videoId;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DeInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), PLCardCTA.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DeInfo[i2];
        }
    }

    public DeInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, PLCardCTA pLCardCTA) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        str8.getClass();
        pLCardCTA.getClass();
        this.id = str;
        this.title = str2;
        this.subTitle = str3;
        this.type = str4;
        this.imageId = str5;
        this.videoId = str6;
        this.aboutDE = str7;
        this.ctaMessage = str8;
        this.cta = pLCardCTA;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeInfo)) {
            return false;
        }
        DeInfo deInfo = (DeInfo) obj;
        return Intrinsics.e(this.id, deInfo.id) && Intrinsics.e(this.title, deInfo.title) && Intrinsics.e(this.subTitle, deInfo.subTitle) && Intrinsics.e(this.type, deInfo.type) && Intrinsics.e(this.imageId, deInfo.imageId) && Intrinsics.e(this.videoId, deInfo.videoId) && Intrinsics.e(this.aboutDE, deInfo.aboutDE) && Intrinsics.e(this.ctaMessage, deInfo.ctaMessage) && Intrinsics.e(this.cta, deInfo.cta);
    }

    public final int hashCode() {
        return this.cta.hashCode() + w.b(w.b(w.b(w.b(w.b(w.b(w.b(this.id.hashCode() * 31, 31, this.title), 31, this.subTitle), 31, this.type), 31, this.imageId), 31, this.videoId), 31, this.aboutDE), 31, this.ctaMessage);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.subTitle;
        String str4 = this.type;
        String str5 = this.imageId;
        String str6 = this.videoId;
        String str7 = this.aboutDE;
        String str8 = this.ctaMessage;
        PLCardCTA pLCardCTA = this.cta;
        StringBuilder sbW = w.w("DeInfo(id=", str, ", title=", str2, ", subTitle=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", type=", str4, ", imageId=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", videoId=", str6, ", aboutDE=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", ctaMessage=", str8, ", cta=");
        sbW.append(pLCardCTA);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.id);
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.type);
        parcel.writeString(this.imageId);
        parcel.writeString(this.videoId);
        parcel.writeString(this.aboutDE);
        parcel.writeString(this.ctaMessage);
        this.cta.getClass();
        parcel.writeInt(1);
    }
}
