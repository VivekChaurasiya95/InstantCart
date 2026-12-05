package in.swiggy.android.tejas.feature.orderdetails;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u001b\u0010\u000bR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\u0017R\u0019\u0010 \u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010\t\u001a\u0004\b!\u0010\u000bR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b#\u0010\u000bR\u0019\u0010$\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b%\u0010\u000bR\u0019\u0010&\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b&\u0010\t\u001a\u0004\b'\u0010\u000bR\u0019\u0010(\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b(\u0010\t\u001a\u0004\b)\u0010\u000bR\u0019\u0010*\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b+\u0010\u000bR\u0019\u0010,\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b,\u0010\t\u001a\u0004\b-\u0010\u000bR\u0019\u0010.\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b.\u0010\t\u001a\u0004\b/\u0010\u000bR\u0019\u00100\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b0\u0010\t\u001a\u0004\b1\u0010\u000bR\u0019\u00103\u001a\u0004\u0018\u0001028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u00107\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b7\u0010\t\u001a\u0004\b8\u0010\u000b¨\u00069"}, d2 = {"Lin/swiggy/android/tejas/feature/orderdetails/DashOrderExtraEventParams;", "Landroid/os/Parcelable;", "", "dashStoreId", "Ljava/lang/Long;", "f", "()Ljava/lang/Long;", "", "dashStoreName", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "", "dashStoreCategoryNameList", "Ljava/util/List;", "e", "()Ljava/util/List;", "dashStoreCategoryIdList", "c", "", "orderTotal", "Ljava/lang/Double;", "j", "()Ljava/lang/Double;", "deliveryCharge", "getDeliveryCharge", "couponCode", "b", "couponDiscount", "getCouponDiscount", "tradeDiscount", "getTradeDiscount", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "a", "pudoPickUpArea", "p", "pudoPickUpAddress", "o", "pudoDropOffArea", "n", "pudoDropOffAddress", "m", "packageDetailsType", "getPackageDetailsType", "itemPackageDetailsType", "i", "itemPackageDetails", "h", "paymentMethods", "l", "", "quantity", "Ljava/lang/Integer;", "s", "()Ljava/lang/Integer;", "storeType", "t", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DashOrderExtraEventParams implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DashOrderExtraEventParams> CREATOR = new a();
    private final String city;
    private final String couponCode;
    private final Double couponDiscount;

    @NotNull
    private final List<Long> dashStoreCategoryIdList;

    @NotNull
    private final List<String> dashStoreCategoryNameList;
    private final Long dashStoreId;
    private final String dashStoreName;
    private final Double deliveryCharge;
    private final String itemPackageDetails;
    private final String itemPackageDetailsType;
    private final Double orderTotal;
    private final String packageDetailsType;
    private final String paymentMethods;
    private final String pudoDropOffAddress;
    private final String pudoDropOffArea;
    private final String pudoPickUpAddress;
    private final String pudoPickUpArea;
    private final Integer quantity;
    private final String storeType;
    private final Double tradeDiscount;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(Long.valueOf(parcel.readLong()));
            }
            return new DashOrderExtraEventParams(lValueOf, string, arrayListCreateStringArrayList, arrayList, parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashOrderExtraEventParams[i2];
        }
    }

    public DashOrderExtraEventParams(Long l2, String str, ArrayList arrayList, ArrayList arrayList2, Double d2, Double d3, String str2, Double d4, Double d5, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num, String str12) {
        arrayList.getClass();
        this.dashStoreId = l2;
        this.dashStoreName = str;
        this.dashStoreCategoryNameList = arrayList;
        this.dashStoreCategoryIdList = arrayList2;
        this.orderTotal = d2;
        this.deliveryCharge = d3;
        this.couponCode = str2;
        this.couponDiscount = d4;
        this.tradeDiscount = d5;
        this.city = str3;
        this.pudoPickUpArea = str4;
        this.pudoPickUpAddress = str5;
        this.pudoDropOffArea = str6;
        this.pudoDropOffAddress = str7;
        this.packageDetailsType = str8;
        this.itemPackageDetailsType = str9;
        this.itemPackageDetails = str10;
        this.paymentMethods = str11;
        this.quantity = num;
        this.storeType = str12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getDashStoreCategoryIdList() {
        return this.dashStoreCategoryIdList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getDashStoreCategoryNameList() {
        return this.dashStoreCategoryNameList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DashOrderExtraEventParams)) {
            return false;
        }
        DashOrderExtraEventParams dashOrderExtraEventParams = (DashOrderExtraEventParams) obj;
        return Intrinsics.e(this.dashStoreId, dashOrderExtraEventParams.dashStoreId) && Intrinsics.e(this.dashStoreName, dashOrderExtraEventParams.dashStoreName) && Intrinsics.e(this.dashStoreCategoryNameList, dashOrderExtraEventParams.dashStoreCategoryNameList) && Intrinsics.e(this.dashStoreCategoryIdList, dashOrderExtraEventParams.dashStoreCategoryIdList) && Intrinsics.e(this.orderTotal, dashOrderExtraEventParams.orderTotal) && Intrinsics.e(this.deliveryCharge, dashOrderExtraEventParams.deliveryCharge) && Intrinsics.e(this.couponCode, dashOrderExtraEventParams.couponCode) && Intrinsics.e(this.couponDiscount, dashOrderExtraEventParams.couponDiscount) && Intrinsics.e(this.tradeDiscount, dashOrderExtraEventParams.tradeDiscount) && Intrinsics.e(this.city, dashOrderExtraEventParams.city) && Intrinsics.e(this.pudoPickUpArea, dashOrderExtraEventParams.pudoPickUpArea) && Intrinsics.e(this.pudoPickUpAddress, dashOrderExtraEventParams.pudoPickUpAddress) && Intrinsics.e(this.pudoDropOffArea, dashOrderExtraEventParams.pudoDropOffArea) && Intrinsics.e(this.pudoDropOffAddress, dashOrderExtraEventParams.pudoDropOffAddress) && Intrinsics.e(this.packageDetailsType, dashOrderExtraEventParams.packageDetailsType) && Intrinsics.e(this.itemPackageDetailsType, dashOrderExtraEventParams.itemPackageDetailsType) && Intrinsics.e(this.itemPackageDetails, dashOrderExtraEventParams.itemPackageDetails) && Intrinsics.e(this.paymentMethods, dashOrderExtraEventParams.paymentMethods) && Intrinsics.e(this.quantity, dashOrderExtraEventParams.quantity) && Intrinsics.e(this.storeType, dashOrderExtraEventParams.storeType);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Long getDashStoreId() {
        return this.dashStoreId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDashStoreName() {
        return this.dashStoreName;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getItemPackageDetails() {
        return this.itemPackageDetails;
    }

    public final int hashCode() {
        Long l2 = this.dashStoreId;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        String str = this.dashStoreName;
        int iD = l.d(l.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.dashStoreCategoryNameList), 31, this.dashStoreCategoryIdList);
        Double d2 = this.orderTotal;
        int iHashCode2 = (iD + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.deliveryCharge;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str2 = this.couponCode;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d4 = this.couponDiscount;
        int iHashCode5 = (iHashCode4 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.tradeDiscount;
        int iHashCode6 = (iHashCode5 + (d5 == null ? 0 : d5.hashCode())) * 31;
        String str3 = this.city;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pudoPickUpArea;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pudoPickUpAddress;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.pudoDropOffArea;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.pudoDropOffAddress;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.packageDetailsType;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.itemPackageDetailsType;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.itemPackageDetails;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.paymentMethods;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num = this.quantity;
        int iHashCode16 = (iHashCode15 + (num == null ? 0 : num.hashCode())) * 31;
        String str12 = this.storeType;
        return iHashCode16 + (str12 != null ? str12.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getItemPackageDetailsType() {
        return this.itemPackageDetailsType;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Double getOrderTotal() {
        return this.orderTotal;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getPaymentMethods() {
        return this.paymentMethods;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getPudoDropOffAddress() {
        return this.pudoDropOffAddress;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getPudoDropOffArea() {
        return this.pudoDropOffArea;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getPudoPickUpAddress() {
        return this.pudoPickUpAddress;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getPudoPickUpArea() {
        return this.pudoPickUpArea;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getStoreType() {
        return this.storeType;
    }

    public final String toString() {
        Long l2 = this.dashStoreId;
        String str = this.dashStoreName;
        List<String> list = this.dashStoreCategoryNameList;
        List<Long> list2 = this.dashStoreCategoryIdList;
        Double d2 = this.orderTotal;
        Double d3 = this.deliveryCharge;
        String str2 = this.couponCode;
        Double d4 = this.couponDiscount;
        Double d5 = this.tradeDiscount;
        String str3 = this.city;
        String str4 = this.pudoPickUpArea;
        String str5 = this.pudoPickUpAddress;
        String str6 = this.pudoDropOffArea;
        String str7 = this.pudoDropOffAddress;
        String str8 = this.packageDetailsType;
        String str9 = this.itemPackageDetailsType;
        String str10 = this.itemPackageDetails;
        String str11 = this.paymentMethods;
        Integer num = this.quantity;
        String str12 = this.storeType;
        StringBuilder sb = new StringBuilder("DashOrderExtraEventParams(dashStoreId=");
        sb.append(l2);
        sb.append(", dashStoreName=");
        sb.append(str);
        sb.append(", dashStoreCategoryNameList=");
        com.google.android.gms.internal.ads.a.y(sb, list, ", dashStoreCategoryIdList=", list2, ", orderTotal=");
        sb.append(d2);
        sb.append(", deliveryCharge=");
        sb.append(d3);
        sb.append(", couponCode=");
        sb.append(str2);
        sb.append(", couponDiscount=");
        sb.append(d4);
        sb.append(", tradeDiscount=");
        sb.append(d5);
        sb.append(", city=");
        sb.append(str3);
        sb.append(", pudoPickUpArea=");
        androidx.compose.ui.unit.a.z(sb, str4, ", pudoPickUpAddress=", str5, ", pudoDropOffArea=");
        androidx.compose.ui.unit.a.z(sb, str6, ", pudoDropOffAddress=", str7, ", packageDetailsType=");
        androidx.compose.ui.unit.a.z(sb, str8, ", itemPackageDetailsType=", str9, ", itemPackageDetails=");
        androidx.compose.ui.unit.a.z(sb, str10, ", paymentMethods=", str11, ", quantity=");
        sb.append(num);
        sb.append(", storeType=");
        sb.append(str12);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Long l2 = this.dashStoreId;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l2);
        }
        parcel.writeString(this.dashStoreName);
        parcel.writeStringList(this.dashStoreCategoryNameList);
        Iterator itR = x0.r(this.dashStoreCategoryIdList, parcel);
        while (itR.hasNext()) {
            parcel.writeLong(((Number) itR.next()).longValue());
        }
        Double d2 = this.orderTotal;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d2);
        }
        Double d3 = this.deliveryCharge;
        if (d3 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d3);
        }
        parcel.writeString(this.couponCode);
        Double d4 = this.couponDiscount;
        if (d4 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d4);
        }
        Double d5 = this.tradeDiscount;
        if (d5 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d5);
        }
        parcel.writeString(this.city);
        parcel.writeString(this.pudoPickUpArea);
        parcel.writeString(this.pudoPickUpAddress);
        parcel.writeString(this.pudoDropOffArea);
        parcel.writeString(this.pudoDropOffAddress);
        parcel.writeString(this.packageDetailsType);
        parcel.writeString(this.itemPackageDetailsType);
        parcel.writeString(this.itemPackageDetails);
        parcel.writeString(this.paymentMethods);
        Integer num = this.quantity;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        parcel.writeString(this.storeType);
    }

    public DashOrderExtraEventParams() {
        this(null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
