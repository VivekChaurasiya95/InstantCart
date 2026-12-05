package in.swiggy.android.widget.deal.and.offer.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextColor f70150a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f70151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f70152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f70153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f70154f;

    public s(TextColor textColor, TextColor textColor2, TextColor textColor3, TextColor textColor4, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3) {
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        textColor4.getClass();
        textStyleV2.getClass();
        textStyleV3.getClass();
        this.f70150a = textColor;
        this.b = textColor2;
        this.f70151c = textColor3;
        this.f70152d = textColor4;
        this.f70153e = textStyleV2;
        this.f70154f = textStyleV3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f70150a == sVar.f70150a && this.b == sVar.b && this.f70151c == sVar.f70151c && this.f70152d == sVar.f70152d && this.f70153e == sVar.f70153e && this.f70154f == sVar.f70154f;
    }

    public final int hashCode() {
        return this.f70154f.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.f70153e, x0.c(this.f70152d, x0.c(this.f70151c, x0.c(this.b, this.f70150a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfferTabStyleUi(selectedBgColor=");
        sb.append(this.f70150a);
        sb.append(", unselectedBgColor=");
        sb.append(this.b);
        sb.append(", selectedTextColor=");
        x0.B(sb, this.f70151c, ", unselectedTextColor=", this.f70152d, ", selectedTextStyle=");
        sb.append(this.f70153e);
        sb.append(", unselectedTextStyle=");
        sb.append(this.f70154f);
        sb.append(")");
        return sb.toString();
    }
}
