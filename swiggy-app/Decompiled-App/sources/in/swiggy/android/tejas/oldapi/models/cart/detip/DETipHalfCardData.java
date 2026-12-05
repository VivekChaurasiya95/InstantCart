package in.swiggy.android.tejas.oldapi.models.cart.detip;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R.\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/detip/DETipHalfCardData;", "Landroid/os/Parcelable;", "", "imageId", "Ljava/lang/String;", "getImageId", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "getTitle", "headMessage", "getHeadMessage", "messageIconId", "getMessageIconId", "buttonName", "getButtonName", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "smallMessages", "Ljava/util/ArrayList;", "getSmallMessages", "()Ljava/util/ArrayList;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DETipHalfCardData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DETipHalfCardData> CREATOR = new a();

    @SerializedName("buttonName")
    private final String buttonName;

    @SerializedName("headMessage")
    private final String headMessage;

    @SerializedName("imageId")
    private final String imageId;

    @SerializedName("messageIconId")
    private final String messageIconId;

    @SerializedName("smallMessages")
    private final ArrayList<String> smallMessages;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DETipHalfCardData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DETipHalfCardData[i2];
        }
    }

    public DETipHalfCardData(String str, String str2, String str3, String str4, String str5, ArrayList arrayList) {
        this.imageId = str;
        this.title = str2;
        this.headMessage = str3;
        this.messageIconId = str4;
        this.buttonName = str5;
        this.smallMessages = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DETipHalfCardData)) {
            return false;
        }
        DETipHalfCardData dETipHalfCardData = (DETipHalfCardData) obj;
        return Intrinsics.e(this.imageId, dETipHalfCardData.imageId) && Intrinsics.e(this.title, dETipHalfCardData.title) && Intrinsics.e(this.headMessage, dETipHalfCardData.headMessage) && Intrinsics.e(this.messageIconId, dETipHalfCardData.messageIconId) && Intrinsics.e(this.buttonName, dETipHalfCardData.buttonName) && Intrinsics.e(this.smallMessages, dETipHalfCardData.smallMessages);
    }

    public final int hashCode() {
        String str = this.imageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.headMessage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.messageIconId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.buttonName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ArrayList<String> arrayList = this.smallMessages;
        return iHashCode5 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        String str = this.imageId;
        String str2 = this.title;
        String str3 = this.headMessage;
        String str4 = this.messageIconId;
        String str5 = this.buttonName;
        ArrayList<String> arrayList = this.smallMessages;
        StringBuilder sbW = w.w("DETipHalfCardData(imageId=", str, ", title=", str2, ", headMessage=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", messageIconId=", str4, ", buttonName=");
        sbW.append(str5);
        sbW.append(", smallMessages=");
        sbW.append(arrayList);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.imageId);
        parcel.writeString(this.title);
        parcel.writeString(this.headMessage);
        parcel.writeString(this.messageIconId);
        parcel.writeString(this.buttonName);
        parcel.writeStringList(this.smallMessages);
    }

    public DETipHalfCardData() {
        this(null, null, null, null, null, null);
    }
}
