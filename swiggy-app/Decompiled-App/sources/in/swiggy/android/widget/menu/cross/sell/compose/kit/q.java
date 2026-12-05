package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75143a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f75144c;

    public q(TextColor textColor, TextStyleV2 textStyleV2, String str) {
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        this.f75143a = str;
        this.b = textStyleV2;
        this.f75144c = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f75143a, qVar.f75143a) && this.b == qVar.b && this.f75144c == qVar.f75144c;
    }

    public final int hashCode() {
        return this.f75144c.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.b, this.f75143a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuCrossSellStyledText(text=");
        sb.append(this.f75143a);
        sb.append(", textStyle=");
        sb.append(this.b);
        sb.append(", textColor=");
        return o6.p(sb, this.f75144c, ")");
    }
}
