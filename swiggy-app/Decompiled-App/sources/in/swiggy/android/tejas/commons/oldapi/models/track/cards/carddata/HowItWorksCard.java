package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R*\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00020\tj\b\u0012\u0004\u0012\u00020\u0002`\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/HowItWorksCard;", "Landroid/os/Parcelable;", "", "imageId", "Ljava/lang/String;", "getImageId", "()Ljava/lang/String;", "headMessage", "getHeadMessage", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "smallMessages", "Ljava/util/ArrayList;", "getSmallMessages", "()Ljava/util/ArrayList;", "messageIconId", "getMessageIconId", "buttonName", "getButtonName", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HowItWorksCard implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HowItWorksCard> CREATOR = new a();

    @SerializedName("buttonName")
    @NotNull
    private final String buttonName;

    @SerializedName("headMessage")
    @NotNull
    private final String headMessage;

    @SerializedName("imageId")
    @NotNull
    private final String imageId;

    @SerializedName("messageIconId")
    @NotNull
    private final String messageIconId;

    @SerializedName("smallMessages")
    @NotNull
    private final ArrayList<String> smallMessages;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new HowItWorksCard(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new HowItWorksCard[i2];
        }
    }

    public HowItWorksCard(String str, String str2, String str3, String str4, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        arrayList.getClass();
        str3.getClass();
        str4.getClass();
        this.imageId = str;
        this.headMessage = str2;
        this.smallMessages = arrayList;
        this.messageIconId = str3;
        this.buttonName = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HowItWorksCard)) {
            return false;
        }
        HowItWorksCard howItWorksCard = (HowItWorksCard) obj;
        return Intrinsics.e(this.imageId, howItWorksCard.imageId) && Intrinsics.e(this.headMessage, howItWorksCard.headMessage) && Intrinsics.e(this.smallMessages, howItWorksCard.smallMessages) && Intrinsics.e(this.messageIconId, howItWorksCard.messageIconId) && Intrinsics.e(this.buttonName, howItWorksCard.buttonName);
    }

    public final int hashCode() {
        return this.buttonName.hashCode() + w.b((this.smallMessages.hashCode() + w.b(this.imageId.hashCode() * 31, 31, this.headMessage)) * 31, 31, this.messageIconId);
    }

    public final String toString() {
        String str = this.imageId;
        String str2 = this.headMessage;
        ArrayList<String> arrayList = this.smallMessages;
        String str3 = this.messageIconId;
        String str4 = this.buttonName;
        StringBuilder sbW = w.w("HowItWorksCard(imageId=", str, ", headMessage=", str2, ", smallMessages=");
        sbW.append(arrayList);
        sbW.append(", messageIconId=");
        sbW.append(str3);
        sbW.append(", buttonName=");
        return androidx.camera.camera2.internal.l.v(sbW, str4, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.imageId);
        parcel.writeString(this.headMessage);
        parcel.writeStringList(this.smallMessages);
        parcel.writeString(this.messageIconId);
        parcel.writeString(this.buttonName);
    }
}
