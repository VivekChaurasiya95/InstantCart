package in.swiggy.android.tejas.feature.order.model.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.dagger.j4;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/DashDiscount;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/order/model/network/DashDiscountType;", "type", "Lin/swiggy/android/tejas/feature/order/model/network/DashDiscountType;", "b", "()Lin/swiggy/android/tejas/feature/order/model/network/DashDiscountType;", "setType", "(Lin/swiggy/android/tejas/feature/order/model/network/DashDiscountType;)V", "", "name", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "getDescription", "setDescription", "", "value", "Ljava/lang/Double;", "c", "()Ljava/lang/Double;", "setValue", "(Ljava/lang/Double;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DashDiscount implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DashDiscount> CREATOR = new a();

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private String description;

    @SerializedName("name")
    private String name;

    @SerializedName("type")
    private DashDiscountType type;

    @SerializedName("value")
    private Double value;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DashDiscount(parcel.readInt() == 0 ? null : DashDiscountType.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashDiscount[i2];
        }
    }

    public DashDiscount(DashDiscountType dashDiscountType, String str, String str2, Double d2) {
        this.type = dashDiscountType;
        this.name = str;
        this.description = str2;
        this.value = d2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DashDiscountType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        DashDiscountType dashDiscountType = this.type;
        if (dashDiscountType == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            dashDiscountType.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.name);
        parcel.writeString(this.description);
        Double d2 = this.value;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d2);
        }
    }

    public DashDiscount() {
        this(null, null, null, null);
    }
}
