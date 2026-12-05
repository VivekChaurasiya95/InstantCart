package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.internal.k;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.feature.order.model.network.DashLocation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001#R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/DashTimelineAddress;", "Landroid/os/Parcelable;", "", "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "primaryContact", "getPrimaryContact", "setPrimaryContact", "landmark", "getLandmark", "setLandmark", "flatNo", "getFlatNo", "setFlatNo", "addressLine", "getAddressLine", "setAddressLine", "", "isVerfied", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setVerfied", "(Ljava/lang/Boolean;)V", "Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;", FirebaseAnalytics.Param.LOCATION, "Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;", "getLocation", "()Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;", "setLocation", "(Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;)V", "CREATOR", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DashTimelineAddress implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("addressLine")
    private String addressLine;

    @SerializedName("flatNo")
    private String flatNo;

    @SerializedName("isVerfied")
    private Boolean isVerfied;

    @SerializedName("landmark")
    private String landmark;

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    private DashLocation location;

    @SerializedName("name")
    private String name;

    @SerializedName("primaryContact")
    private String primaryContact;

    public DashTimelineAddress(Parcel parcel) {
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        Object value = parcel.readValue(Boolean.TYPE.getClassLoader());
        Boolean bool = value instanceof Boolean ? (Boolean) value : null;
        DashLocation dashLocation = (DashLocation) parcel.readParcelable(LatLng.class.getClassLoader());
        this.name = string;
        this.primaryContact = string2;
        this.landmark = string3;
        this.flatNo = string4;
        this.addressLine = string5;
        this.isVerfied = bool;
        this.location = dashLocation;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DashTimelineAddress)) {
            return false;
        }
        DashTimelineAddress dashTimelineAddress = (DashTimelineAddress) obj;
        return Intrinsics.e(this.name, dashTimelineAddress.name) && Intrinsics.e(this.primaryContact, dashTimelineAddress.primaryContact) && Intrinsics.e(this.landmark, dashTimelineAddress.landmark) && Intrinsics.e(this.flatNo, dashTimelineAddress.flatNo) && Intrinsics.e(this.addressLine, dashTimelineAddress.addressLine) && Intrinsics.e(this.isVerfied, dashTimelineAddress.isVerfied) && Intrinsics.e(this.location, dashTimelineAddress.location);
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.primaryContact;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.landmark;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.flatNo;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.addressLine;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isVerfied;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        DashLocation dashLocation = this.location;
        return iHashCode6 + (dashLocation != null ? dashLocation.hashCode() : 0);
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.primaryContact;
        String str3 = this.landmark;
        String str4 = this.flatNo;
        String str5 = this.addressLine;
        Boolean bool = this.isVerfied;
        DashLocation dashLocation = this.location;
        StringBuilder sbW = w.w("DashTimelineAddress(name=", str, ", primaryContact=", str2, ", landmark=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", flatNo=", str4, ", addressLine=");
        k.B(sbW, str5, ", isVerfied=", bool, ", location=");
        sbW.append(dashLocation);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.name);
        parcel.writeString(this.primaryContact);
        parcel.writeString(this.landmark);
        parcel.writeString(this.flatNo);
        parcel.writeString(this.addressLine);
        parcel.writeValue(this.isVerfied);
        parcel.writeParcelable(this.location, i2);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.timeline.model.DashTimelineAddress$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DashTimelineAddress(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashTimelineAddress[i2];
        }

        private Companion() {
        }
    }
}
