package in.swiggy.android.tejas.feature.order.model.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.dagger.j4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;", "Landroid/os/Parcelable;", "", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, "Ljava/lang/Double;", "a", "()Ljava/lang/Double;", "setLatitude", "(Ljava/lang/Double;)V", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "b", "setLongitude", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DashLocation implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DashLocation> CREATOR = new a();

    @SerializedName(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE)
    private Double latitude;

    @SerializedName(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE)
    private Double longitude;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DashLocation(parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashLocation[i2];
        }
    }

    public DashLocation(Double d2, Double d3) {
        this.latitude = d2;
        this.longitude = d3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    public final LatLng c() {
        Double d2 = this.latitude;
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double dDoubleValue2 = d2 != null ? d2.doubleValue() : 0.0d;
        Double d3 = this.longitude;
        if (d3 != null) {
            dDoubleValue = d3.doubleValue();
        }
        return new LatLng(dDoubleValue2, dDoubleValue);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DashLocation)) {
            return false;
        }
        DashLocation dashLocation = (DashLocation) obj;
        return Intrinsics.e(this.latitude, dashLocation.latitude) && Intrinsics.e(this.longitude, dashLocation.longitude);
    }

    public final int hashCode() {
        Double d2 = this.latitude;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.longitude;
        return iHashCode + (d3 != null ? d3.hashCode() : 0);
    }

    public final String toString() {
        return "DashLocation(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Double d2 = this.latitude;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d2);
        }
        Double d3 = this.longitude;
        if (d3 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d3);
        }
    }

    public DashLocation() {
        this(null, null);
    }
}
