package in.swiggy.android.swiggylynx.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import com.google.android.material.internal.f;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/swiggylynx/model/DeliveryRatingClickEventNavArgs;", "Landroid/os/Parcelable;", "ratingSource", "", "pnTitle", "orderId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRatingSource", "()Ljava/lang/String;", "getPnTitle", "getOrderId", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DeliveryRatingClickEventNavArgs implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DeliveryRatingClickEventNavArgs> CREATOR = new f(25);
    private final String orderId;
    private final String pnTitle;
    private final String ratingSource;

    public /* synthetic */ DeliveryRatingClickEventNavArgs(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ DeliveryRatingClickEventNavArgs copy$default(DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deliveryRatingClickEventNavArgs.ratingSource;
        }
        if ((i2 & 2) != 0) {
            str2 = deliveryRatingClickEventNavArgs.pnTitle;
        }
        if ((i2 & 4) != 0) {
            str3 = deliveryRatingClickEventNavArgs.orderId;
        }
        return deliveryRatingClickEventNavArgs.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRatingSource() {
        return this.ratingSource;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPnTitle() {
        return this.pnTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final DeliveryRatingClickEventNavArgs copy(String ratingSource, String pnTitle, String orderId) {
        return new DeliveryRatingClickEventNavArgs(ratingSource, pnTitle, orderId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryRatingClickEventNavArgs)) {
            return false;
        }
        DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs = (DeliveryRatingClickEventNavArgs) other;
        return Intrinsics.e(this.ratingSource, deliveryRatingClickEventNavArgs.ratingSource) && Intrinsics.e(this.pnTitle, deliveryRatingClickEventNavArgs.pnTitle) && Intrinsics.e(this.orderId, deliveryRatingClickEventNavArgs.orderId);
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPnTitle() {
        return this.pnTitle;
    }

    public final String getRatingSource() {
        return this.ratingSource;
    }

    public int hashCode() {
        String str = this.ratingSource;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pnTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.orderId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.ratingSource;
        String str2 = this.pnTitle;
        return l.v(w.w("DeliveryRatingClickEventNavArgs(ratingSource=", str, ", pnTitle=", str2, ", orderId="), this.orderId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.ratingSource);
        dest.writeString(this.pnTitle);
        dest.writeString(this.orderId);
    }

    public DeliveryRatingClickEventNavArgs(String str, String str2, String str3) {
        this.ratingSource = str;
        this.pnTitle = str2;
        this.orderId = str3;
    }

    public DeliveryRatingClickEventNavArgs() {
        this(null, null, null, 7, null);
    }
}
