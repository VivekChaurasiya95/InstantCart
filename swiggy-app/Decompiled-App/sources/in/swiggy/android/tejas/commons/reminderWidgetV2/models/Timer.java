package in.swiggy.android.tejas.commons.reminderWidgetV2.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0010¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/Timer;", "Landroid/os/Parcelable;", "", "isTimerEnabled", "Ljava/lang/Boolean;", "g", "()Ljava/lang/Boolean;", "", "expiresInSeconds", "J", "b", "()J", "", "color", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "prefixText", "f", "backgroundColor", "getBackgroundColor", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "font", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "c", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "icon", "e", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Timer implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Timer> CREATOR = new a();
    private final String backgroundColor;
    private final String color;
    private final long expiresInSeconds;
    private final LabelFont font;
    private final String icon;
    private final Boolean isTimerEnabled;
    private final String prefixText;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            parcel.getClass();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new Timer(boolValueOf, parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? LabelFont.valueOf(parcel.readString()) : null, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Timer[i2];
        }
    }

    public Timer(Boolean bool, long j2, String str, String str2, String str3, LabelFont labelFont, String str4) {
        this.isTimerEnabled = bool;
        this.expiresInSeconds = j2;
        this.color = str;
        this.prefixText = str2;
        this.backgroundColor = str3;
        this.font = labelFont;
        this.icon = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getExpiresInSeconds() {
        return this.expiresInSeconds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LabelFont getFont() {
        return this.font;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timer)) {
            return false;
        }
        Timer timer = (Timer) obj;
        return Intrinsics.e(this.isTimerEnabled, timer.isTimerEnabled) && this.expiresInSeconds == timer.expiresInSeconds && Intrinsics.e(this.color, timer.color) && Intrinsics.e(this.prefixText, timer.prefixText) && Intrinsics.e(this.backgroundColor, timer.backgroundColor) && this.font == timer.font && Intrinsics.e(this.icon, timer.icon);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPrefixText() {
        return this.prefixText;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getIsTimerEnabled() {
        return this.isTimerEnabled;
    }

    public final int hashCode() {
        Boolean bool = this.isTimerEnabled;
        int iC = l.c((bool == null ? 0 : bool.hashCode()) * 31, 31, this.expiresInSeconds);
        String str = this.color;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.prefixText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LabelFont labelFont = this.font;
        int iHashCode4 = (iHashCode3 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        String str4 = this.icon;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.isTimerEnabled;
        long j2 = this.expiresInSeconds;
        String str = this.color;
        String str2 = this.prefixText;
        String str3 = this.backgroundColor;
        LabelFont labelFont = this.font;
        String str4 = this.icon;
        StringBuilder sb = new StringBuilder("Timer(isTimerEnabled=");
        sb.append(bool);
        sb.append(", expiresInSeconds=");
        sb.append(j2);
        androidx.compose.ui.unit.a.z(sb, ", color=", str, ", prefixText=", str2);
        sb.append(", backgroundColor=");
        sb.append(str3);
        sb.append(", font=");
        sb.append(labelFont);
        return w.p(sb, ", icon=", str4, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Boolean bool = this.isTimerEnabled;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        parcel.writeLong(this.expiresInSeconds);
        parcel.writeString(this.color);
        parcel.writeString(this.prefixText);
        parcel.writeString(this.backgroundColor);
        LabelFont labelFont = this.font;
        if (labelFont == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(labelFont.name());
        }
        parcel.writeString(this.icon);
    }
}
