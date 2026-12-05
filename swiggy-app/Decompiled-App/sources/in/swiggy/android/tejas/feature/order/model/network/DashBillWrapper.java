package in.swiggy.android.tejas.feature.order.model.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R$\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR*\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0017R*\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R$\u0010'\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u000b\u001a\u0004\b(\u0010\r\"\u0004\b)\u0010\u000fR$\u0010*\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u000b\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\u000fR$\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00064"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/DashBillWrapper;", "Landroid/os/Parcelable;", "", "calculationStrategy", "Ljava/lang/String;", "getCalculationStrategy", "()Ljava/lang/String;", "setCalculationStrategy", "(Ljava/lang/String;)V", "", "totalBill", "Ljava/lang/Double;", "e", "()Ljava/lang/Double;", "setTotalBill", "(Ljava/lang/Double;)V", "", "Lin/swiggy/android/tejas/feature/order/model/network/DashCharges;", "charges", "Ljava/util/List;", "a", "()Ljava/util/List;", "setCharges", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/feature/order/model/network/DashTax;", "taxes", "getTaxes", "setTaxes", "totalItemCost", "g", "setTotalItemCost", "Lin/swiggy/android/tejas/feature/order/model/network/DashDiscount;", "discounts", "b", "setDiscounts", "Lin/swiggy/android/tejas/feature/order/model/network/DashBilledParticular;", FirebaseAnalytics.Param.ITEMS, "c", "setItems", "totalDiscountAmount", "f", "setTotalDiscountAmount", "totalSavingsDiners", "h", "setTotalSavingsDiners", "", "isPostDDROrder", "Ljava/lang/Boolean;", "i", "()Ljava/lang/Boolean;", "setPostDDROrder", "(Ljava/lang/Boolean;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DashBillWrapper implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DashBillWrapper> CREATOR = new a();

    @SerializedName("calculationStrategy")
    private String calculationStrategy;

    @SerializedName("charges")
    private List<DashCharges> charges;

    @SerializedName("discounts")
    private List<DashDiscount> discounts;

    @SerializedName("isPostDDROrder")
    private Boolean isPostDDROrder;

    @SerializedName("billedItems")
    private List<DashBilledParticular> items;

    @SerializedName("taxes")
    private List<DashTax> taxes;

    @SerializedName("totalBill")
    private Double totalBill;

    @SerializedName("totalDiscountAmount")
    private Double totalDiscountAmount;

    @SerializedName("totalItemCost")
    private Double totalItemCost;

    @SerializedName("totalSavings")
    private Double totalSavingsDiners;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            ArrayList arrayList4;
            parcel.getClass();
            String string = parcel.readString();
            Boolean boolValueOf = null;
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = com.swiggy.gandalf.widgets.v2.h.a(DashCharges.CREATOR, parcel, arrayList, iA, 1);
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                int iA2 = 0;
                while (iA2 != i3) {
                    iA2 = com.swiggy.gandalf.widgets.v2.h.a(DashTax.CREATOR, parcel, arrayList2, iA2, 1);
                }
            }
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i4 = parcel.readInt();
                arrayList3 = new ArrayList(i4);
                int iA3 = 0;
                while (iA3 != i4) {
                    iA3 = com.swiggy.gandalf.widgets.v2.h.a(DashDiscount.CREATOR, parcel, arrayList3, iA3, 1);
                }
            }
            if (parcel.readInt() == 0) {
                arrayList4 = null;
            } else {
                int i5 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i5);
                int iA4 = 0;
                while (iA4 != i5) {
                    iA4 = com.swiggy.gandalf.widgets.v2.h.a(DashBilledParticular.CREATOR, parcel, arrayList5, iA4, 1);
                }
                arrayList4 = arrayList5;
            }
            Double dValueOf3 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf4 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new DashBillWrapper(string, dValueOf, arrayList, arrayList2, dValueOf2, arrayList3, arrayList4, dValueOf3, dValueOf4, boolValueOf);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashBillWrapper[i2];
        }
    }

    public DashBillWrapper(String str, Double d2, ArrayList arrayList, ArrayList arrayList2, Double d3, ArrayList arrayList3, ArrayList arrayList4, Double d4, Double d5, Boolean bool) {
        this.calculationStrategy = str;
        this.totalBill = d2;
        this.charges = arrayList;
        this.taxes = arrayList2;
        this.totalItemCost = d3;
        this.discounts = arrayList3;
        this.items = arrayList4;
        this.totalDiscountAmount = d4;
        this.totalSavingsDiners = d5;
        this.isPostDDROrder = bool;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getCharges() {
        return this.charges;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getDiscounts() {
        return this.discounts;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Double getTotalBill() {
        return this.totalBill;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DashBillWrapper)) {
            return false;
        }
        DashBillWrapper dashBillWrapper = (DashBillWrapper) obj;
        return Intrinsics.e(this.calculationStrategy, dashBillWrapper.calculationStrategy) && Intrinsics.e(this.totalBill, dashBillWrapper.totalBill) && Intrinsics.e(this.charges, dashBillWrapper.charges) && Intrinsics.e(this.taxes, dashBillWrapper.taxes) && Intrinsics.e(this.totalItemCost, dashBillWrapper.totalItemCost) && Intrinsics.e(this.discounts, dashBillWrapper.discounts) && Intrinsics.e(this.items, dashBillWrapper.items) && Intrinsics.e(this.totalDiscountAmount, dashBillWrapper.totalDiscountAmount) && Intrinsics.e(this.totalSavingsDiners, dashBillWrapper.totalSavingsDiners) && Intrinsics.e(this.isPostDDROrder, dashBillWrapper.isPostDDROrder);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Double getTotalDiscountAmount() {
        return this.totalDiscountAmount;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Double getTotalItemCost() {
        return this.totalItemCost;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Double getTotalSavingsDiners() {
        return this.totalSavingsDiners;
    }

    public final int hashCode() {
        String str = this.calculationStrategy;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d2 = this.totalBill;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        List<DashCharges> list = this.charges;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<DashTax> list2 = this.taxes;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Double d3 = this.totalItemCost;
        int iHashCode5 = (iHashCode4 + (d3 == null ? 0 : d3.hashCode())) * 31;
        List<DashDiscount> list3 = this.discounts;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<DashBilledParticular> list4 = this.items;
        int iHashCode7 = (iHashCode6 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Double d4 = this.totalDiscountAmount;
        int iHashCode8 = (iHashCode7 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.totalSavingsDiners;
        int iHashCode9 = (iHashCode8 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Boolean bool = this.isPostDDROrder;
        return iHashCode9 + (bool != null ? bool.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Boolean getIsPostDDROrder() {
        return this.isPostDDROrder;
    }

    public final String toString() {
        String str = this.calculationStrategy;
        Double d2 = this.totalBill;
        List<DashCharges> list = this.charges;
        List<DashTax> list2 = this.taxes;
        Double d3 = this.totalItemCost;
        List<DashDiscount> list3 = this.discounts;
        List<DashBilledParticular> list4 = this.items;
        Double d4 = this.totalDiscountAmount;
        Double d5 = this.totalSavingsDiners;
        Boolean bool = this.isPostDDROrder;
        StringBuilder sb = new StringBuilder("DashBillWrapper(calculationStrategy=");
        sb.append(str);
        sb.append(", totalBill=");
        sb.append(d2);
        sb.append(", charges=");
        com.google.android.gms.internal.ads.a.y(sb, list, ", taxes=", list2, ", totalItemCost=");
        sb.append(d3);
        sb.append(", discounts=");
        sb.append(list3);
        sb.append(", items=");
        sb.append(list4);
        sb.append(", totalDiscountAmount=");
        sb.append(d4);
        sb.append(", totalSavingsDiners=");
        sb.append(d5);
        sb.append(", isPostDDROrder=");
        sb.append(bool);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.calculationStrategy);
        Double d2 = this.totalBill;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d2);
        }
        List<DashCharges> list = this.charges;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((DashCharges) itN.next()).writeToParcel(parcel, i2);
            }
        }
        List<DashTax> list2 = this.taxes;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN2 = j4.n(parcel, 1, list2);
            while (itN2.hasNext()) {
                ((DashTax) itN2.next()).writeToParcel(parcel, i2);
            }
        }
        Double d3 = this.totalItemCost;
        if (d3 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d3);
        }
        List<DashDiscount> list3 = this.discounts;
        if (list3 == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN3 = j4.n(parcel, 1, list3);
            while (itN3.hasNext()) {
                ((DashDiscount) itN3.next()).writeToParcel(parcel, i2);
            }
        }
        List<DashBilledParticular> list4 = this.items;
        if (list4 == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN4 = j4.n(parcel, 1, list4);
            while (itN4.hasNext()) {
                ((DashBilledParticular) itN4.next()).writeToParcel(parcel, i2);
            }
        }
        Double d4 = this.totalDiscountAmount;
        if (d4 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d4);
        }
        Double d5 = this.totalSavingsDiners;
        if (d5 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d5);
        }
        Boolean bool = this.isPostDDROrder;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
    }

    public DashBillWrapper() {
        this(null, null, null, null, null, null, null, null, null, null);
    }
}
