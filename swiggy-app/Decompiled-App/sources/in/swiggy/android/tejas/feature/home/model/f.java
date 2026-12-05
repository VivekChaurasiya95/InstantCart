package in.swiggy.android.tejas.feature.home.model;

import androidx.appcompat.widget.a1;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {
    private final Padding headerPadding;
    private final boolean hideHeader;
    private final String imageId;
    private final ItemStyle imageStyle;
    private final String leadingText;
    private final boolean removeDefaultPaddings;
    private final boolean showSeparator;

    @NotNull
    private final String subtitle;
    private final String subtitleColor;
    private final LabelFont subtitleFontName;
    private final Integer subtitleSize;
    private final String subtitleSuffixIcon;
    private final Integer subtitleTopPadding;

    @NotNull
    private final String title;
    private final String titleColor;
    private final LabelFont titleFontName;
    private final Integer titleSize;

    public f(String str, String str2, String str3, Padding padding, Integer num, String str4, Integer num2, String str5, String str6, LabelFont labelFont, LabelFont labelFont2, Integer num3, boolean z, ItemStyle itemStyle, boolean z2, String str7, int i2) {
        ItemStyle itemStyle2 = (i2 & 8192) != 0 ? null : itemStyle;
        boolean z3 = (i2 & 16384) == 0;
        boolean z4 = (32768 & i2) == 0 ? z2 : false;
        String str8 = (i2 & Streams.DEFAULT_BUFFER_SIZE) == 0 ? str7 : null;
        this.title = str;
        this.subtitle = str2;
        this.imageId = str3;
        this.headerPadding = padding;
        this.titleSize = num;
        this.leadingText = str4;
        this.subtitleSize = num2;
        this.titleColor = str5;
        this.subtitleColor = str6;
        this.titleFontName = labelFont;
        this.subtitleFontName = labelFont2;
        this.subtitleTopPadding = num3;
        this.showSeparator = z;
        this.imageStyle = itemStyle2;
        this.removeDefaultPaddings = z3;
        this.hideHeader = z4;
        this.subtitleSuffixIcon = str8;
    }

    public final boolean a() {
        return this.hideHeader;
    }

    public final String b() {
        return this.imageId;
    }

    public final ItemStyle c() {
        return this.imageStyle;
    }

    public final String d() {
        return this.leadingText;
    }

    public final boolean e() {
        return this.removeDefaultPaddings;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.title, fVar.title) && Intrinsics.e(this.subtitle, fVar.subtitle) && Intrinsics.e(this.imageId, fVar.imageId) && Intrinsics.e(this.headerPadding, fVar.headerPadding) && Intrinsics.e(this.titleSize, fVar.titleSize) && Intrinsics.e(this.leadingText, fVar.leadingText) && Intrinsics.e(this.subtitleSize, fVar.subtitleSize) && Intrinsics.e(this.titleColor, fVar.titleColor) && Intrinsics.e(this.subtitleColor, fVar.subtitleColor) && this.titleFontName == fVar.titleFontName && this.subtitleFontName == fVar.subtitleFontName && Intrinsics.e(this.subtitleTopPadding, fVar.subtitleTopPadding) && this.showSeparator == fVar.showSeparator && Intrinsics.e(this.imageStyle, fVar.imageStyle) && this.removeDefaultPaddings == fVar.removeDefaultPaddings && this.hideHeader == fVar.hideHeader && Intrinsics.e(this.subtitleSuffixIcon, fVar.subtitleSuffixIcon);
    }

    public final boolean f() {
        return this.showSeparator;
    }

    public final String g() {
        return this.subtitle;
    }

    public final String h() {
        return this.subtitleColor;
    }

    public final int hashCode() {
        int iB = w.b(this.title.hashCode() * 31, 31, this.subtitle);
        String str = this.imageId;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Padding padding = this.headerPadding;
        int iHashCode2 = (iHashCode + (padding == null ? 0 : padding.hashCode())) * 31;
        Integer num = this.titleSize;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.leadingText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.subtitleSize;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.titleColor;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subtitleColor;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        LabelFont labelFont = this.titleFontName;
        int iHashCode8 = (iHashCode7 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        LabelFont labelFont2 = this.subtitleFontName;
        int iHashCode9 = (iHashCode8 + (labelFont2 == null ? 0 : labelFont2.hashCode())) * 31;
        Integer num3 = this.subtitleTopPadding;
        int iC = w.c((iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31, 31, this.showSeparator);
        ItemStyle itemStyle = this.imageStyle;
        int iC2 = w.c(w.c((iC + (itemStyle == null ? 0 : itemStyle.hashCode())) * 31, 31, this.removeDefaultPaddings), 31, this.hideHeader);
        String str5 = this.subtitleSuffixIcon;
        return iC2 + (str5 != null ? str5.hashCode() : 0);
    }

    public final LabelFont i() {
        return this.subtitleFontName;
    }

    public final Integer j() {
        return this.subtitleSize;
    }

    public final String k() {
        return this.subtitleSuffixIcon;
    }

    public final Integer l() {
        return this.subtitleTopPadding;
    }

    public final String m() {
        return this.title;
    }

    public final String n() {
        return this.titleColor;
    }

    public final LabelFont o() {
        return this.titleFontName;
    }

    public final Integer p() {
        return this.titleSize;
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.imageId;
        Padding padding = this.headerPadding;
        Integer num = this.titleSize;
        String str4 = this.leadingText;
        Integer num2 = this.subtitleSize;
        String str5 = this.titleColor;
        String str6 = this.subtitleColor;
        LabelFont labelFont = this.titleFontName;
        LabelFont labelFont2 = this.subtitleFontName;
        Integer num3 = this.subtitleTopPadding;
        boolean z = this.showSeparator;
        ItemStyle itemStyle = this.imageStyle;
        boolean z2 = this.removeDefaultPaddings;
        boolean z3 = this.hideHeader;
        String str7 = this.subtitleSuffixIcon;
        StringBuilder sbW = w.w("CardHeader(title=", str, ", subtitle=", str2, ", imageId=");
        sbW.append(str3);
        sbW.append(", headerPadding=");
        sbW.append(padding);
        sbW.append(", titleSize=");
        a1.y(num, ", leadingText=", str4, ", subtitleSize=", sbW);
        a1.y(num2, ", titleColor=", str5, ", subtitleColor=", sbW);
        sbW.append(str6);
        sbW.append(", titleFontName=");
        sbW.append(labelFont);
        sbW.append(", subtitleFontName=");
        sbW.append(labelFont2);
        sbW.append(", subtitleTopPadding=");
        sbW.append(num3);
        sbW.append(", showSeparator=");
        sbW.append(z);
        sbW.append(", imageStyle=");
        sbW.append(itemStyle);
        sbW.append(", removeDefaultPaddings=");
        com.airbnb.lottie.compose.a.A(sbW, z2, ", hideHeader=", z3, ", subtitleSuffixIcon=");
        return androidx.camera.camera2.internal.l.v(sbW, str7, ")");
    }
}
