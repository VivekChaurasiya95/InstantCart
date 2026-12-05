package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/ThankYouMessage;", "Landroid/os/Parcelable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "imageId", "getImageId", "backgroundcolor", "getBackgroundcolor", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ThankYouMessage implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ThankYouMessage> CREATOR = new a();

    @SerializedName("backgroundcolor")
    @NotNull
    private final String backgroundcolor;

    @SerializedName("imageId")
    @NotNull
    private final String imageId;

    @SerializedName("message")
    @NotNull
    private final String message;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ThankYouMessage(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new ThankYouMessage[i2];
        }
    }

    public ThankYouMessage(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.title = str;
        this.message = str2;
        this.imageId = str3;
        this.backgroundcolor = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThankYouMessage)) {
            return false;
        }
        ThankYouMessage thankYouMessage = (ThankYouMessage) obj;
        return Intrinsics.e(this.title, thankYouMessage.title) && Intrinsics.e(this.message, thankYouMessage.message) && Intrinsics.e(this.imageId, thankYouMessage.imageId) && Intrinsics.e(this.backgroundcolor, thankYouMessage.backgroundcolor);
    }

    public final int hashCode() {
        return this.backgroundcolor.hashCode() + w.b(w.b(this.title.hashCode() * 31, 31, this.message), 31, this.imageId);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.message;
        return androidx.camera.camera2.internal.l.w(w.w("ThankYouMessage(title=", str, ", message=", str2, ", imageId="), this.imageId, ", backgroundcolor=", this.backgroundcolor, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.title);
        parcel.writeString(this.message);
        parcel.writeString(this.imageId);
        parcel.writeString(this.backgroundcolor);
    }
}
