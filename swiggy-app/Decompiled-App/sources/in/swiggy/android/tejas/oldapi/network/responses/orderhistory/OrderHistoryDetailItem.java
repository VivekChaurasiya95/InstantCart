package in.swiggy.android.tejas.oldapi.network.responses.orderhistory;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/OrderHistoryDetailItem;", "Landroid/os/Parcelable;", "", "line1Text", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setLine1Text", "(Ljava/lang/String;)V", "line2Text", "getLine2Text", "setLine2Text", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OrderHistoryDetailItem implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrderHistoryDetailItem> CREATOR = new a();

    @SerializedName("line1")
    private String line1Text;

    @SerializedName("line2")
    private String line2Text;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OrderHistoryDetailItem(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new OrderHistoryDetailItem[i2];
        }
    }

    public OrderHistoryDetailItem(String str, String str2) {
        this.line1Text = str;
        this.line2Text = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLine1Text() {
        return this.line1Text;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderHistoryDetailItem)) {
            return false;
        }
        OrderHistoryDetailItem orderHistoryDetailItem = (OrderHistoryDetailItem) obj;
        return Intrinsics.e(this.line1Text, orderHistoryDetailItem.line1Text) && Intrinsics.e(this.line2Text, orderHistoryDetailItem.line2Text);
    }

    public final int hashCode() {
        String str = this.line1Text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.line2Text;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("OrderHistoryDetailItem(line1Text=", this.line1Text, ", line2Text=", this.line2Text, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.line1Text);
        parcel.writeString(this.line2Text);
    }

    public OrderHistoryDetailItem() {
        this(null, null);
    }
}
