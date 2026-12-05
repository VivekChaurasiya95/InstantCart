package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/PaymentViewData;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", "b", "()Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", "setTitle", "(Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;)V", "subtitle", "a", "setSubtitle", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PaymentViewData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PaymentViewData> CREATOR = new a();

    @SerializedName("subtitle")
    private TextSpan subtitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    private TextSpan title;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PaymentViewData(parcel.readInt() == 0 ? null : TextSpan.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? TextSpan.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new PaymentViewData[i2];
        }
    }

    public PaymentViewData(TextSpan textSpan, TextSpan textSpan2) {
        this.title = textSpan;
        this.subtitle = textSpan2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextSpan getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextSpan getTitle() {
        return this.title;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentViewData)) {
            return false;
        }
        PaymentViewData paymentViewData = (PaymentViewData) obj;
        return Intrinsics.e(this.title, paymentViewData.title) && Intrinsics.e(this.subtitle, paymentViewData.subtitle);
    }

    public final int hashCode() {
        TextSpan textSpan = this.title;
        int iHashCode = (textSpan == null ? 0 : textSpan.hashCode()) * 31;
        TextSpan textSpan2 = this.subtitle;
        return iHashCode + (textSpan2 != null ? textSpan2.hashCode() : 0);
    }

    public final String toString() {
        return "PaymentViewData(title=" + this.title + ", subtitle=" + this.subtitle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        TextSpan textSpan = this.title;
        if (textSpan == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            textSpan.writeToParcel(parcel, i2);
        }
        TextSpan textSpan2 = this.subtitle;
        if (textSpan2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            textSpan2.writeToParcel(parcel, i2);
        }
    }

    public PaymentViewData() {
        this(null, null);
    }
}
