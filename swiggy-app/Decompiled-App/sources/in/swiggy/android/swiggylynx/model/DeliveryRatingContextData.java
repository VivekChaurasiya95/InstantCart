package in.swiggy.android.swiggylynx.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.android.material.internal.e;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/swiggylynx/model/DeliveryRatingContextData;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "getSource", "()Ljava/lang/String;", "source", "b", "getTitle", EntityTileTextContainer.TITLE, "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DeliveryRatingContextData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DeliveryRatingContextData> CREATOR = new e(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("source")
    @NotNull
    private final String source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public DeliveryRatingContextData(String str, String str2) {
        str.getClass();
        this.source = str;
        this.title = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeliveryRatingContextData)) {
            return false;
        }
        DeliveryRatingContextData deliveryRatingContextData = (DeliveryRatingContextData) obj;
        return Intrinsics.e(this.source, deliveryRatingContextData.source) && Intrinsics.e(this.title, deliveryRatingContextData.title);
    }

    public final int hashCode() {
        int iHashCode = this.source.hashCode() * 31;
        String str = this.title;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return l.q("DeliveryRatingContextData(source=", this.source, ", title=", this.title, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.source);
        parcel.writeString(this.title);
    }
}
