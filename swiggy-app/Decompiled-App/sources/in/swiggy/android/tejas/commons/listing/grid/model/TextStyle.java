package in.swiggy.android.tejas.commons.listing.grid.model;

import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/TextStyle;", "", "textColor", "", "fontName", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "padding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "textDecoration", "Lin/swiggy/android/tejas/commons/listing/grid/model/TextDecoration;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;Lin/swiggy/android/tejas/commons/listing/grid/model/TextDecoration;)V", "getTextColor", "()Ljava/lang/String;", "getFontName", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "getPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "getTextDecoration", "()Lin/swiggy/android/tejas/commons/listing/grid/model/TextDecoration;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextStyle {

    @NotNull
    private final LabelFont fontName;

    @NotNull
    private final Padding padding;

    @NotNull
    private final String textColor;

    @NotNull
    private final TextDecoration textDecoration;

    public TextStyle(@NotNull String str, @NotNull LabelFont labelFont, @NotNull Padding padding, @NotNull TextDecoration textDecoration) {
        str.getClass();
        labelFont.getClass();
        padding.getClass();
        textDecoration.getClass();
        this.textColor = str;
        this.fontName = labelFont;
        this.padding = padding;
        this.textDecoration = textDecoration;
    }

    public static /* synthetic */ TextStyle copy$default(TextStyle textStyle, String str, LabelFont labelFont, Padding padding, TextDecoration textDecoration, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = textStyle.textColor;
        }
        if ((i2 & 2) != 0) {
            labelFont = textStyle.fontName;
        }
        if ((i2 & 4) != 0) {
            padding = textStyle.padding;
        }
        if ((i2 & 8) != 0) {
            textDecoration = textStyle.textDecoration;
        }
        return textStyle.copy(str, labelFont, padding, textDecoration);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LabelFont getFontName() {
        return this.fontName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Padding getPadding() {
        return this.padding;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextDecoration getTextDecoration() {
        return this.textDecoration;
    }

    @NotNull
    public final TextStyle copy(@NotNull String textColor, @NotNull LabelFont fontName, @NotNull Padding padding, @NotNull TextDecoration textDecoration) {
        textColor.getClass();
        fontName.getClass();
        padding.getClass();
        textDecoration.getClass();
        return new TextStyle(textColor, fontName, padding, textDecoration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextStyle)) {
            return false;
        }
        TextStyle textStyle = (TextStyle) other;
        return Intrinsics.e(this.textColor, textStyle.textColor) && this.fontName == textStyle.fontName && Intrinsics.e(this.padding, textStyle.padding) && this.textDecoration == textStyle.textDecoration;
    }

    @NotNull
    public final LabelFont getFontName() {
        return this.fontName;
    }

    @NotNull
    public final Padding getPadding() {
        return this.padding;
    }

    @NotNull
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final TextDecoration getTextDecoration() {
        return this.textDecoration;
    }

    public int hashCode() {
        return this.textDecoration.hashCode() + ((this.padding.hashCode() + ((this.fontName.hashCode() + (this.textColor.hashCode() * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "TextStyle(textColor=" + this.textColor + ", fontName=" + this.fontName + ", padding=" + this.padding + ", textDecoration=" + this.textDecoration + ")";
    }
}
