package in.swiggy.android.tejas.oldapi.models.tracknew;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/CssProperties;", "Landroid/os/Parcelable;", "", "buttonBackgroundColor", "Ljava/lang/String;", "getButtonBackgroundColor", "()Ljava/lang/String;", "buttonBorderColor", "getButtonBorderColor", "buttonColor", "getButtonColor", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CssProperties implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CssProperties> CREATOR = new a();

    @SerializedName("button_background_color")
    @NotNull
    private final String buttonBackgroundColor;

    @SerializedName("button_border_color")
    @NotNull
    private final String buttonBorderColor;

    @SerializedName("button_color")
    @NotNull
    private final String buttonColor;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CssProperties(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new CssProperties[i2];
        }
    }

    public CssProperties(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.buttonBackgroundColor = str;
        this.buttonBorderColor = str2;
        this.buttonColor = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CssProperties)) {
            return false;
        }
        CssProperties cssProperties = (CssProperties) obj;
        return Intrinsics.e(this.buttonBackgroundColor, cssProperties.buttonBackgroundColor) && Intrinsics.e(this.buttonBorderColor, cssProperties.buttonBorderColor) && Intrinsics.e(this.buttonColor, cssProperties.buttonColor);
    }

    public final int hashCode() {
        return this.buttonColor.hashCode() + w.b(this.buttonBackgroundColor.hashCode() * 31, 31, this.buttonBorderColor);
    }

    public final String toString() {
        String str = this.buttonBackgroundColor;
        String str2 = this.buttonBorderColor;
        return androidx.camera.camera2.internal.l.v(w.w("CssProperties(buttonBackgroundColor=", str, ", buttonBorderColor=", str2, ", buttonColor="), this.buttonColor, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.buttonBackgroundColor);
        parcel.writeString(this.buttonBorderColor);
        parcel.writeString(this.buttonColor);
    }
}
