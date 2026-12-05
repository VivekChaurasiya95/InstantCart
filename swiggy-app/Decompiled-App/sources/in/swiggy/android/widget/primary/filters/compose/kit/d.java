package in.swiggy.android.widget.primary.filters.compose.kit;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76370a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f76371c;

    public d(TextColor textColor, TextStyleV2 textStyleV2, String str) {
        textStyleV2.getClass();
        textColor.getClass();
        this.f76370a = str;
        this.b = textStyleV2;
        this.f76371c = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f76370a.equals(dVar.f76370a) && this.b == dVar.b && this.f76371c == dVar.f76371c;
    }

    public final int hashCode() {
        return this.f76371c.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.b, this.f76370a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrimaryFilterTextInfoTagUiModel(text=");
        sb.append(this.f76370a);
        sb.append(", textStyle=");
        sb.append(this.b);
        sb.append(", textColor=");
        return o6.p(sb, this.f76371c, ")");
    }
}
