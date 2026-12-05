package in.swiggy.android.tejas.commons.reminderWidgetV2.models;

import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final PaddingInfo padding;
    private final String subtitleColor;
    private final LabelFont subtitleFont;
    private final String titleColor;
    private final LabelFont titleFont;

    public d(PaddingInfo paddingInfo, String str, LabelFont labelFont, String str2, LabelFont labelFont2) {
        this.padding = paddingInfo;
        this.titleColor = str;
        this.titleFont = labelFont;
        this.subtitleColor = str2;
        this.subtitleFont = labelFont2;
    }

    public final PaddingInfo a() {
        return this.padding;
    }

    public final String b() {
        return this.subtitleColor;
    }

    public final LabelFont c() {
        return this.subtitleFont;
    }

    public final String d() {
        return this.titleColor;
    }

    public final LabelFont e() {
        return this.titleFont;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.padding, dVar.padding) && Intrinsics.e(this.titleColor, dVar.titleColor) && this.titleFont == dVar.titleFont && Intrinsics.e(this.subtitleColor, dVar.subtitleColor) && this.subtitleFont == dVar.subtitleFont;
    }

    public final int hashCode() {
        PaddingInfo paddingInfo = this.padding;
        int iHashCode = (paddingInfo == null ? 0 : paddingInfo.hashCode()) * 31;
        String str = this.titleColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LabelFont labelFont = this.titleFont;
        int iHashCode3 = (iHashCode2 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        String str2 = this.subtitleColor;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LabelFont labelFont2 = this.subtitleFont;
        return iHashCode4 + (labelFont2 != null ? labelFont2.hashCode() : 0);
    }

    public final String toString() {
        return "HeaderStyleInfo(padding=" + this.padding + ", titleColor=" + this.titleColor + ", titleFont=" + this.titleFont + ", subtitleColor=" + this.subtitleColor + ", subtitleFont=" + this.subtitleFont + ")";
    }
}
