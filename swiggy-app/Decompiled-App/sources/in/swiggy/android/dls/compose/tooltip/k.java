package in.swiggy.android.dls.compose.tooltip;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44935a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f44936c;

    public k(TextColor textColor, TextStyleV2 textStyleV2, String str) {
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        this.f44935a = str;
        this.b = textStyleV2;
        this.f44936c = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f44935a, kVar.f44935a) && this.b == kVar.b && this.f44936c == kVar.f44936c;
    }

    public final int hashCode() {
        return this.f44936c.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.b, this.f44935a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TooltipTextConfig(text=");
        sb.append(this.f44935a);
        sb.append(", textStyle=");
        sb.append(this.b);
        sb.append(", textColor=");
        return o6.p(sb, this.f44936c, ")");
    }

    public /* synthetic */ k(String str) {
        this(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, TextStyleV2.BODY3_NEUTRAL_MEDIUM, str);
    }
}
