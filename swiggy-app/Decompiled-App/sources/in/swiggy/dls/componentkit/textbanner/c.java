package in.swiggy.dls.componentkit.textbanner;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82176a;
    public final CardThemeColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f82177c;

    public c(CardThemeColor cardThemeColor, TextColor textColor, String str) {
        str.getClass();
        cardThemeColor.getClass();
        textColor.getClass();
        this.f82176a = str;
        this.b = cardThemeColor;
        this.f82177c = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f82176a, cVar.f82176a) && this.b == cVar.b && this.f82177c == cVar.f82177c;
    }

    public final int hashCode() {
        return this.f82177c.hashCode() + ((this.b.hashCode() + (this.f82176a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubtextInfo(subtext=");
        sb.append(this.f82176a);
        sb.append(", subtextBackgroundColor=");
        sb.append(this.b);
        sb.append(", subtextColor=");
        return o6.p(sb, this.f82177c, ")");
    }
}
