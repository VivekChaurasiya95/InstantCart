package in.swiggy.android.tejas.feature.listing.label.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String alignment;
    private final String backgroundColor;
    private final String backgroundColorString;
    private final String borderColor;
    private final String borderColorString;
    private final Integer borderRadius;
    private final Integer borderWidth;
    private final String containerBackgroundColor;
    private final String containerBackgroundColorString;
    private final CTA cta;
    private final String fontName;
    private final Integer fontSize;
    private final Integer lineSpacing;
    private final LabelSpacing margin;
    private final Integer maxLines;
    private final LabelSpacing padding;
    private final String postString;
    private final String preString;

    @NotNull
    private final String text;
    private final String textColor;
    private final String textColorString;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.textColor, aVar.textColor) && Intrinsics.e(this.textColorString, aVar.textColorString) && Intrinsics.e(this.fontSize, aVar.fontSize) && Intrinsics.e(this.fontName, aVar.fontName) && Intrinsics.e(this.alignment, aVar.alignment) && Intrinsics.e(this.lineSpacing, aVar.lineSpacing) && Intrinsics.e(this.borderColor, aVar.borderColor) && Intrinsics.e(this.borderColorString, aVar.borderColorString) && Intrinsics.e(this.borderRadius, aVar.borderRadius) && Intrinsics.e(this.borderWidth, aVar.borderWidth) && Intrinsics.e(this.margin, aVar.margin) && Intrinsics.e(this.padding, aVar.padding) && Intrinsics.e(this.containerBackgroundColor, aVar.containerBackgroundColor) && Intrinsics.e(this.containerBackgroundColorString, aVar.containerBackgroundColorString) && Intrinsics.e(this.backgroundColor, aVar.backgroundColor) && Intrinsics.e(this.backgroundColorString, aVar.backgroundColorString) && Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.maxLines, aVar.maxLines) && Intrinsics.e(this.preString, aVar.preString) && Intrinsics.e(this.postString, aVar.postString);
    }

    public final int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.textColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textColorString;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.fontSize;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.fontName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.alignment;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.lineSpacing;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.borderColor;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.borderColorString;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.borderRadius;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.borderWidth;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        LabelSpacing labelSpacing = this.margin;
        int iHashCode12 = (iHashCode11 + (labelSpacing == null ? 0 : labelSpacing.hashCode())) * 31;
        LabelSpacing labelSpacing2 = this.padding;
        int iHashCode13 = (iHashCode12 + (labelSpacing2 == null ? 0 : labelSpacing2.hashCode())) * 31;
        String str7 = this.containerBackgroundColor;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.containerBackgroundColorString;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.backgroundColor;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.backgroundColorString;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode18 = (iHashCode17 + (cta == null ? 0 : cta.hashCode())) * 31;
        Integer num5 = this.maxLines;
        int iHashCode19 = (iHashCode18 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str11 = this.preString;
        int iHashCode20 = (iHashCode19 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.postString;
        return iHashCode20 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.textColor;
        String str3 = this.textColorString;
        Integer num = this.fontSize;
        String str4 = this.fontName;
        String str5 = this.alignment;
        Integer num2 = this.lineSpacing;
        String str6 = this.borderColor;
        String str7 = this.borderColorString;
        Integer num3 = this.borderRadius;
        Integer num4 = this.borderWidth;
        LabelSpacing labelSpacing = this.margin;
        LabelSpacing labelSpacing2 = this.padding;
        String str8 = this.containerBackgroundColor;
        String str9 = this.containerBackgroundColorString;
        String str10 = this.backgroundColor;
        String str11 = this.backgroundColorString;
        CTA cta = this.cta;
        Integer num5 = this.maxLines;
        String str12 = this.preString;
        String str13 = this.postString;
        StringBuilder sbW = w.w("LocalLabel(text=", str, ", textColor=", str2, ", textColorString=");
        androidx.activity.a.y(num, str3, ", fontSize=", ", fontName=", sbW);
        androidx.compose.ui.unit.a.z(sbW, str4, ", alignment=", str5, ", lineSpacing=");
        a1.y(num2, ", borderColor=", str6, ", borderColorString=", sbW);
        androidx.activity.a.y(num3, str7, ", borderRadius=", ", borderWidth=", sbW);
        sbW.append(num4);
        sbW.append(", margin=");
        sbW.append(labelSpacing);
        sbW.append(", padding=");
        sbW.append(labelSpacing2);
        sbW.append(", containerBackgroundColor=");
        sbW.append(str8);
        sbW.append(", containerBackgroundColorString=");
        androidx.compose.ui.unit.a.z(sbW, str9, ", backgroundColor=", str10, ", backgroundColorString=");
        sbW.append(str11);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", maxLines=");
        a1.y(num5, ", preString=", str12, ", postString=", sbW);
        return l.v(sbW, str13, ")");
    }
}
