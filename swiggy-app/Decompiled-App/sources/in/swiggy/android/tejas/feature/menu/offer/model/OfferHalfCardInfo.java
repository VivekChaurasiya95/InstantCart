package in.swiggy.android.tejas.feature.menu.offer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/offer/model/OfferHalfCardInfo;", "Landroid/os/Parcelable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "g", "()Ljava/lang/String;", "subtitle", "f", "couponCode", "c", "offerImageId", "e", "tncTitle", "i", "", "tnc", "Ljava/util/List;", "h", "()Ljava/util/List;", "Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", "businessLine", "Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", "b", "()Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", "j", "(Lin/swiggy/android/commons/utils/imageutil/BusinessLine;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OfferHalfCardInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OfferHalfCardInfo> CREATOR = new a();
    private BusinessLine businessLine;

    @SerializedName("couponCode")
    private final String couponCode;

    @SerializedName("offerImageId")
    private final String offerImageId;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("tnc")
    private final List<String> tnc;

    @SerializedName("tncTitle")
    private final String tncTitle;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OfferHalfCardInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readInt() == 0 ? null : BusinessLine.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new OfferHalfCardInfo[i2];
        }
    }

    public OfferHalfCardInfo(String str, String str2, String str3, String str4, String str5, List list, BusinessLine businessLine) {
        this.title = str;
        this.subtitle = str2;
        this.couponCode = str3;
        this.offerImageId = str4;
        this.tncTitle = str5;
        this.tnc = list;
        this.businessLine = businessLine;
    }

    public static OfferHalfCardInfo a(OfferHalfCardInfo offerHalfCardInfo, BusinessLine businessLine) {
        return new OfferHalfCardInfo(offerHalfCardInfo.title, offerHalfCardInfo.subtitle, offerHalfCardInfo.couponCode, offerHalfCardInfo.offerImageId, offerHalfCardInfo.tncTitle, offerHalfCardInfo.tnc, businessLine);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final BusinessLine getBusinessLine() {
        return this.businessLine;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getOfferImageId() {
        return this.offerImageId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfferHalfCardInfo)) {
            return false;
        }
        OfferHalfCardInfo offerHalfCardInfo = (OfferHalfCardInfo) obj;
        return Intrinsics.e(this.title, offerHalfCardInfo.title) && Intrinsics.e(this.subtitle, offerHalfCardInfo.subtitle) && Intrinsics.e(this.couponCode, offerHalfCardInfo.couponCode) && Intrinsics.e(this.offerImageId, offerHalfCardInfo.offerImageId) && Intrinsics.e(this.tncTitle, offerHalfCardInfo.tncTitle) && Intrinsics.e(this.tnc, offerHalfCardInfo.tnc) && this.businessLine == offerHalfCardInfo.businessLine;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final List getTnc() {
        return this.tnc;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.couponCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.offerImageId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tncTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.tnc;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        BusinessLine businessLine = this.businessLine;
        return iHashCode6 + (businessLine != null ? businessLine.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTncTitle() {
        return this.tncTitle;
    }

    public final void j(BusinessLine businessLine) {
        this.businessLine = businessLine;
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.couponCode;
        String str4 = this.offerImageId;
        String str5 = this.tncTitle;
        List<String> list = this.tnc;
        BusinessLine businessLine = this.businessLine;
        StringBuilder sbW = w.w("OfferHalfCardInfo(title=", str, ", subtitle=", str2, ", couponCode=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", offerImageId=", str4, ", tncTitle=");
        androidx.activity.a.A(sbW, str5, ", tnc=", list, ", businessLine=");
        sbW.append(businessLine);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeString(this.couponCode);
        parcel.writeString(this.offerImageId);
        parcel.writeString(this.tncTitle);
        parcel.writeStringList(this.tnc);
        BusinessLine businessLine = this.businessLine;
        if (businessLine == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(businessLine.name());
        }
    }
}
