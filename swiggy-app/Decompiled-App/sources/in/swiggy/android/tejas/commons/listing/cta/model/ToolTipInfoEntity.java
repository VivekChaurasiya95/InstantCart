package in.swiggy.android.tejas.commons.listing.cta.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003J`\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020\nJ\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\nHÖ\u0001J\t\u0010)\u001a\u00020\u0004HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textColor", "bgColor", "textFontName", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "frequency", "", "duration", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTextColor", "getBgColor", "getTextFontName", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "getFrequency", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDuration", "getIcon", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ToolTipInfoEntity implements Parcelable, Serializable {

    @NotNull
    public static final Parcelable.Creator<ToolTipInfoEntity> CREATOR = new Creator();
    private final String bgColor;
    private final Integer duration;
    private final Integer frequency;
    private final String icon;

    @NotNull
    private final String text;
    private final String textColor;
    private final LabelFont textFontName;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<ToolTipInfoEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ToolTipInfoEntity createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ToolTipInfoEntity(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : LabelFont.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ToolTipInfoEntity[] newArray(int i2) {
            return new ToolTipInfoEntity[i2];
        }
    }

    public /* synthetic */ ToolTipInfoEntity(String str, String str2, String str3, LabelFont labelFont, Integer num, Integer num2, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : labelFont, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : num2, (i2 & 64) != 0 ? null : str4);
    }

    public static /* synthetic */ ToolTipInfoEntity copy$default(ToolTipInfoEntity toolTipInfoEntity, String str, String str2, String str3, LabelFont labelFont, Integer num, Integer num2, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = toolTipInfoEntity.text;
        }
        if ((i2 & 2) != 0) {
            str2 = toolTipInfoEntity.textColor;
        }
        if ((i2 & 4) != 0) {
            str3 = toolTipInfoEntity.bgColor;
        }
        if ((i2 & 8) != 0) {
            labelFont = toolTipInfoEntity.textFontName;
        }
        if ((i2 & 16) != 0) {
            num = toolTipInfoEntity.frequency;
        }
        if ((i2 & 32) != 0) {
            num2 = toolTipInfoEntity.duration;
        }
        if ((i2 & 64) != 0) {
            str4 = toolTipInfoEntity.icon;
        }
        Integer num3 = num2;
        String str5 = str4;
        Integer num4 = num;
        String str6 = str3;
        return toolTipInfoEntity.copy(str, str2, str6, labelFont, num4, num3, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBgColor() {
        return this.bgColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LabelFont getTextFontName() {
        return this.textFontName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final ToolTipInfoEntity copy(@NotNull String text, String textColor, String bgColor, LabelFont textFontName, Integer frequency, Integer duration, String icon) {
        text.getClass();
        return new ToolTipInfoEntity(text, textColor, bgColor, textFontName, frequency, duration, icon);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolTipInfoEntity)) {
            return false;
        }
        ToolTipInfoEntity toolTipInfoEntity = (ToolTipInfoEntity) other;
        return Intrinsics.e(this.text, toolTipInfoEntity.text) && Intrinsics.e(this.textColor, toolTipInfoEntity.textColor) && Intrinsics.e(this.bgColor, toolTipInfoEntity.bgColor) && this.textFontName == toolTipInfoEntity.textFontName && Intrinsics.e(this.frequency, toolTipInfoEntity.frequency) && Intrinsics.e(this.duration, toolTipInfoEntity.duration) && Intrinsics.e(this.icon, toolTipInfoEntity.icon);
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final Integer getFrequency() {
        return this.frequency;
    }

    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final LabelFont getTextFontName() {
        return this.textFontName;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.textColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bgColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LabelFont labelFont = this.textFontName;
        int iHashCode4 = (iHashCode3 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        Integer num = this.frequency;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.duration;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.icon;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.text;
        String str2 = this.textColor;
        String str3 = this.bgColor;
        LabelFont labelFont = this.textFontName;
        Integer num = this.frequency;
        Integer num2 = this.duration;
        String str4 = this.icon;
        StringBuilder sbW = w.w("ToolTipInfoEntity(text=", str, ", textColor=", str2, ", bgColor=");
        sbW.append(str3);
        sbW.append(", textFontName=");
        sbW.append(labelFont);
        sbW.append(", frequency=");
        a1.A(sbW, num, ", duration=", num2, ", icon=");
        return l.v(sbW, str4, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.text);
        dest.writeString(this.textColor);
        dest.writeString(this.bgColor);
        LabelFont labelFont = this.textFontName;
        if (labelFont == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(labelFont.name());
        }
        Integer num = this.frequency;
        if (num == null) {
            dest.writeInt(0);
        } else {
            o6.s(dest, 1, num);
        }
        Integer num2 = this.duration;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            o6.s(dest, 1, num2);
        }
        dest.writeString(this.icon);
    }

    public ToolTipInfoEntity(@NotNull String str, String str2, String str3, LabelFont labelFont, Integer num, Integer num2, String str4) {
        str.getClass();
        this.text = str;
        this.textColor = str2;
        this.bgColor = str3;
        this.textFontName = labelFont;
        this.frequency = num;
        this.duration = num2;
        this.icon = str4;
    }
}
