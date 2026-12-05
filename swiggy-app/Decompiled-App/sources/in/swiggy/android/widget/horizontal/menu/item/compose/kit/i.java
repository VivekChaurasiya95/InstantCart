package in.swiggy.android.widget.horizontal.menu.item.compose.kit;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73186a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f73187c;

    public i(TextColor textColor, TextStyleV2 textStyleV2, String str) {
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        this.f73186a = str;
        this.b = textStyleV2;
        this.f73187c = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f73186a, iVar.f73186a) && this.b == iVar.b && this.f73187c == iVar.f73187c;
    }

    public final int hashCode() {
        return this.f73187c.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.b, this.f73186a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalMenuItemMetaTagUiModel(text=");
        sb.append(this.f73186a);
        sb.append(", textStyle=");
        sb.append(this.b);
        sb.append(", textColor=");
        return o6.p(sb, this.f73187c, ")");
    }
}
