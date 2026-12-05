package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import in.swiggy.android.tejas.oldapi.models.tracknew.o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0001\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010\bR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010(\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/OrderInfo;", "Landroid/os/Parcelable;", "", "status", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "", "totalBillAmount", "Ljava/lang/Double;", "getTotalBillAmount", "()Ljava/lang/Double;", "setTotalBillAmount", "(Ljava/lang/Double;)V", "totalPaidAmount", "getTotalPaidAmount", "setTotalPaidAmount", "", PaymentConstants.ITEM_COUNT, "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "setItemCount", "(Ljava/lang/Integer;)V", "orderType", "c", "setOrderType", "jobType", "b", "setJobType", "", "isBuyAnythingOder", "Ljava/lang/Boolean;", "f", "()Ljava/lang/Boolean;", "setBuyAnythingOder", "(Ljava/lang/Boolean;)V", "", "orderCreationDate", "Ljava/lang/Long;", "getOrderCreationDate", "()Ljava/lang/Long;", "setOrderCreationDate", "(Ljava/lang/Long;)V", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OrderInfo implements Parcelable {

    @NotNull
    public static final String JOB_TYPE_INSTAMART = "INSTAMART";

    @NotNull
    public static final String ORDER_TYPE_DASH_BUY = "DASH_BUY";

    @NotNull
    public static final String ORDER_TYPE_DASH_CUSTOM = "DASH_CUSTOM";

    @NotNull
    public static final String ORDER_TYPE_DASH_FOOD = "DASH_FOOD";

    @NotNull
    public static final String ORDER_TYPE_PUDO = "PUDO";

    @SerializedName("buy_anything_order")
    private Boolean isBuyAnythingOder;

    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ITEM_COUNT)
    private Integer itemCount;

    @SerializedName("job_type")
    private String jobType;

    @SerializedName("order_created_at")
    private Long orderCreationDate;

    @SerializedName(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE)
    private String orderType;

    @SerializedName(o.ORDER_STATE_MESSAGE_KEY)
    private String status;

    @SerializedName("total_bill_amount")
    private Double totalBillAmount;

    @SerializedName("total_paid_amount")
    private Double totalPaidAmount;

    @NotNull
    public static final Parcelable.Creator<OrderInfo> CREATOR = new b();

    public static final class b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            parcel.getClass();
            String string = parcel.readString();
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new OrderInfo(string, dValueOf, dValueOf2, numValueOf, string2, string3, boolValueOf, parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new OrderInfo[i2];
        }
    }

    public OrderInfo(String str, Double d2, Double d3, Integer num, String str2, String str3, Boolean bool, Long l2) {
        this.status = str;
        this.totalBillAmount = d2;
        this.totalPaidAmount = d3;
        this.itemCount = num;
        this.orderType = str2;
        this.jobType = str3;
        this.isBuyAnythingOder = bool;
        this.orderCreationDate = l2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getItemCount() {
        return this.itemCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getJobType() {
        return this.jobType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderInfo)) {
            return false;
        }
        OrderInfo orderInfo = (OrderInfo) obj;
        return Intrinsics.e(this.status, orderInfo.status) && Intrinsics.e(this.totalBillAmount, orderInfo.totalBillAmount) && Intrinsics.e(this.totalPaidAmount, orderInfo.totalPaidAmount) && Intrinsics.e(this.itemCount, orderInfo.itemCount) && Intrinsics.e(this.orderType, orderInfo.orderType) && Intrinsics.e(this.jobType, orderInfo.jobType) && Intrinsics.e(this.isBuyAnythingOder, orderInfo.isBuyAnythingOder) && Intrinsics.e(this.orderCreationDate, orderInfo.orderCreationDate);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getIsBuyAnythingOder() {
        return this.isBuyAnythingOder;
    }

    public final int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d2 = this.totalBillAmount;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.totalPaidAmount;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Integer num = this.itemCount;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.orderType;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.jobType;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isBuyAnythingOder;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l2 = this.orderCreationDate;
        return iHashCode7 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.status;
        Double d2 = this.totalBillAmount;
        Double d3 = this.totalPaidAmount;
        Integer num = this.itemCount;
        String str2 = this.orderType;
        String str3 = this.jobType;
        Boolean bool = this.isBuyAnythingOder;
        Long l2 = this.orderCreationDate;
        StringBuilder sb = new StringBuilder("OrderInfo(status=");
        sb.append(str);
        sb.append(", totalBillAmount=");
        sb.append(d2);
        sb.append(", totalPaidAmount=");
        sb.append(d3);
        sb.append(", itemCount=");
        sb.append(num);
        sb.append(", orderType=");
        androidx.compose.ui.unit.a.z(sb, str2, ", jobType=", str3, ", isBuyAnythingOder=");
        sb.append(bool);
        sb.append(", orderCreationDate=");
        sb.append(l2);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.status);
        Double d2 = this.totalBillAmount;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d2);
        }
        Double d3 = this.totalPaidAmount;
        if (d3 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d3);
        }
        Integer num = this.itemCount;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        parcel.writeString(this.orderType);
        parcel.writeString(this.jobType);
        Boolean bool = this.isBuyAnythingOder;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        Long l2 = this.orderCreationDate;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l2);
        }
    }

    public OrderInfo() {
        this(null, null, null, null, null, null, null, null);
    }
}
