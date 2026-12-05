package in.swiggy.android.tejas.feature.address.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/address/model/RgPlacesAutoCompleteEventData;", "Landroid/os/Parcelable;", "", "instanceId", "Ljava/lang/String;", "searchString", "formattedAddress", "pinMovedByUser", "formattedAddressSource", "addressUid", "pageSource", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RgPlacesAutoCompleteEventData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RgPlacesAutoCompleteEventData> CREATOR = new a();

    @SerializedName("address-uid")
    public String addressUid;

    @SerializedName("formatted-address")
    public String formattedAddress;

    @SerializedName("formatted-address-source")
    public String formattedAddressSource;

    @SerializedName("instance_id")
    public String instanceId;

    @SerializedName("page-source")
    public String pageSource;

    @SerializedName("pin-moved-by-user")
    public String pinMovedByUser;

    @SerializedName("search-string")
    public String searchString;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new RgPlacesAutoCompleteEventData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new RgPlacesAutoCompleteEventData[i2];
        }
    }

    public RgPlacesAutoCompleteEventData(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.instanceId = str;
        this.searchString = str2;
        this.formattedAddress = str3;
        this.pinMovedByUser = str4;
        this.formattedAddressSource = str5;
        this.addressUid = str6;
        this.pageSource = str7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RgPlacesAutoCompleteEventData)) {
            return false;
        }
        RgPlacesAutoCompleteEventData rgPlacesAutoCompleteEventData = (RgPlacesAutoCompleteEventData) obj;
        return Intrinsics.e(this.instanceId, rgPlacesAutoCompleteEventData.instanceId) && Intrinsics.e(this.searchString, rgPlacesAutoCompleteEventData.searchString) && Intrinsics.e(this.formattedAddress, rgPlacesAutoCompleteEventData.formattedAddress) && Intrinsics.e(this.pinMovedByUser, rgPlacesAutoCompleteEventData.pinMovedByUser) && Intrinsics.e(this.formattedAddressSource, rgPlacesAutoCompleteEventData.formattedAddressSource) && Intrinsics.e(this.addressUid, rgPlacesAutoCompleteEventData.addressUid) && Intrinsics.e(this.pageSource, rgPlacesAutoCompleteEventData.pageSource);
    }

    public final int hashCode() {
        String str = this.instanceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.searchString;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.formattedAddress;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pinMovedByUser;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.formattedAddressSource;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.addressUid;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.pageSource;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        String str = this.instanceId;
        String str2 = this.searchString;
        String str3 = this.formattedAddress;
        String str4 = this.pinMovedByUser;
        String str5 = this.formattedAddressSource;
        String str6 = this.addressUid;
        String str7 = this.pageSource;
        StringBuilder sbW = w.w("RgPlacesAutoCompleteEventData(instanceId=", str, ", searchString=", str2, ", formattedAddress=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", pinMovedByUser=", str4, ", formattedAddressSource=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", addressUid=", str6, ", pageSource=");
        return androidx.camera.camera2.internal.l.v(sbW, str7, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.instanceId);
        parcel.writeString(this.searchString);
        parcel.writeString(this.formattedAddress);
        parcel.writeString(this.pinMovedByUser);
        parcel.writeString(this.formattedAddressSource);
        parcel.writeString(this.addressUid);
        parcel.writeString(this.pageSource);
    }

    public RgPlacesAutoCompleteEventData() {
        this(null, "", "", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, null, null, null);
    }
}
