package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", "Landroid/os/Parcelable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "type", "getType", "setType", "color", "b", "setColor", "bgColor", "getBgColor", "setBgColor", "", "bold", "Ljava/lang/Boolean;", "a", "()Ljava/lang/Boolean;", "setBold", "(Ljava/lang/Boolean;)V", "striked", "Z", "c", "()Z", "setStriked", "(Z)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextSpan implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TextSpan> CREATOR = new a();

    @SerializedName("bgColor")
    private String bgColor;

    @SerializedName("bold")
    private Boolean bold;

    @SerializedName("hexColor")
    private String color;

    @SerializedName("striked")
    private boolean striked;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private String text;

    @SerializedName("type")
    private String type;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new TextSpan(string, string2, string3, string4, boolValueOf, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new TextSpan[i2];
        }
    }

    public /* synthetic */ TextSpan(int i2) {
        this((i2 & 1) != 0 ? null : " | ", null, null, null, (i2 & 16) != 0 ? Boolean.FALSE : Boolean.TRUE, false);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getBold() {
        return this.bold;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getStriked() {
        return this.striked;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextSpan)) {
            return false;
        }
        TextSpan textSpan = (TextSpan) obj;
        return Intrinsics.e(this.text, textSpan.text) && Intrinsics.e(this.type, textSpan.type) && Intrinsics.e(this.color, textSpan.color) && Intrinsics.e(this.bgColor, textSpan.bgColor) && Intrinsics.e(this.bold, textSpan.bold) && this.striked == textSpan.striked;
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.color;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bgColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.bold;
        return Boolean.hashCode(this.striked) + ((iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.type;
        String str3 = this.color;
        String str4 = this.bgColor;
        Boolean bool = this.bold;
        boolean z = this.striked;
        StringBuilder sbW = w.w("TextSpan(text=", str, ", type=", str2, ", color=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", bgColor=", str4, ", bold=");
        sbW.append(bool);
        sbW.append(", striked=");
        sbW.append(z);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.text);
        parcel.writeString(this.type);
        parcel.writeString(this.color);
        parcel.writeString(this.bgColor);
        Boolean bool = this.bold;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        parcel.writeInt(this.striked ? 1 : 0);
    }

    public TextSpan(String str, String str2, String str3, String str4, Boolean bool, boolean z) {
        this.text = str;
        this.type = str2;
        this.color = str3;
        this.bgColor = str4;
        this.bold = bool;
        this.striked = z;
    }

    public TextSpan() {
        this(63);
    }
}
