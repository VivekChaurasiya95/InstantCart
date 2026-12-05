package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/UnToldStoriesCardData;", "Landroid/os/Parcelable;", "", "headMessage", "Ljava/lang/String;", "getHeadMessage", "()Ljava/lang/String;", "topMessage", "getTopMessage", "bottomMessage", "getBottomMessage", "helpButtonName", "getHelpButtonName", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/ThankYouMessage;", "thankYouMessage", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/ThankYouMessage;", "getThankYouMessage", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/ThankYouMessage;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/DeInfo;", "deInfo", "Ljava/util/List;", "getDeInfo", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class UnToldStoriesCardData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<UnToldStoriesCardData> CREATOR = new a();

    @SerializedName("bottomMessage")
    @NotNull
    private final String bottomMessage;

    @SerializedName("deInfo")
    @NotNull
    private final List<DeInfo> deInfo;

    @SerializedName("headMessage")
    @NotNull
    private final String headMessage;

    @SerializedName("helpButtonName")
    @NotNull
    private final String helpButtonName;

    @SerializedName("thankYouMessage")
    private final ThankYouMessage thankYouMessage;

    @SerializedName("topMessage")
    @NotNull
    private final String topMessage;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            ThankYouMessage thankYouMessageCreateFromParcel = parcel.readInt() == 0 ? null : ThankYouMessage.CREATOR.createFromParcel(parcel);
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iA = 0;
            while (iA != i2) {
                iA = com.swiggy.gandalf.widgets.v2.h.a(DeInfo.CREATOR, parcel, arrayList, iA, 1);
            }
            return new UnToldStoriesCardData(string, string2, string3, string4, thankYouMessageCreateFromParcel, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new UnToldStoriesCardData[i2];
        }
    }

    public UnToldStoriesCardData(String str, String str2, String str3, String str4, ThankYouMessage thankYouMessage, ArrayList arrayList) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.headMessage = str;
        this.topMessage = str2;
        this.bottomMessage = str3;
        this.helpButtonName = str4;
        this.thankYouMessage = thankYouMessage;
        this.deInfo = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnToldStoriesCardData)) {
            return false;
        }
        UnToldStoriesCardData unToldStoriesCardData = (UnToldStoriesCardData) obj;
        return Intrinsics.e(this.headMessage, unToldStoriesCardData.headMessage) && Intrinsics.e(this.topMessage, unToldStoriesCardData.topMessage) && Intrinsics.e(this.bottomMessage, unToldStoriesCardData.bottomMessage) && Intrinsics.e(this.helpButtonName, unToldStoriesCardData.helpButtonName) && Intrinsics.e(this.thankYouMessage, unToldStoriesCardData.thankYouMessage) && Intrinsics.e(this.deInfo, unToldStoriesCardData.deInfo);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(this.headMessage.hashCode() * 31, 31, this.topMessage), 31, this.bottomMessage), 31, this.helpButtonName);
        ThankYouMessage thankYouMessage = this.thankYouMessage;
        return this.deInfo.hashCode() + ((iB + (thankYouMessage == null ? 0 : thankYouMessage.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.headMessage;
        String str2 = this.topMessage;
        String str3 = this.bottomMessage;
        String str4 = this.helpButtonName;
        ThankYouMessage thankYouMessage = this.thankYouMessage;
        List<DeInfo> list = this.deInfo;
        StringBuilder sbW = w.w("UnToldStoriesCardData(headMessage=", str, ", topMessage=", str2, ", bottomMessage=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", helpButtonName=", str4, ", thankYouMessage=");
        sbW.append(thankYouMessage);
        sbW.append(", deInfo=");
        sbW.append(list);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.headMessage);
        parcel.writeString(this.topMessage);
        parcel.writeString(this.bottomMessage);
        parcel.writeString(this.helpButtonName);
        ThankYouMessage thankYouMessage = this.thankYouMessage;
        if (thankYouMessage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            thankYouMessage.writeToParcel(parcel, i2);
        }
        Iterator itR = x0.r(this.deInfo, parcel);
        while (itR.hasNext()) {
            ((DeInfo) itR.next()).writeToParcel(parcel, i2);
        }
    }
}
