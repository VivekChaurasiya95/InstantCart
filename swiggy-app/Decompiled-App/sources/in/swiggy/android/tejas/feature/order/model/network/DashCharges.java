package in.swiggy.android.tejas.feature.order.model.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.dagger.j4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/DashCharges;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/order/model/network/DashChargesType;", "type", "Lin/swiggy/android/tejas/feature/order/model/network/DashChargesType;", "a", "()Lin/swiggy/android/tejas/feature/order/model/network/DashChargesType;", "setType", "(Lin/swiggy/android/tejas/feature/order/model/network/DashChargesType;)V", "", "value", "Ljava/lang/Double;", "b", "()Ljava/lang/Double;", "setValue", "(Ljava/lang/Double;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DashCharges implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DashCharges> CREATOR = new a();

    @SerializedName("type")
    private DashChargesType type;

    @SerializedName("value")
    private Double value;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DashCharges(parcel.readInt() == 0 ? null : DashChargesType.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashCharges[i2];
        }
    }

    public DashCharges(DashChargesType dashChargesType, Double d2) {
        this.type = dashChargesType;
        this.value = d2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DashChargesType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DashCharges)) {
            return false;
        }
        DashCharges dashCharges = (DashCharges) obj;
        return this.type == dashCharges.type && Intrinsics.e(this.value, dashCharges.value);
    }

    public final int hashCode() {
        DashChargesType dashChargesType = this.type;
        int iHashCode = (dashChargesType == null ? 0 : dashChargesType.hashCode()) * 31;
        Double d2 = this.value;
        return iHashCode + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        return "DashCharges(type=" + this.type + ", value=" + this.value + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        DashChargesType dashChargesType = this.type;
        if (dashChargesType == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            dashChargesType.writeToParcel(parcel, i2);
        }
        Double d2 = this.value;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d2);
        }
    }

    public DashCharges() {
        this(null, null);
    }
}
