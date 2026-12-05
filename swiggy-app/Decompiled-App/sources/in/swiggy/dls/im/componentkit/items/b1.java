package in.swiggy.dls.im.componentkit.items;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextStyleV2 f83764a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Position f83765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f83766d;

    public /* synthetic */ b1(TextStyleV2 textStyleV2, TextColor textColor, Position position, float f2, int i2) {
        this(textStyleV2, textColor, (i2 & 4) != 0 ? Position.NONE : position, (i2 & 8) != 0 ? 1.0f : f2);
    }

    public static b1 a(b1 b1Var, Position position) {
        TextStyleV2 textStyleV2 = b1Var.f83764a;
        TextColor textColor = b1Var.b;
        float f2 = b1Var.f83766d;
        b1Var.getClass();
        position.getClass();
        return new b1(textStyleV2, textColor, position, f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return this.f83764a == b1Var.f83764a && this.b == b1Var.b && this.f83765c == b1Var.f83765c && Float.compare(this.f83766d, b1Var.f83766d) == 0;
    }

    public final int hashCode() {
        TextStyleV2 textStyleV2 = this.f83764a;
        int iHashCode = (textStyleV2 == null ? 0 : textStyleV2.hashCode()) * 31;
        TextColor textColor = this.b;
        return Float.hashCode(this.f83766d) + ((this.f83765c.hashCode() + ((iHashCode + (textColor != null ? textColor.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "TextProperties(textStyle=" + this.f83764a + ", textColor=" + this.b + ", textNewPosition=" + this.f83765c + ", textAlpha=" + this.f83766d + ")";
    }

    public b1(TextStyleV2 textStyleV2, TextColor textColor, Position position, float f2) {
        position.getClass();
        this.f83764a = textStyleV2;
        this.b = textColor;
        this.f83765c = position;
        this.f83766d = f2;
    }
}
