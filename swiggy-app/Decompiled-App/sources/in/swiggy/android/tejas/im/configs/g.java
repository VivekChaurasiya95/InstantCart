package in.swiggy.android.tejas.im.configs;

import defpackage.w;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends d {

    @NotNull
    private final String backgroundColor;
    private final LabelFont fontName;

    @NotNull
    private final String textColor;

    @NotNull
    private final String unit;
    private final LabelFont unitFontName;

    @NotNull
    private final String value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, String str2, String str3, String str4, LabelFont labelFont, LabelFont labelFont2) {
        super(0);
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.value = str;
        this.unit = str2;
        this.backgroundColor = str3;
        this.textColor = str4;
        this.fontName = labelFont;
        this.unitFontName = labelFont2;
    }

    public final String b() {
        return this.backgroundColor;
    }

    public final LabelFont c() {
        return this.fontName;
    }

    public final String d() {
        return this.textColor;
    }

    public final String e() {
        return this.unit;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.value, gVar.value) && Intrinsics.e(this.unit, gVar.unit) && Intrinsics.e(this.backgroundColor, gVar.backgroundColor) && Intrinsics.e(this.textColor, gVar.textColor) && this.fontName == gVar.fontName && this.unitFontName == gVar.unitFontName;
    }

    public final LabelFont f() {
        return this.unitFontName;
    }

    public final String g() {
        return this.value;
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(this.value.hashCode() * 31, 31, this.unit), 31, this.backgroundColor), 31, this.textColor);
        LabelFont labelFont = this.fontName;
        int iHashCode = (iB + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        LabelFont labelFont2 = this.unitFontName;
        return iHashCode + (labelFont2 != null ? labelFont2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.value;
        String str2 = this.unit;
        String str3 = this.backgroundColor;
        String str4 = this.textColor;
        LabelFont labelFont = this.fontName;
        LabelFont labelFont2 = this.unitFontName;
        StringBuilder sbW = w.w("ImToolBar(value=", str, ", unit=", str2, ", backgroundColor=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", textColor=", str4, ", fontName=");
        sbW.append(labelFont);
        sbW.append(", unitFontName=");
        sbW.append(labelFont2);
        sbW.append(")");
        return sbW.toString();
    }
}
