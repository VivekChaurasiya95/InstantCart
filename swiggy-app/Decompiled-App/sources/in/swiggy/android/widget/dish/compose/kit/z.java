package in.swiggy.android.widget.dish.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70998a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f70999c;

    public z(TextColor textColor, TextStyleV2 textStyleV2, String str) {
        str.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        this.f70998a = str;
        this.b = textColor;
        this.f70999c = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.e(this.f70998a, zVar.f70998a) && this.b == zVar.b && this.f70999c == zVar.f70999c;
    }

    public final int hashCode() {
        return this.f70999c.hashCode() + x0.c(this.b, this.f70998a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("DishTagUi(text=", this.f70998a, ", textColor=", this.b, ", textStyle=");
        sbS.append(this.f70999c);
        sbS.append(")");
        return sbS.toString();
    }
}
