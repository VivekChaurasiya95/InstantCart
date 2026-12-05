package in.swiggy.android.widget.grid.dish.first.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72260a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f72261c;

    public t(TextColor textColor, TextStyleV2 textStyleV2, String str) {
        textColor.getClass();
        textStyleV2.getClass();
        this.f72260a = str;
        this.b = textColor;
        this.f72261c = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f72260a.equals(tVar.f72260a) && this.b == tVar.b && this.f72261c == tVar.f72261c;
    }

    public final int hashCode() {
        return this.f72261c.hashCode() + x0.c(this.b, this.f72260a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("GridDishFirstMetaInfoUi(text=", this.f72260a, ", textColor=", this.b, ", textStyle=");
        sbS.append(this.f72261c);
        sbS.append(")");
        return sbS.toString();
    }
}
