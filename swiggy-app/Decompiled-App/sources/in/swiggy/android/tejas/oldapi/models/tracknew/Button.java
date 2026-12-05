package in.swiggy.android.tejas.oldapi.models.tracknew;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/Button;", "Landroid/os/Parcelable;", "", "action", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/oldapi/models/tracknew/CssProperties;", "cssProperties", "Lin/swiggy/android/tejas/oldapi/models/tracknew/CssProperties;", "getCssProperties", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/CssProperties;", "", "isEnabled", "Z", "()Z", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "getText", "type", "getType", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Button implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Button> CREATOR = new a();

    @SerializedName("action")
    @NotNull
    private final String action;

    @SerializedName("css_properties")
    @NotNull
    private final CssProperties cssProperties;

    @SerializedName("is_enabled")
    private final boolean isEnabled;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    @NotNull
    private final String text;

    @SerializedName("type")
    @NotNull
    private final String type;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Button(parcel.readString(), CssProperties.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Button[i2];
        }
    }

    public Button(String str, CssProperties cssProperties, boolean z, String str2, String str3) {
        str.getClass();
        cssProperties.getClass();
        str2.getClass();
        str3.getClass();
        this.action = str;
        this.cssProperties = cssProperties;
        this.isEnabled = z;
        this.text = str2;
        this.type = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Button)) {
            return false;
        }
        Button button = (Button) obj;
        return Intrinsics.e(this.action, button.action) && Intrinsics.e(this.cssProperties, button.cssProperties) && this.isEnabled == button.isEnabled && Intrinsics.e(this.text, button.text) && Intrinsics.e(this.type, button.type);
    }

    public final int hashCode() {
        return this.type.hashCode() + w.b(w.c((this.cssProperties.hashCode() + (this.action.hashCode() * 31)) * 31, 31, this.isEnabled), 31, this.text);
    }

    public final String toString() {
        String str = this.action;
        CssProperties cssProperties = this.cssProperties;
        boolean z = this.isEnabled;
        String str2 = this.text;
        String str3 = this.type;
        StringBuilder sb = new StringBuilder("Button(action=");
        sb.append(str);
        sb.append(", cssProperties=");
        sb.append(cssProperties);
        sb.append(", isEnabled=");
        androidx.compose.ui.unit.a.B(sb, z, ", text=", str2, ", type=");
        return androidx.camera.camera2.internal.l.v(sb, str3, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.action);
        this.cssProperties.writeToParcel(parcel, i2);
        parcel.writeInt(this.isEnabled ? 1 : 0);
        parcel.writeString(this.text);
        parcel.writeString(this.type);
    }
}
