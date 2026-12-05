package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R*\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R,\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R$\u0010%\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/CartConfirmationData;", "Landroid/os/Parcelable;", "", "isConfirmed", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setConfirmed", "(Ljava/lang/Boolean;)V", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "", "autoConfirmTime", "Ljava/lang/Long;", "getAutoConfirmTime", "()Ljava/lang/Long;", "setAutoConfirmTime", "(Ljava/lang/Long;)V", "currentServerTime", "getCurrentServerTime", "setCurrentServerTime", "", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "chargeDetails", "Ljava/util/List;", "getChargeDetails", "()Ljava/util/List;", "setChargeDetails", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/feature/timeline/model/Image;", "images", "getImages", "setImages", "billImage", "Lin/swiggy/android/tejas/feature/timeline/model/Image;", "getBillImage", "()Lin/swiggy/android/tejas/feature/timeline/model/Image;", "setBillImage", "(Lin/swiggy/android/tejas/feature/timeline/model/Image;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CartConfirmationData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CartConfirmationData> CREATOR = new a();

    @SerializedName("autoconfirm_time")
    private Long autoConfirmTime;

    @SerializedName("bill_image")
    private Image billImage;

    @SerializedName("payment_details")
    private List<PaymentDetailUnit> chargeDetails;

    @SerializedName("current_server_time")
    private Long currentServerTime;

    @SerializedName("images")
    private List<Image> images;

    @SerializedName("confirmed")
    private Boolean isConfirmed;

    @SerializedName("confirmation_type")
    private String type;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            parcel.getClass();
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            String string = parcel.readString();
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            Long lValueOf2 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = h.a(PaymentDetailUnit.CREATOR, parcel, arrayList3, iA, 1);
                }
                arrayList = arrayList3;
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList4.add(parcel.readInt() == 0 ? null : Image.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList4;
            }
            return new CartConfirmationData(boolValueOf, string, lValueOf, lValueOf2, arrayList, arrayList2, parcel.readInt() != 0 ? Image.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new CartConfirmationData[i2];
        }
    }

    public CartConfirmationData(Boolean bool, String str, Long l2, Long l3, ArrayList arrayList, ArrayList arrayList2, Image image) {
        this.isConfirmed = bool;
        this.type = str;
        this.autoConfirmTime = l2;
        this.currentServerTime = l3;
        this.chargeDetails = arrayList;
        this.images = arrayList2;
        this.billImage = image;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CartConfirmationData)) {
            return false;
        }
        CartConfirmationData cartConfirmationData = (CartConfirmationData) obj;
        return Intrinsics.e(this.isConfirmed, cartConfirmationData.isConfirmed) && Intrinsics.e(this.type, cartConfirmationData.type) && Intrinsics.e(this.autoConfirmTime, cartConfirmationData.autoConfirmTime) && Intrinsics.e(this.currentServerTime, cartConfirmationData.currentServerTime) && Intrinsics.e(this.chargeDetails, cartConfirmationData.chargeDetails) && Intrinsics.e(this.images, cartConfirmationData.images) && Intrinsics.e(this.billImage, cartConfirmationData.billImage);
    }

    public final int hashCode() {
        Boolean bool = this.isConfirmed;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.autoConfirmTime;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.currentServerTime;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        List<PaymentDetailUnit> list = this.chargeDetails;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<Image> list2 = this.images;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Image image = this.billImage;
        return iHashCode6 + (image != null ? image.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.isConfirmed;
        String str = this.type;
        Long l2 = this.autoConfirmTime;
        Long l3 = this.currentServerTime;
        List<PaymentDetailUnit> list = this.chargeDetails;
        List<Image> list2 = this.images;
        Image image = this.billImage;
        StringBuilder sb = new StringBuilder("CartConfirmationData(isConfirmed=");
        sb.append(bool);
        sb.append(", type=");
        sb.append(str);
        sb.append(", autoConfirmTime=");
        sb.append(l2);
        sb.append(", currentServerTime=");
        sb.append(l3);
        sb.append(", chargeDetails=");
        com.google.android.gms.internal.ads.a.y(sb, list, ", images=", list2, ", billImage=");
        sb.append(image);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Boolean bool = this.isConfirmed;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        parcel.writeString(this.type);
        Long l2 = this.autoConfirmTime;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l2);
        }
        Long l3 = this.currentServerTime;
        if (l3 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l3);
        }
        List<PaymentDetailUnit> list = this.chargeDetails;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((PaymentDetailUnit) itN.next()).writeToParcel(parcel, i2);
            }
        }
        List<Image> list2 = this.images;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN2 = j4.n(parcel, 1, list2);
            while (itN2.hasNext()) {
                Image image = (Image) itN2.next();
                if (image == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    image.writeToParcel(parcel, i2);
                }
            }
        }
        Image image2 = this.billImage;
        if (image2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            image2.writeToParcel(parcel, i2);
        }
    }

    public CartConfirmationData() {
        this(Boolean.FALSE, null, null, null, null, null, null);
    }
}
