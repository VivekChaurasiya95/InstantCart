package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/CarouselInfo;", "Landroid/os/Parcelable;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "subtitle", "g", "setSubtitle", "buttonText", "b", "setButtonText", "bgColor", "a", "setBgColor", "Lin/swiggy/android/tejas/feature/timeline/model/Image;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lin/swiggy/android/tejas/feature/timeline/model/Image;", "f", "()Lin/swiggy/android/tejas/feature/timeline/model/Image;", "setImage", "(Lin/swiggy/android/tejas/feature/timeline/model/Image;)V", "Lin/swiggy/android/tejas/feature/timeline/model/CarouselDescriptionInfo;", "descriptionInfo", "Lin/swiggy/android/tejas/feature/timeline/model/CarouselDescriptionInfo;", "e", "()Lin/swiggy/android/tejas/feature/timeline/model/CarouselDescriptionInfo;", "setDescriptionInfo", "(Lin/swiggy/android/tejas/feature/timeline/model/CarouselDescriptionInfo;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CarouselInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CarouselInfo> CREATOR = new a();

    @SerializedName("bg_color")
    private String bgColor;

    @SerializedName("button_text")
    private String buttonText;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private String description;

    @SerializedName("description_info")
    private CarouselDescriptionInfo descriptionInfo;

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    private Image image;

    @SerializedName("subtitle")
    private String subtitle;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CarouselInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Image.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? CarouselDescriptionInfo.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new CarouselInfo[i2];
        }
    }

    public CarouselInfo(String str, String str2, String str3, String str4, Image image, CarouselDescriptionInfo carouselDescriptionInfo) {
        this.description = str;
        this.subtitle = str2;
        this.buttonText = str3;
        this.bgColor = str4;
        this.image = image;
        this.descriptionInfo = carouselDescriptionInfo;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBgColor() {
        return this.bgColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final CarouselDescriptionInfo getDescriptionInfo() {
        return this.descriptionInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CarouselInfo)) {
            return false;
        }
        CarouselInfo carouselInfo = (CarouselInfo) obj;
        return Intrinsics.e(this.description, carouselInfo.description) && Intrinsics.e(this.subtitle, carouselInfo.subtitle) && Intrinsics.e(this.buttonText, carouselInfo.buttonText) && Intrinsics.e(this.bgColor, carouselInfo.bgColor) && Intrinsics.e(this.image, carouselInfo.image) && Intrinsics.e(this.descriptionInfo, carouselInfo.descriptionInfo);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.buttonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bgColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Image image = this.image;
        int iHashCode5 = (iHashCode4 + (image == null ? 0 : image.hashCode())) * 31;
        CarouselDescriptionInfo carouselDescriptionInfo = this.descriptionInfo;
        return iHashCode5 + (carouselDescriptionInfo != null ? carouselDescriptionInfo.hashCode() : 0);
    }

    public final String toString() {
        String str = this.description;
        String str2 = this.subtitle;
        String str3 = this.buttonText;
        String str4 = this.bgColor;
        Image image = this.image;
        CarouselDescriptionInfo carouselDescriptionInfo = this.descriptionInfo;
        StringBuilder sbW = w.w("CarouselInfo(description=", str, ", subtitle=", str2, ", buttonText=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", bgColor=", str4, ", image=");
        sbW.append(image);
        sbW.append(", descriptionInfo=");
        sbW.append(carouselDescriptionInfo);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.description);
        parcel.writeString(this.subtitle);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.bgColor);
        Image image = this.image;
        if (image == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            image.writeToParcel(parcel, i2);
        }
        CarouselDescriptionInfo carouselDescriptionInfo = this.descriptionInfo;
        if (carouselDescriptionInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            carouselDescriptionInfo.writeToParcel(parcel, i2);
        }
    }

    public CarouselInfo() {
        this(null, null, null, null, null, null);
    }
}
