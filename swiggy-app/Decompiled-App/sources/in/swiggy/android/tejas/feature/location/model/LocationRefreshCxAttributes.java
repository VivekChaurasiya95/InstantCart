package in.swiggy.android.tejas.feature.location.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0007¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/location/model/LocationRefreshCxAttributes;", "Landroid/os/Parcelable;", "", "xpFlag", "Ljava/lang/Boolean;", "", "testVariant", "Ljava/lang/String;", "", "gpsFetchCount", "Ljava/lang/Integer;", "gpsFetchSuccess", "accepted", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LocationRefreshCxAttributes implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<LocationRefreshCxAttributes> CREATOR = new a();

    @SerializedName("accepted")
    public String accepted;

    @SerializedName("gps-fetch-count")
    public Integer gpsFetchCount;

    @SerializedName("gps-fetch-success")
    public Boolean gpsFetchSuccess;

    @SerializedName("test-variant")
    public String testVariant;

    @SerializedName("xp-flag")
    public Boolean xpFlag;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            parcel.getClass();
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new LocationRefreshCxAttributes(boolValueOf, string, numValueOf, boolValueOf2, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new LocationRefreshCxAttributes[i2];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LocationRefreshCxAttributes() {
        Boolean bool = Boolean.FALSE;
        this(bool, null, 0, bool, "");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationRefreshCxAttributes)) {
            return false;
        }
        LocationRefreshCxAttributes locationRefreshCxAttributes = (LocationRefreshCxAttributes) obj;
        return Intrinsics.e(this.xpFlag, locationRefreshCxAttributes.xpFlag) && Intrinsics.e(this.testVariant, locationRefreshCxAttributes.testVariant) && Intrinsics.e(this.gpsFetchCount, locationRefreshCxAttributes.gpsFetchCount) && Intrinsics.e(this.gpsFetchSuccess, locationRefreshCxAttributes.gpsFetchSuccess) && Intrinsics.e(this.accepted, locationRefreshCxAttributes.accepted);
    }

    public final int hashCode() {
        Boolean bool = this.xpFlag;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.testVariant;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.gpsFetchCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.gpsFetchSuccess;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.accepted;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.xpFlag;
        String str = this.testVariant;
        Integer num = this.gpsFetchCount;
        Boolean bool2 = this.gpsFetchSuccess;
        String str2 = this.accepted;
        StringBuilder sb = new StringBuilder("LocationRefreshCxAttributes(xpFlag=");
        sb.append(bool);
        sb.append(", testVariant=");
        sb.append(str);
        sb.append(", gpsFetchCount=");
        sb.append(num);
        sb.append(", gpsFetchSuccess=");
        sb.append(bool2);
        sb.append(", accepted=");
        return l.v(sb, str2, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Boolean bool = this.xpFlag;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        parcel.writeString(this.testVariant);
        Integer num = this.gpsFetchCount;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        Boolean bool2 = this.gpsFetchSuccess;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool2);
        }
        parcel.writeString(this.accepted);
    }

    public LocationRefreshCxAttributes(Boolean bool, String str, Integer num, Boolean bool2, String str2) {
        this.xpFlag = bool;
        this.testVariant = str;
        this.gpsFetchCount = num;
        this.gpsFetchSuccess = bool2;
        this.accepted = str2;
    }
}
