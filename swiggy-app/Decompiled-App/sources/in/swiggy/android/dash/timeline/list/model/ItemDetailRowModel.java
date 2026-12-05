package in.swiggy.android.dash.timeline.list.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.e;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/dash/timeline/list/model/ItemDetailRowModel;", "Landroid/os/Parcelable;", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ItemDetailRowModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ItemDetailRowModel> CREATOR = new e(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40974a;
    public final Double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PaymentDetailUnit f40976d;

    public ItemDetailRowModel(String str, Double d2, String str2, PaymentDetailUnit paymentDetailUnit) {
        str.getClass();
        this.f40974a = str;
        this.b = d2;
        this.f40975c = str2;
        this.f40976d = paymentDetailUnit;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemDetailRowModel)) {
            return false;
        }
        ItemDetailRowModel itemDetailRowModel = (ItemDetailRowModel) obj;
        return Intrinsics.e(this.f40974a, itemDetailRowModel.f40974a) && Intrinsics.e(this.b, itemDetailRowModel.b) && Intrinsics.e(this.f40975c, itemDetailRowModel.f40975c) && Intrinsics.e(this.f40976d, itemDetailRowModel.f40976d);
    }

    public final int hashCode() {
        int iHashCode = this.f40974a.hashCode() * 31;
        Double d2 = this.b;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str = this.f40975c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        PaymentDetailUnit paymentDetailUnit = this.f40976d;
        return iHashCode3 + (paymentDetailUnit != null ? paymentDetailUnit.hashCode() : 0);
    }

    public final String toString() {
        return "ItemDetailRowModel(itemName=" + this.f40974a + ", itemPrice=" + this.b + ", itemState=" + this.f40975c + ", viewDetails=" + this.f40976d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f40974a);
        Double d2 = this.b;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d2);
        }
        parcel.writeString(this.f40975c);
        parcel.writeParcelable(this.f40976d, i2);
    }
}
