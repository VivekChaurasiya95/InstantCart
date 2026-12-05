package in.swiggy.android.dls.textview;

import com.swiggy.assure.v1.x0;

/* JADX INFO: loaded from: classes6.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextStyleV2 f45227a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextDecoration f45228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f45229d;

    public y(TextStyleV2 textStyleV2, TextColor textColor, TextDecoration textDecoration, boolean z) {
        textStyleV2.getClass();
        textColor.getClass();
        textDecoration.getClass();
        this.f45227a = textStyleV2;
        this.b = textColor;
        this.f45228c = textDecoration;
        this.f45229d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f45227a == yVar.f45227a && this.b == yVar.b && this.f45228c == yVar.f45228c && this.f45229d == yVar.f45229d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f45229d) + ((this.f45228c.hashCode() + x0.c(this.b, this.f45227a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "TextStylingProps(textStyle=" + this.f45227a + ", textColor=" + this.b + ", decoration=" + this.f45228c + ", isAllCaps=" + this.f45229d + ")";
    }
}
