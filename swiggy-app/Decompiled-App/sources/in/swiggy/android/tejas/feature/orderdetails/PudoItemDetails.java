package in.swiggy.android.tejas.feature.orderdetails;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/orderdetails/PudoItemDetails;", "Landroid/os/Parcelable;", "", "type", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "detail", "a", "value", "getValue", "", "images", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "itemViewDetails", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "getItemViewDetails", "()Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PudoItemDetails implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PudoItemDetails> CREATOR = new a();
    private final String detail;

    @NotNull
    private final List<String> images;
    private final PaymentDetailUnit itemViewDetails;
    private final String type;
    private final String value;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PudoItemDetails(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readInt() == 0 ? null : PaymentDetailUnit.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new PudoItemDetails[i2];
        }
    }

    public PudoItemDetails(String str, String str2, String str3, List list, PaymentDetailUnit paymentDetailUnit) {
        list.getClass();
        this.type = str;
        this.detail = str2;
        this.value = str3;
        this.images = list;
        this.itemViewDetails = paymentDetailUnit;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getImages() {
        return this.images;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PudoItemDetails)) {
            return false;
        }
        PudoItemDetails pudoItemDetails = (PudoItemDetails) obj;
        return Intrinsics.e(this.type, pudoItemDetails.type) && Intrinsics.e(this.detail, pudoItemDetails.detail) && Intrinsics.e(this.value, pudoItemDetails.value) && Intrinsics.e(this.images, pudoItemDetails.images) && Intrinsics.e(this.itemViewDetails, pudoItemDetails.itemViewDetails);
    }

    public final int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.detail;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.value;
        int iD = l.d((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.images);
        PaymentDetailUnit paymentDetailUnit = this.itemViewDetails;
        return iD + (paymentDetailUnit != null ? paymentDetailUnit.hashCode() : 0);
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.detail;
        String str3 = this.value;
        List<String> list = this.images;
        PaymentDetailUnit paymentDetailUnit = this.itemViewDetails;
        StringBuilder sbW = w.w("PudoItemDetails(type=", str, ", detail=", str2, ", value=");
        androidx.activity.a.A(sbW, str3, ", images=", list, ", itemViewDetails=");
        sbW.append(paymentDetailUnit);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.type);
        parcel.writeString(this.detail);
        parcel.writeString(this.value);
        parcel.writeStringList(this.images);
        PaymentDetailUnit paymentDetailUnit = this.itemViewDetails;
        if (paymentDetailUnit == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            paymentDetailUnit.writeToParcel(parcel, i2);
        }
    }
}
