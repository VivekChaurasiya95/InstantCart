package in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit;

import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71826a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f71827c;

    public c(TextColor textColor, TextStyleV2 textStyleV2, String str) {
        textColor.getClass();
        textStyleV2.getClass();
        this.f71826a = str;
        this.b = textColor;
        this.f71827c = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f71826a.equals(cVar.f71826a) && this.b == cVar.b && this.f71827c == cVar.f71827c;
    }

    public final int hashCode() {
        return this.f71827c.hashCode() + x0.c(this.b, this.f71826a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = h.s("DinersoneRestaurantGridOfferUiModel(title=", this.f71826a, ", textColor=", this.b, ", textStyle=");
        sbS.append(this.f71827c);
        sbS.append(")");
        return sbS.toString();
    }
}
