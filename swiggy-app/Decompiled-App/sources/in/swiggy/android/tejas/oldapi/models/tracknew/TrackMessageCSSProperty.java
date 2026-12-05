package in.swiggy.android.tejas.oldapi.models.tracknew;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/TrackMessageCSSProperty;", "Landroid/os/Parcelable;", "", "buttonTextColor", "Ljava/lang/String;", "getButtonTextColor", "()Ljava/lang/String;", "setButtonTextColor", "(Ljava/lang/String;)V", "borderColor", "getBorderColor", "setBorderColor", "buttonBgColor", "getButtonBgColor", "setButtonBgColor", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackMessageCSSProperty implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TrackMessageCSSProperty> CREATOR = new a();

    @SerializedName("button_text_border_color")
    private String borderColor;

    @SerializedName("button_text_background_color")
    private String buttonBgColor;

    @SerializedName("button_text_color")
    private String buttonTextColor;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TrackMessageCSSProperty(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new TrackMessageCSSProperty[i2];
        }
    }

    public TrackMessageCSSProperty(String str, String str2, String str3) {
        this.buttonTextColor = str;
        this.borderColor = str2;
        this.buttonBgColor = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.buttonTextColor);
        parcel.writeString(this.borderColor);
        parcel.writeString(this.buttonBgColor);
    }
}
