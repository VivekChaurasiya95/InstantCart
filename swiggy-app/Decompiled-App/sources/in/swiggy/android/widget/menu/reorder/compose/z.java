package in.swiggy.android.widget.menu.reorder.compose;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75842a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f75843c;

    public z(TextColor textColor, TextStyleV2 textStyleV2, String str) {
        str.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        this.f75842a = str;
        this.b = textColor;
        this.f75843c = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.e(this.f75842a, zVar.f75842a) && this.b == zVar.b && this.f75843c == zVar.f75843c;
    }

    public final int hashCode() {
        return this.f75843c.hashCode() + x0.c(this.b, this.f75842a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("MenuReorderStyledTagUi(text=", this.f75842a, ", textColor=", this.b, ", textStyle=");
        sbS.append(this.f75843c);
        sbS.append(")");
        return sbS.toString();
    }
}
