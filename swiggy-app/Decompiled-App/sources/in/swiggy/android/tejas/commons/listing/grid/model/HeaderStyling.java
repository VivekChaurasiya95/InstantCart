package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00105\u001a\u00020\rHÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u00107\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u009c\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\r2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020\u0005HÖ\u0001J\t\u0010A\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b&\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006B"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;", "Ljava/io/Serializable;", "padding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "subtitleSize", "", "titleColor", "", "subtitleColor", "titleTypography", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "subtitleTypography", "showSeparator", "", "subtitleTopPadding", "imageStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "labelAlignment", "Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelAlignment;", "headerIconConfig", "Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderIconConfig;", "gradientStyle", "Lin/swiggy/android/tejas/commons/gradient/GradientStyle;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;ZLjava/lang/Integer;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelAlignment;Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderIconConfig;Lin/swiggy/android/tejas/commons/gradient/GradientStyle;)V", "getPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "getSubtitleSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTitleColor", "()Ljava/lang/String;", "getSubtitleColor", "getTitleTypography", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "getSubtitleTypography", "getShowSeparator", "()Z", "getSubtitleTopPadding", "getImageStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "getLabelAlignment", "()Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelAlignment;", "getHeaderIconConfig", "()Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderIconConfig;", "getGradientStyle", "()Lin/swiggy/android/tejas/commons/gradient/GradientStyle;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;ZLjava/lang/Integer;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelAlignment;Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderIconConfig;Lin/swiggy/android/tejas/commons/gradient/GradientStyle;)Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;", "equals", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HeaderStyling implements Serializable {
    private final GradientStyle gradientStyle;
    private final HeaderIconConfig headerIconConfig;
    private final ItemStyle imageStyle;
    private final LabelAlignment labelAlignment;
    private final Padding padding;
    private final boolean showSeparator;
    private final String subtitleColor;
    private final Integer subtitleSize;
    private final Integer subtitleTopPadding;
    private final LabelFont subtitleTypography;
    private final String titleColor;
    private final LabelFont titleTypography;

    public /* synthetic */ HeaderStyling(Padding padding, Integer num, String str, String str2, LabelFont labelFont, LabelFont labelFont2, boolean z, Integer num2, ItemStyle itemStyle, LabelAlignment labelAlignment, HeaderIconConfig headerIconConfig, GradientStyle gradientStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : padding, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : labelFont, (i2 & 32) != 0 ? null : labelFont2, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? null : num2, (i2 & 256) != 0 ? null : itemStyle, (i2 & 512) != 0 ? null : labelAlignment, (i2 & 1024) != 0 ? null : headerIconConfig, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : gradientStyle);
    }

    public static /* synthetic */ HeaderStyling copy$default(HeaderStyling headerStyling, Padding padding, Integer num, String str, String str2, LabelFont labelFont, LabelFont labelFont2, boolean z, Integer num2, ItemStyle itemStyle, LabelAlignment labelAlignment, HeaderIconConfig headerIconConfig, GradientStyle gradientStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            padding = headerStyling.padding;
        }
        if ((i2 & 2) != 0) {
            num = headerStyling.subtitleSize;
        }
        if ((i2 & 4) != 0) {
            str = headerStyling.titleColor;
        }
        if ((i2 & 8) != 0) {
            str2 = headerStyling.subtitleColor;
        }
        if ((i2 & 16) != 0) {
            labelFont = headerStyling.titleTypography;
        }
        if ((i2 & 32) != 0) {
            labelFont2 = headerStyling.subtitleTypography;
        }
        if ((i2 & 64) != 0) {
            z = headerStyling.showSeparator;
        }
        if ((i2 & 128) != 0) {
            num2 = headerStyling.subtitleTopPadding;
        }
        if ((i2 & 256) != 0) {
            itemStyle = headerStyling.imageStyle;
        }
        if ((i2 & 512) != 0) {
            labelAlignment = headerStyling.labelAlignment;
        }
        if ((i2 & 1024) != 0) {
            headerIconConfig = headerStyling.headerIconConfig;
        }
        if ((i2 & Barcode.FORMAT_PDF417) != 0) {
            gradientStyle = headerStyling.gradientStyle;
        }
        HeaderIconConfig headerIconConfig2 = headerIconConfig;
        GradientStyle gradientStyle2 = gradientStyle;
        ItemStyle itemStyle2 = itemStyle;
        LabelAlignment labelAlignment2 = labelAlignment;
        boolean z2 = z;
        Integer num3 = num2;
        LabelFont labelFont3 = labelFont;
        LabelFont labelFont4 = labelFont2;
        return headerStyling.copy(padding, num, str, str2, labelFont3, labelFont4, z2, num3, itemStyle2, labelAlignment2, headerIconConfig2, gradientStyle2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Padding getPadding() {
        return this.padding;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final LabelAlignment getLabelAlignment() {
        return this.labelAlignment;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final HeaderIconConfig getHeaderIconConfig() {
        return this.headerIconConfig;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final GradientStyle getGradientStyle() {
        return this.gradientStyle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getSubtitleSize() {
        return this.subtitleSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleColor() {
        return this.titleColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitleColor() {
        return this.subtitleColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LabelFont getTitleTypography() {
        return this.titleTypography;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LabelFont getSubtitleTypography() {
        return this.subtitleTypography;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShowSeparator() {
        return this.showSeparator;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getSubtitleTopPadding() {
        return this.subtitleTopPadding;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ItemStyle getImageStyle() {
        return this.imageStyle;
    }

    @NotNull
    public final HeaderStyling copy(Padding padding, Integer subtitleSize, String titleColor, String subtitleColor, LabelFont titleTypography, LabelFont subtitleTypography, boolean showSeparator, Integer subtitleTopPadding, ItemStyle imageStyle, LabelAlignment labelAlignment, HeaderIconConfig headerIconConfig, GradientStyle gradientStyle) {
        return new HeaderStyling(padding, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, showSeparator, subtitleTopPadding, imageStyle, labelAlignment, headerIconConfig, gradientStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderStyling)) {
            return false;
        }
        HeaderStyling headerStyling = (HeaderStyling) other;
        return Intrinsics.e(this.padding, headerStyling.padding) && Intrinsics.e(this.subtitleSize, headerStyling.subtitleSize) && Intrinsics.e(this.titleColor, headerStyling.titleColor) && Intrinsics.e(this.subtitleColor, headerStyling.subtitleColor) && this.titleTypography == headerStyling.titleTypography && this.subtitleTypography == headerStyling.subtitleTypography && this.showSeparator == headerStyling.showSeparator && Intrinsics.e(this.subtitleTopPadding, headerStyling.subtitleTopPadding) && Intrinsics.e(this.imageStyle, headerStyling.imageStyle) && this.labelAlignment == headerStyling.labelAlignment && Intrinsics.e(this.headerIconConfig, headerStyling.headerIconConfig) && Intrinsics.e(this.gradientStyle, headerStyling.gradientStyle);
    }

    public final GradientStyle getGradientStyle() {
        return this.gradientStyle;
    }

    public final HeaderIconConfig getHeaderIconConfig() {
        return this.headerIconConfig;
    }

    public final ItemStyle getImageStyle() {
        return this.imageStyle;
    }

    public final LabelAlignment getLabelAlignment() {
        return this.labelAlignment;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final boolean getShowSeparator() {
        return this.showSeparator;
    }

    public final String getSubtitleColor() {
        return this.subtitleColor;
    }

    public final Integer getSubtitleSize() {
        return this.subtitleSize;
    }

    public final Integer getSubtitleTopPadding() {
        return this.subtitleTopPadding;
    }

    public final LabelFont getSubtitleTypography() {
        return this.subtitleTypography;
    }

    public final String getTitleColor() {
        return this.titleColor;
    }

    public final LabelFont getTitleTypography() {
        return this.titleTypography;
    }

    public int hashCode() {
        Padding padding = this.padding;
        int iHashCode = (padding == null ? 0 : padding.hashCode()) * 31;
        Integer num = this.subtitleSize;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.titleColor;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitleColor;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LabelFont labelFont = this.titleTypography;
        int iHashCode5 = (iHashCode4 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        LabelFont labelFont2 = this.subtitleTypography;
        int iC = w.c((iHashCode5 + (labelFont2 == null ? 0 : labelFont2.hashCode())) * 31, 31, this.showSeparator);
        Integer num2 = this.subtitleTopPadding;
        int iHashCode6 = (iC + (num2 == null ? 0 : num2.hashCode())) * 31;
        ItemStyle itemStyle = this.imageStyle;
        int iHashCode7 = (iHashCode6 + (itemStyle == null ? 0 : itemStyle.hashCode())) * 31;
        LabelAlignment labelAlignment = this.labelAlignment;
        int iHashCode8 = (iHashCode7 + (labelAlignment == null ? 0 : labelAlignment.hashCode())) * 31;
        HeaderIconConfig headerIconConfig = this.headerIconConfig;
        int iHashCode9 = (iHashCode8 + (headerIconConfig == null ? 0 : headerIconConfig.hashCode())) * 31;
        GradientStyle gradientStyle = this.gradientStyle;
        return iHashCode9 + (gradientStyle != null ? gradientStyle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Padding padding = this.padding;
        Integer num = this.subtitleSize;
        String str = this.titleColor;
        String str2 = this.subtitleColor;
        LabelFont labelFont = this.titleTypography;
        LabelFont labelFont2 = this.subtitleTypography;
        boolean z = this.showSeparator;
        Integer num2 = this.subtitleTopPadding;
        ItemStyle itemStyle = this.imageStyle;
        LabelAlignment labelAlignment = this.labelAlignment;
        HeaderIconConfig headerIconConfig = this.headerIconConfig;
        GradientStyle gradientStyle = this.gradientStyle;
        StringBuilder sb = new StringBuilder("HeaderStyling(padding=");
        sb.append(padding);
        sb.append(", subtitleSize=");
        sb.append(num);
        sb.append(", titleColor=");
        a.z(sb, str, ", subtitleColor=", str2, ", titleTypography=");
        sb.append(labelFont);
        sb.append(", subtitleTypography=");
        sb.append(labelFont2);
        sb.append(", showSeparator=");
        sb.append(z);
        sb.append(", subtitleTopPadding=");
        sb.append(num2);
        sb.append(", imageStyle=");
        sb.append(itemStyle);
        sb.append(", labelAlignment=");
        sb.append(labelAlignment);
        sb.append(", headerIconConfig=");
        sb.append(headerIconConfig);
        sb.append(", gradientStyle=");
        sb.append(gradientStyle);
        sb.append(")");
        return sb.toString();
    }

    public HeaderStyling(Padding padding, Integer num, String str, String str2, LabelFont labelFont, LabelFont labelFont2, boolean z, Integer num2, ItemStyle itemStyle, LabelAlignment labelAlignment, HeaderIconConfig headerIconConfig, GradientStyle gradientStyle) {
        this.padding = padding;
        this.subtitleSize = num;
        this.titleColor = str;
        this.subtitleColor = str2;
        this.titleTypography = labelFont;
        this.subtitleTypography = labelFont2;
        this.showSeparator = z;
        this.subtitleTopPadding = num2;
        this.imageStyle = itemStyle;
        this.labelAlignment = labelAlignment;
        this.headerIconConfig = headerIconConfig;
        this.gradientStyle = gradientStyle;
    }

    public HeaderStyling() {
        this(null, null, null, null, null, null, false, null, null, null, null, null, 4095, null);
    }
}
