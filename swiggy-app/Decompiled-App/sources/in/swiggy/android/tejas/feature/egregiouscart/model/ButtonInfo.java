package in.swiggy.android.tejas.feature.egregiouscart.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/egregiouscart/model/ButtonInfo;", "Landroid/os/Parcelable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/feature/egregiouscart/model/ButtonCtaType;", "ctaType", "Lin/swiggy/android/tejas/feature/egregiouscart/model/ButtonCtaType;", "b", "()Lin/swiggy/android/tejas/feature/egregiouscart/model/ButtonCtaType;", "Lin/swiggy/android/tejas/feature/egregiouscart/model/ButtonType;", "buttonType", "Lin/swiggy/android/tejas/feature/egregiouscart/model/ButtonType;", "a", "()Lin/swiggy/android/tejas/feature/egregiouscart/model/ButtonType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ButtonInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ButtonInfo> CREATOR = new a();
    private final ButtonType buttonType;
    private final ButtonCtaType ctaType;
    private final String text;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ButtonInfo(parcel.readString(), parcel.readInt() == 0 ? null : ButtonCtaType.valueOf(parcel.readString()), parcel.readInt() != 0 ? ButtonType.valueOf(parcel.readString()) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new ButtonInfo[i2];
        }
    }

    public ButtonInfo(String str, ButtonCtaType buttonCtaType, ButtonType buttonType) {
        this.text = str;
        this.ctaType = buttonCtaType;
        this.buttonType = buttonType;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ButtonType getButtonType() {
        return this.buttonType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ButtonCtaType getCtaType() {
        return this.ctaType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonInfo)) {
            return false;
        }
        ButtonInfo buttonInfo = (ButtonInfo) obj;
        return Intrinsics.e(this.text, buttonInfo.text) && this.ctaType == buttonInfo.ctaType && this.buttonType == buttonInfo.buttonType;
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ButtonCtaType buttonCtaType = this.ctaType;
        int iHashCode2 = (iHashCode + (buttonCtaType == null ? 0 : buttonCtaType.hashCode())) * 31;
        ButtonType buttonType = this.buttonType;
        return iHashCode2 + (buttonType != null ? buttonType.hashCode() : 0);
    }

    public final String toString() {
        return "ButtonInfo(text=" + this.text + ", ctaType=" + this.ctaType + ", buttonType=" + this.buttonType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.text);
        ButtonCtaType buttonCtaType = this.ctaType;
        if (buttonCtaType == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(buttonCtaType.name());
        }
        ButtonType buttonType = this.buttonType;
        if (buttonType == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(buttonType.name());
        }
    }

    public ButtonInfo() {
        this(null, null, null);
    }
}
