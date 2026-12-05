package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/TipWarnMessage;", "Landroid/os/Parcelable;", "", "minTipHeadMessage", "Ljava/lang/String;", "getMinTipHeadMessage", "()Ljava/lang/String;", "maxTipHeadMessage", "getMaxTipHeadMessage", "minTipDescription", "getMinTipDescription", "maxTipDescription", "getMaxTipDescription", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TipWarnMessage implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TipWarnMessage> CREATOR = new a();

    @SerializedName("maxTipDescription")
    @NotNull
    private final String maxTipDescription;

    @SerializedName("maxTipHeadMessage")
    @NotNull
    private final String maxTipHeadMessage;

    @SerializedName("minTipDescription")
    @NotNull
    private final String minTipDescription;

    @SerializedName("minTipHeadMessage")
    @NotNull
    private final String minTipHeadMessage;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TipWarnMessage(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new TipWarnMessage[i2];
        }
    }

    public TipWarnMessage(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.minTipHeadMessage = str;
        this.maxTipHeadMessage = str2;
        this.minTipDescription = str3;
        this.maxTipDescription = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TipWarnMessage)) {
            return false;
        }
        TipWarnMessage tipWarnMessage = (TipWarnMessage) obj;
        return Intrinsics.e(this.minTipHeadMessage, tipWarnMessage.minTipHeadMessage) && Intrinsics.e(this.maxTipHeadMessage, tipWarnMessage.maxTipHeadMessage) && Intrinsics.e(this.minTipDescription, tipWarnMessage.minTipDescription) && Intrinsics.e(this.maxTipDescription, tipWarnMessage.maxTipDescription);
    }

    public final int hashCode() {
        return this.maxTipDescription.hashCode() + w.b(w.b(this.minTipHeadMessage.hashCode() * 31, 31, this.maxTipHeadMessage), 31, this.minTipDescription);
    }

    public final String toString() {
        String str = this.minTipHeadMessage;
        String str2 = this.maxTipHeadMessage;
        return androidx.camera.camera2.internal.l.w(w.w("TipWarnMessage(minTipHeadMessage=", str, ", maxTipHeadMessage=", str2, ", minTipDescription="), this.minTipDescription, ", maxTipDescription=", this.maxTipDescription, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.minTipHeadMessage);
        parcel.writeString(this.maxTipHeadMessage);
        parcel.writeString(this.minTipDescription);
        parcel.writeString(this.maxTipDescription);
    }
}
