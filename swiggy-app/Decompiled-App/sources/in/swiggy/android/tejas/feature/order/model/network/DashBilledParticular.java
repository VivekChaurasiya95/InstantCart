package in.swiggy.android.tejas.feature.order.model.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/DashBilledParticular;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/order/model/network/DashBilledItem;", "item", "Lin/swiggy/android/tejas/feature/order/model/network/DashBilledItem;", "b", "()Lin/swiggy/android/tejas/feature/order/model/network/DashBilledItem;", "setItem", "(Lin/swiggy/android/tejas/feature/order/model/network/DashBilledItem;)V", "Lin/swiggy/android/tejas/feature/order/model/network/DashBill;", "bill", "Lin/swiggy/android/tejas/feature/order/model/network/DashBill;", "a", "()Lin/swiggy/android/tejas/feature/order/model/network/DashBill;", "setBill", "(Lin/swiggy/android/tejas/feature/order/model/network/DashBill;)V", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "itemViewDetails", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "c", "()Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "setItemViewDetails", "(Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DashBilledParticular implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DashBilledParticular> CREATOR = new a();

    @SerializedName("bill")
    private DashBill bill;

    @SerializedName("item")
    private DashBilledItem item;

    @SerializedName("itemViewDetails")
    private PaymentDetailUnit itemViewDetails;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DashBilledParticular(parcel.readInt() == 0 ? null : DashBilledItem.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : DashBill.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? PaymentDetailUnit.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashBilledParticular[i2];
        }
    }

    public DashBilledParticular(DashBilledItem dashBilledItem, DashBill dashBill, PaymentDetailUnit paymentDetailUnit) {
        this.item = dashBilledItem;
        this.bill = dashBill;
        this.itemViewDetails = paymentDetailUnit;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DashBill getBill() {
        return this.bill;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DashBilledItem getItem() {
        return this.item;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PaymentDetailUnit getItemViewDetails() {
        return this.itemViewDetails;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        DashBilledItem dashBilledItem = this.item;
        if (dashBilledItem == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            dashBilledItem.writeToParcel(parcel, i2);
        }
        DashBill dashBill = this.bill;
        if (dashBill == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            dashBill.writeToParcel(parcel, i2);
        }
        PaymentDetailUnit paymentDetailUnit = this.itemViewDetails;
        if (paymentDetailUnit == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            paymentDetailUnit.writeToParcel(parcel, i2);
        }
    }

    public DashBilledParticular() {
        this(null, null, null);
    }
}
