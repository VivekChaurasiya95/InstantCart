package in.swiggy.android.tejas.feature.genericImage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/feature/genericImage/GenericImageDialogInfoData;", "Landroid/os/Parcelable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "icon", "getIcon", "setIcon", "", "animate", "Z", "getAnimate", "()Z", "setAnimate", "(Z)V", "", "yPosition", "Ljava/lang/Integer;", "getYPosition", "()Ljava/lang/Integer;", "setYPosition", "(Ljava/lang/Integer;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GenericImageDialogInfoData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<GenericImageDialogInfoData> CREATOR = new a();

    @SerializedName("animate")
    private boolean animate;

    @SerializedName("icon")
    private String icon;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private String text;

    @SerializedName("pivotPosition")
    private Integer yPosition;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new GenericImageDialogInfoData(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new GenericImageDialogInfoData[i2];
        }
    }

    public GenericImageDialogInfoData(String str, String str2, boolean z, Integer num) {
        this.text = str;
        this.icon = str2;
        this.animate = z;
        this.yPosition = num;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericImageDialogInfoData)) {
            return false;
        }
        GenericImageDialogInfoData genericImageDialogInfoData = (GenericImageDialogInfoData) obj;
        return Intrinsics.e(this.text, genericImageDialogInfoData.text) && Intrinsics.e(this.icon, genericImageDialogInfoData.icon) && this.animate == genericImageDialogInfoData.animate && Intrinsics.e(this.yPosition, genericImageDialogInfoData.yPosition);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.icon;
        int iC = w.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.animate);
        Integer num = this.yPosition;
        return iC + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.icon;
        boolean z = this.animate;
        Integer num = this.yPosition;
        StringBuilder sbW = w.w("GenericImageDialogInfoData(text=", str, ", icon=", str2, ", animate=");
        sbW.append(z);
        sbW.append(", yPosition=");
        sbW.append(num);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.text);
        parcel.writeString(this.icon);
        parcel.writeInt(this.animate ? 1 : 0);
        Integer num = this.yPosition;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
    }
}
