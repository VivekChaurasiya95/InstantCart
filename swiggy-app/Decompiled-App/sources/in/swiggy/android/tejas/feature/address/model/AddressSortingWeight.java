package in.swiggy.android.tejas.feature.address.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.dagger.j4;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/address/model/AddressSortingWeight;", "Landroid/os/Parcelable;", "", "locationWeight", "Ljava/lang/Double;", "b", "()Ljava/lang/Double;", "addressWeight", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressSortingWeight implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AddressSortingWeight> CREATOR = new a();

    @SerializedName("address_weight")
    private final Double addressWeight;

    @SerializedName("location_weight")
    private final Double locationWeight;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AddressSortingWeight(parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new AddressSortingWeight[i2];
        }
    }

    public AddressSortingWeight(Double d2, Double d3) {
        this.locationWeight = d2;
        this.addressWeight = d3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Double getAddressWeight() {
        return this.addressWeight;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Double getLocationWeight() {
        return this.locationWeight;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Double d2 = this.locationWeight;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d2);
        }
        Double d3 = this.addressWeight;
        if (d3 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d3);
        }
    }

    public AddressSortingWeight() {
        this(null, null);
    }
}
