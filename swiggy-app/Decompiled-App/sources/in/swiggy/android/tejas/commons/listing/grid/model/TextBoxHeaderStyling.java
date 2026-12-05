package in.swiggy.android.tejas.commons.listing.grid.model;

import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JT\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/TextBoxHeaderStyling;", "", "textSize", "", "textColor", "", "textFontName", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "maxLines", "alignment", "Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelAlignment;", "showSeparator", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Ljava/lang/Integer;Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelAlignment;Z)V", "getTextSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTextColor", "()Ljava/lang/String;", "getTextFontName", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "getMaxLines", "getAlignment", "()Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelAlignment;", "getShowSeparator", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Ljava/lang/Integer;Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelAlignment;Z)Lin/swiggy/android/tejas/commons/listing/grid/model/TextBoxHeaderStyling;", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextBoxHeaderStyling {
    private final LabelAlignment alignment;
    private final Integer maxLines;
    private final boolean showSeparator;
    private final String textColor;
    private final LabelFont textFontName;
    private final Integer textSize;

    public /* synthetic */ TextBoxHeaderStyling(Integer num, String str, LabelFont labelFont, Integer num2, LabelAlignment labelAlignment, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : num, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : labelFont, (i2 & 8) != 0 ? 1 : num2, (i2 & 16) != 0 ? null : labelAlignment, (i2 & 32) != 0 ? false : z);
    }

    public static /* synthetic */ TextBoxHeaderStyling copy$default(TextBoxHeaderStyling textBoxHeaderStyling, Integer num, String str, LabelFont labelFont, Integer num2, LabelAlignment labelAlignment, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = textBoxHeaderStyling.textSize;
        }
        if ((i2 & 2) != 0) {
            str = textBoxHeaderStyling.textColor;
        }
        if ((i2 & 4) != 0) {
            labelFont = textBoxHeaderStyling.textFontName;
        }
        if ((i2 & 8) != 0) {
            num2 = textBoxHeaderStyling.maxLines;
        }
        if ((i2 & 16) != 0) {
            labelAlignment = textBoxHeaderStyling.alignment;
        }
        if ((i2 & 32) != 0) {
            z = textBoxHeaderStyling.showSeparator;
        }
        LabelAlignment labelAlignment2 = labelAlignment;
        boolean z2 = z;
        return textBoxHeaderStyling.copy(num, str, labelFont, num2, labelAlignment2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getTextSize() {
        return this.textSize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LabelFont getTextFontName() {
        return this.textFontName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMaxLines() {
        return this.maxLines;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LabelAlignment getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowSeparator() {
        return this.showSeparator;
    }

    @NotNull
    public final TextBoxHeaderStyling copy(Integer textSize, String textColor, LabelFont textFontName, Integer maxLines, LabelAlignment alignment, boolean showSeparator) {
        return new TextBoxHeaderStyling(textSize, textColor, textFontName, maxLines, alignment, showSeparator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextBoxHeaderStyling)) {
            return false;
        }
        TextBoxHeaderStyling textBoxHeaderStyling = (TextBoxHeaderStyling) other;
        return Intrinsics.e(this.textSize, textBoxHeaderStyling.textSize) && Intrinsics.e(this.textColor, textBoxHeaderStyling.textColor) && this.textFontName == textBoxHeaderStyling.textFontName && Intrinsics.e(this.maxLines, textBoxHeaderStyling.maxLines) && this.alignment == textBoxHeaderStyling.alignment && this.showSeparator == textBoxHeaderStyling.showSeparator;
    }

    public final LabelAlignment getAlignment() {
        return this.alignment;
    }

    public final Integer getMaxLines() {
        return this.maxLines;
    }

    public final boolean getShowSeparator() {
        return this.showSeparator;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final LabelFont getTextFontName() {
        return this.textFontName;
    }

    public final Integer getTextSize() {
        return this.textSize;
    }

    public int hashCode() {
        Integer num = this.textSize;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.textColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LabelFont labelFont = this.textFontName;
        int iHashCode3 = (iHashCode2 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        Integer num2 = this.maxLines;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        LabelAlignment labelAlignment = this.alignment;
        return Boolean.hashCode(this.showSeparator) + ((iHashCode4 + (labelAlignment != null ? labelAlignment.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        return "TextBoxHeaderStyling(textSize=" + this.textSize + ", textColor=" + this.textColor + ", textFontName=" + this.textFontName + ", maxLines=" + this.maxLines + ", alignment=" + this.alignment + ", showSeparator=" + this.showSeparator + ")";
    }

    public TextBoxHeaderStyling(Integer num, String str, LabelFont labelFont, Integer num2, LabelAlignment labelAlignment, boolean z) {
        this.textSize = num;
        this.textColor = str;
        this.textFontName = labelFont;
        this.maxLines = num2;
        this.alignment = labelAlignment;
        this.showSeparator = z;
    }

    public TextBoxHeaderStyling() {
        this(null, null, null, null, null, false, 63, null);
    }
}
