package in.swiggy.android.tejas.feature.orderdetails;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/feature/orderdetails/DashOrderItemDetails;", "Landroid/os/Parcelable;", "", "name", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "", "count", "I", "b", "()I", "", "subtotal", "Ljava/lang/Double;", "g", "()Ljava/lang/Double;", "", "addsOns", "Ljava/util/List;", "a", "()Ljava/util/List;", "variants", "h", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "itemViewDetails", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "e", "()Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "guestCount", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DashOrderItemDetails implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DashOrderItemDetails> CREATOR = new a();

    @NotNull
    private final List<String> addsOns;
    private final int count;
    private final Integer guestCount;
    private final PaymentDetailUnit itemViewDetails;
    private final String name;
    private final Double subtotal;

    @NotNull
    private final List<String> variants;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DashOrderItemDetails(parcel.readString(), parcel.readInt(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readInt() == 0 ? null : PaymentDetailUnit.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashOrderItemDetails[i2];
        }
    }

    public DashOrderItemDetails(String str, int i2, Double d2, ArrayList arrayList, ArrayList arrayList2, PaymentDetailUnit paymentDetailUnit, Integer num) {
        arrayList.getClass();
        arrayList2.getClass();
        this.name = str;
        this.count = i2;
        this.subtotal = d2;
        this.addsOns = arrayList;
        this.variants = arrayList2;
        this.itemViewDetails = paymentDetailUnit;
        this.guestCount = num;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getAddsOns() {
        return this.addsOns;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getGuestCount() {
        return this.guestCount;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final PaymentDetailUnit getItemViewDetails() {
        return this.itemViewDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DashOrderItemDetails)) {
            return false;
        }
        DashOrderItemDetails dashOrderItemDetails = (DashOrderItemDetails) obj;
        return Intrinsics.e(this.name, dashOrderItemDetails.name) && this.count == dashOrderItemDetails.count && Intrinsics.e(this.subtotal, dashOrderItemDetails.subtotal) && Intrinsics.e(this.addsOns, dashOrderItemDetails.addsOns) && Intrinsics.e(this.variants, dashOrderItemDetails.variants) && Intrinsics.e(this.itemViewDetails, dashOrderItemDetails.itemViewDetails) && Intrinsics.e(this.guestCount, dashOrderItemDetails.guestCount);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Double getSubtotal() {
        return this.subtotal;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final List getVariants() {
        return this.variants;
    }

    public final int hashCode() {
        String str = this.name;
        int iB = l.b(this.count, (str == null ? 0 : str.hashCode()) * 31, 31);
        Double d2 = this.subtotal;
        int iD = l.d(l.d((iB + (d2 == null ? 0 : d2.hashCode())) * 31, 31, this.addsOns), 31, this.variants);
        PaymentDetailUnit paymentDetailUnit = this.itemViewDetails;
        int iHashCode = (iD + (paymentDetailUnit == null ? 0 : paymentDetailUnit.hashCode())) * 31;
        Integer num = this.guestCount;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        String str = this.name;
        int i2 = this.count;
        Double d2 = this.subtotal;
        List<String> list = this.addsOns;
        List<String> list2 = this.variants;
        PaymentDetailUnit paymentDetailUnit = this.itemViewDetails;
        Integer num = this.guestCount;
        StringBuilder sbR = androidx.activity.a.r(i2, "DashOrderItemDetails(name=", str, ", count=", ", subtotal=");
        sbR.append(d2);
        sbR.append(", addsOns=");
        sbR.append(list);
        sbR.append(", variants=");
        sbR.append(list2);
        sbR.append(", itemViewDetails=");
        sbR.append(paymentDetailUnit);
        sbR.append(", guestCount=");
        return a1.l(sbR, num, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.name);
        parcel.writeInt(this.count);
        Double d2 = this.subtotal;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d2);
        }
        parcel.writeStringList(this.addsOns);
        parcel.writeStringList(this.variants);
        PaymentDetailUnit paymentDetailUnit = this.itemViewDetails;
        if (paymentDetailUnit == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            paymentDetailUnit.writeToParcel(parcel, i2);
        }
        Integer num = this.guestCount;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
    }
}
