package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.feature.order.model.network.DashLocation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR$\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000f¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/Destination;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;", FirebaseAnalytics.Param.LOCATION, "Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;", "c", "()Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;", "setLocation", "(Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;)V", "", "annotation", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setAnnotation", "(Ljava/lang/String;)V", "name", "getName", "setName", "addressLine", "a", "setAddressLine", "tag", "e", "setTag", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Destination implements Parcelable {

    @NotNull
    public static final String CUSTOMER_HOME = "home";

    @NotNull
    public static final String CUSTOMER_WORK = "work";

    @NotNull
    public static final String TYPE_CUSTOMER = "customer";

    @NotNull
    public static final String TYPE_STORE = "store";

    @SerializedName("address_line")
    private String addressLine;

    @SerializedName("annotation")
    private String annotation;

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    private DashLocation location;

    @SerializedName("name")
    private String name;

    @SerializedName("tag")
    private String tag;

    @NotNull
    public static final Parcelable.Creator<Destination> CREATOR = new b();

    public static final class b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Destination(parcel.readInt() == 0 ? null : DashLocation.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Destination[i2];
        }
    }

    public Destination(DashLocation dashLocation, String str, String str2, String str3, String str4) {
        this.location = dashLocation;
        this.annotation = str;
        this.name = str2;
        this.addressLine = str3;
        this.tag = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAddressLine() {
        return this.addressLine;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAnnotation() {
        return this.annotation;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DashLocation getLocation() {
        return this.location;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Destination)) {
            return false;
        }
        Destination destination = (Destination) obj;
        return Intrinsics.e(this.location, destination.location) && Intrinsics.e(this.annotation, destination.annotation) && Intrinsics.e(this.name, destination.name) && Intrinsics.e(this.addressLine, destination.addressLine) && Intrinsics.e(this.tag, destination.tag);
    }

    public final int hashCode() {
        DashLocation dashLocation = this.location;
        int iHashCode = (dashLocation == null ? 0 : dashLocation.hashCode()) * 31;
        String str = this.annotation;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addressLine;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tag;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        DashLocation dashLocation = this.location;
        String str = this.annotation;
        String str2 = this.name;
        String str3 = this.addressLine;
        String str4 = this.tag;
        StringBuilder sb = new StringBuilder("Destination(location=");
        sb.append(dashLocation);
        sb.append(", annotation=");
        sb.append(str);
        sb.append(", name=");
        androidx.compose.ui.unit.a.z(sb, str2, ", addressLine=", str3, ", tag=");
        return l.v(sb, str4, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        DashLocation dashLocation = this.location;
        if (dashLocation == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            dashLocation.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.annotation);
        parcel.writeString(this.name);
        parcel.writeString(this.addressLine);
        parcel.writeString(this.tag);
    }

    public Destination() {
        this(null, null, null, null, null);
    }
}
