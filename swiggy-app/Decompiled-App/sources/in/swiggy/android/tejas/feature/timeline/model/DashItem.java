package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010,\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u0010/\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010'\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+R$\u00102\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0004\u001a\u0004\b3\u0010\u0006\"\u0004\b4\u0010\bR$\u00105\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0004\u001a\u0004\b6\u0010\u0006\"\u0004\b7\u0010\bR$\u00109\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/DashItem;", "Landroid/os/Parcelable;", "", "itemId", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setItemId", "(Ljava/lang/String;)V", "name", "g", "setName", "", "quantity", "Ljava/lang/Integer;", "getQuantity", "()Ljava/lang/Integer;", "setQuantity", "(Ljava/lang/Integer;)V", "", "price", "Ljava/lang/Double;", "h", "()Ljava/lang/Double;", "setPrice", "(Ljava/lang/Double;)V", "", "Lin/swiggy/android/tejas/feature/timeline/model/Image;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Ljava/util/List;", "b", "()Ljava/util/List;", "setImage", "(Ljava/util/List;)V", "alternatives", "a", "setAlternatives", "", "isAvailable", "Ljava/lang/Boolean;", "j", "()Ljava/lang/Boolean;", "setAvailable", "(Ljava/lang/Boolean;)V", "isSelected", "m", "o", "isRejected", "l", "n", "type", "i", "setType", "itemState", "e", "setItemState", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "itemViewDetails", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "f", "()Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "setItemViewDetails", "(Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DashItem implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DashItem> CREATOR = new a();

    @SerializedName("alternatives")
    private List<DashItem> alternatives;

    @SerializedName("images")
    private List<Image> image;

    @SerializedName("available")
    private Boolean isAvailable;

    @SerializedName("removed")
    private Boolean isRejected;

    @SerializedName("selected")
    private Boolean isSelected;

    @SerializedName("id")
    private String itemId;

    @SerializedName("itemState")
    private String itemState;

    @SerializedName("itemViewDetails")
    private PaymentDetailUnit itemViewDetails;

    @SerializedName("name")
    private String name;

    @SerializedName("price")
    private Double price;

    @SerializedName("quantity")
    private Integer quantity;

    @SerializedName("type")
    private String type;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = h.a(Image.CREATOR, parcel, arrayList, iA, 1);
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                int iA2 = 0;
                while (iA2 != i3) {
                    iA2 = h.a(DashItem.CREATOR, parcel, arrayList2, iA2, 1);
                }
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new DashItem(string, string2, numValueOf, dValueOf, arrayList, arrayList2, boolValueOf, boolValueOf2, boolValueOf3, parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? PaymentDetailUnit.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashItem[i2];
        }
    }

    public DashItem(String str, String str2, Integer num, Double d2, ArrayList arrayList, ArrayList arrayList2, Boolean bool, Boolean bool2, Boolean bool3, String str3, String str4, PaymentDetailUnit paymentDetailUnit) {
        this.itemId = str;
        this.name = str2;
        this.quantity = num;
        this.price = d2;
        this.image = arrayList;
        this.alternatives = arrayList2;
        this.isAvailable = bool;
        this.isSelected = bool2;
        this.isRejected = bool3;
        this.type = str3;
        this.itemState = str4;
        this.itemViewDetails = paymentDetailUnit;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getAlternatives() {
        return this.alternatives;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getItemState() {
        return this.itemState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DashItem)) {
            return false;
        }
        DashItem dashItem = (DashItem) obj;
        return Intrinsics.e(this.itemId, dashItem.itemId) && Intrinsics.e(this.name, dashItem.name) && Intrinsics.e(this.quantity, dashItem.quantity) && Intrinsics.e(this.price, dashItem.price) && Intrinsics.e(this.image, dashItem.image) && Intrinsics.e(this.alternatives, dashItem.alternatives) && Intrinsics.e(this.isAvailable, dashItem.isAvailable) && Intrinsics.e(this.isSelected, dashItem.isSelected) && Intrinsics.e(this.isRejected, dashItem.isRejected) && Intrinsics.e(this.type, dashItem.type) && Intrinsics.e(this.itemState, dashItem.itemState) && Intrinsics.e(this.itemViewDetails, dashItem.itemViewDetails);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final PaymentDetailUnit getItemViewDetails() {
        return this.itemViewDetails;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Double getPrice() {
        return this.price;
    }

    public final int hashCode() {
        String str = this.itemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.quantity;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Double d2 = this.price;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        List<Image> list = this.image;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<DashItem> list2 = this.alternatives;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.isAvailable;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isSelected;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isRejected;
        int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.itemState;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PaymentDetailUnit paymentDetailUnit = this.itemViewDetails;
        return iHashCode11 + (paymentDetailUnit != null ? paymentDetailUnit.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Boolean getIsRejected() {
        return this.isRejected;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getIsSelected() {
        return this.isSelected;
    }

    public final void n() {
        this.isRejected = Boolean.TRUE;
    }

    public final void o() {
        this.isSelected = Boolean.TRUE;
    }

    public final String toString() {
        String str = this.itemId;
        String str2 = this.name;
        Integer num = this.quantity;
        Double d2 = this.price;
        List<Image> list = this.image;
        List<DashItem> list2 = this.alternatives;
        Boolean bool = this.isAvailable;
        Boolean bool2 = this.isSelected;
        Boolean bool3 = this.isRejected;
        String str3 = this.type;
        String str4 = this.itemState;
        PaymentDetailUnit paymentDetailUnit = this.itemViewDetails;
        StringBuilder sbW = w.w("DashItem(itemId=", str, ", name=", str2, ", quantity=");
        sbW.append(num);
        sbW.append(", price=");
        sbW.append(d2);
        sbW.append(", image=");
        com.google.android.gms.internal.ads.a.y(sbW, list, ", alternatives=", list2, ", isAvailable=");
        a1.z(sbW, bool, ", isSelected=", bool2, ", isRejected=");
        k.A(sbW, bool3, ", type=", str3, ", itemState=");
        sbW.append(str4);
        sbW.append(", itemViewDetails=");
        sbW.append(paymentDetailUnit);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.itemId);
        parcel.writeString(this.name);
        Integer num = this.quantity;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        Double d2 = this.price;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d2);
        }
        List<Image> list = this.image;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((Image) itN.next()).writeToParcel(parcel, i2);
            }
        }
        List<DashItem> list2 = this.alternatives;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN2 = j4.n(parcel, 1, list2);
            while (itN2.hasNext()) {
                ((DashItem) itN2.next()).writeToParcel(parcel, i2);
            }
        }
        Boolean bool = this.isAvailable;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        Boolean bool2 = this.isSelected;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool2);
        }
        Boolean bool3 = this.isRejected;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool3);
        }
        parcel.writeString(this.type);
        parcel.writeString(this.itemState);
        PaymentDetailUnit paymentDetailUnit = this.itemViewDetails;
        if (paymentDetailUnit == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            paymentDetailUnit.writeToParcel(parcel, i2);
        }
    }

    public DashItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
