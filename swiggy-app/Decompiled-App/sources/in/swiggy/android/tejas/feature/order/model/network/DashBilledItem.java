package in.swiggy.android.tejas.feature.order.model.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/DashBilledItem;", "Landroid/os/Parcelable;", "", "id", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/feature/order/model/network/DashPackageDetails;", "packageDetails", "Lin/swiggy/android/tejas/feature/order/model/network/DashPackageDetails;", "b", "()Lin/swiggy/android/tejas/feature/order/model/network/DashPackageDetails;", "setPackageDetails", "(Lin/swiggy/android/tejas/feature/order/model/network/DashPackageDetails;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DashBilledItem implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DashBilledItem> CREATOR = new a();

    @SerializedName("itemId")
    private String id;

    @SerializedName("packageDetails")
    private DashPackageDetails packageDetails;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DashBilledItem(parcel.readString(), parcel.readInt() == 0 ? null : DashPackageDetails.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashBilledItem[i2];
        }
    }

    public DashBilledItem(String str, DashPackageDetails dashPackageDetails) {
        this.id = str;
        this.packageDetails = dashPackageDetails;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DashPackageDetails getPackageDetails() {
        return this.packageDetails;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DashBilledItem)) {
            return false;
        }
        DashBilledItem dashBilledItem = (DashBilledItem) obj;
        return Intrinsics.e(this.id, dashBilledItem.id) && Intrinsics.e(this.packageDetails, dashBilledItem.packageDetails);
    }

    public final int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DashPackageDetails dashPackageDetails = this.packageDetails;
        return iHashCode + (dashPackageDetails != null ? dashPackageDetails.hashCode() : 0);
    }

    public final String toString() {
        return "DashBilledItem(id=" + this.id + ", packageDetails=" + this.packageDetails + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.id);
        DashPackageDetails dashPackageDetails = this.packageDetails;
        if (dashPackageDetails == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            dashPackageDetails.writeToParcel(parcel, i2);
        }
    }

    public DashBilledItem() {
        this(null, null);
    }
}
