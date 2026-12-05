package in.swiggy.android.tejas.feature.order.model.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/MetaDeliveryDetail;", "Landroid/os/Parcelable;", "", "deliveryType", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "slotId", "getSlotId", "startTime", "getStartTime", "endTime", "getEndTime", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MetaDeliveryDetail implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MetaDeliveryDetail> CREATOR = new a();

    @SerializedName("deliveryType")
    private final String deliveryType;

    @SerializedName("endTime")
    private final String endTime;

    @SerializedName("slotId")
    private final String slotId;

    @SerializedName("startTime")
    private final String startTime;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new MetaDeliveryDetail(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new MetaDeliveryDetail[i2];
        }
    }

    public MetaDeliveryDetail(String str, String str2, String str3, String str4) {
        this.deliveryType = str;
        this.slotId = str2;
        this.startTime = str3;
        this.endTime = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDeliveryType() {
        return this.deliveryType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetaDeliveryDetail)) {
            return false;
        }
        MetaDeliveryDetail metaDeliveryDetail = (MetaDeliveryDetail) obj;
        return Intrinsics.e(this.deliveryType, metaDeliveryDetail.deliveryType) && Intrinsics.e(this.slotId, metaDeliveryDetail.slotId) && Intrinsics.e(this.startTime, metaDeliveryDetail.startTime) && Intrinsics.e(this.endTime, metaDeliveryDetail.endTime);
    }

    public final int hashCode() {
        String str = this.deliveryType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.slotId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.startTime;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.endTime;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.deliveryType;
        String str2 = this.slotId;
        return androidx.camera.camera2.internal.l.w(w.w("MetaDeliveryDetail(deliveryType=", str, ", slotId=", str2, ", startTime="), this.startTime, ", endTime=", this.endTime, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.deliveryType);
        parcel.writeString(this.slotId);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
    }

    public MetaDeliveryDetail() {
        this(null, null, null, null);
    }
}
