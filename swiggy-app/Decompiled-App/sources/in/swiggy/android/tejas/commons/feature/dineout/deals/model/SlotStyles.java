package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import androidx.compose.ui.unit.a;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0017Jn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006)"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStyles;", "", "borderColor", "", "backgroundColor", "textColor", "secondaryTextColor", "subtextColor", "subtextBackgroundColor", "radioButtonColor", "backgroundColorOpacity", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)V", "getBorderColor", "()Ljava/lang/String;", "getBackgroundColor", "getTextColor", "getSecondaryTextColor", "getSubtextColor", "getSubtextBackgroundColor", "getRadioButtonColor", "getBackgroundColorOpacity", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStyles;", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SlotStyles {
    private final String backgroundColor;
    private final Float backgroundColorOpacity;
    private final String borderColor;
    private final String radioButtonColor;
    private final String secondaryTextColor;
    private final String subtextBackgroundColor;
    private final String subtextColor;
    private final String textColor;

    public SlotStyles(String str, String str2, String str3, String str4, String str5, String str6, String str7, Float f2) {
        this.borderColor = str;
        this.backgroundColor = str2;
        this.textColor = str3;
        this.secondaryTextColor = str4;
        this.subtextColor = str5;
        this.subtextBackgroundColor = str6;
        this.radioButtonColor = str7;
        this.backgroundColorOpacity = f2;
    }

    public static /* synthetic */ SlotStyles copy$default(SlotStyles slotStyles, String str, String str2, String str3, String str4, String str5, String str6, String str7, Float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = slotStyles.borderColor;
        }
        if ((i2 & 2) != 0) {
            str2 = slotStyles.backgroundColor;
        }
        if ((i2 & 4) != 0) {
            str3 = slotStyles.textColor;
        }
        if ((i2 & 8) != 0) {
            str4 = slotStyles.secondaryTextColor;
        }
        if ((i2 & 16) != 0) {
            str5 = slotStyles.subtextColor;
        }
        if ((i2 & 32) != 0) {
            str6 = slotStyles.subtextBackgroundColor;
        }
        if ((i2 & 64) != 0) {
            str7 = slotStyles.radioButtonColor;
        }
        if ((i2 & 128) != 0) {
            f2 = slotStyles.backgroundColorOpacity;
        }
        String str8 = str7;
        Float f3 = f2;
        String str9 = str5;
        String str10 = str6;
        return slotStyles.copy(str, str2, str3, str4, str9, str10, str8, f3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBorderColor() {
        return this.borderColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSecondaryTextColor() {
        return this.secondaryTextColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubtextColor() {
        return this.subtextColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubtextBackgroundColor() {
        return this.subtextBackgroundColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRadioButtonColor() {
        return this.radioButtonColor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Float getBackgroundColorOpacity() {
        return this.backgroundColorOpacity;
    }

    @NotNull
    public final SlotStyles copy(String borderColor, String backgroundColor, String textColor, String secondaryTextColor, String subtextColor, String subtextBackgroundColor, String radioButtonColor, Float backgroundColorOpacity) {
        return new SlotStyles(borderColor, backgroundColor, textColor, secondaryTextColor, subtextColor, subtextBackgroundColor, radioButtonColor, backgroundColorOpacity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SlotStyles)) {
            return false;
        }
        SlotStyles slotStyles = (SlotStyles) other;
        return Intrinsics.e(this.borderColor, slotStyles.borderColor) && Intrinsics.e(this.backgroundColor, slotStyles.backgroundColor) && Intrinsics.e(this.textColor, slotStyles.textColor) && Intrinsics.e(this.secondaryTextColor, slotStyles.secondaryTextColor) && Intrinsics.e(this.subtextColor, slotStyles.subtextColor) && Intrinsics.e(this.subtextBackgroundColor, slotStyles.subtextBackgroundColor) && Intrinsics.e(this.radioButtonColor, slotStyles.radioButtonColor) && Intrinsics.e(this.backgroundColorOpacity, slotStyles.backgroundColorOpacity);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Float getBackgroundColorOpacity() {
        return this.backgroundColorOpacity;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final String getRadioButtonColor() {
        return this.radioButtonColor;
    }

    public final String getSecondaryTextColor() {
        return this.secondaryTextColor;
    }

    public final String getSubtextBackgroundColor() {
        return this.subtextBackgroundColor;
    }

    public final String getSubtextColor() {
        return this.subtextColor;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        String str = this.borderColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secondaryTextColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subtextColor;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.subtextBackgroundColor;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.radioButtonColor;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Float f2 = this.backgroundColorOpacity;
        return iHashCode7 + (f2 != null ? f2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.borderColor;
        String str2 = this.backgroundColor;
        String str3 = this.textColor;
        String str4 = this.secondaryTextColor;
        String str5 = this.subtextColor;
        String str6 = this.subtextBackgroundColor;
        String str7 = this.radioButtonColor;
        Float f2 = this.backgroundColorOpacity;
        StringBuilder sbW = w.w("SlotStyles(borderColor=", str, ", backgroundColor=", str2, ", textColor=");
        a.z(sbW, str3, ", secondaryTextColor=", str4, ", subtextColor=");
        a.z(sbW, str5, ", subtextBackgroundColor=", str6, ", radioButtonColor=");
        sbW.append(str7);
        sbW.append(", backgroundColorOpacity=");
        sbW.append(f2);
        sbW.append(")");
        return sbW.toString();
    }
}
