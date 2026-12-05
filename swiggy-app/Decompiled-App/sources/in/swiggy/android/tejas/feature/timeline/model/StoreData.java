package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/StoreData;", "Landroid/os/Parcelable;", "", "id", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "name", "getName", "setName", "Lin/swiggy/android/tejas/feature/timeline/model/DashAddress;", "address", "Lin/swiggy/android/tejas/feature/timeline/model/DashAddress;", "getAddress", "()Lin/swiggy/android/tejas/feature/timeline/model/DashAddress;", "setAddress", "(Lin/swiggy/android/tejas/feature/timeline/model/DashAddress;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class StoreData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<StoreData> CREATOR = new a();

    @SerializedName("address")
    private DashAddress address;

    @SerializedName("id")
    private String id;

    @SerializedName("name")
    private String name;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new StoreData(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : DashAddress.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new StoreData[i2];
        }
    }

    public StoreData(String str, String str2, DashAddress dashAddress) {
        this.id = str;
        this.name = str2;
        this.address = dashAddress;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreData)) {
            return false;
        }
        StoreData storeData = (StoreData) obj;
        return Intrinsics.e(this.id, storeData.id) && Intrinsics.e(this.name, storeData.name) && Intrinsics.e(this.address, storeData.address);
    }

    public final int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        DashAddress dashAddress = this.address;
        return iHashCode2 + (dashAddress != null ? dashAddress.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.name;
        DashAddress dashAddress = this.address;
        StringBuilder sbW = w.w("StoreData(id=", str, ", name=", str2, ", address=");
        sbW.append(dashAddress);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        DashAddress dashAddress = this.address;
        if (dashAddress == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            dashAddress.writeToParcel(parcel, i2);
        }
    }

    public StoreData() {
        this(null, null, null);
    }
}
