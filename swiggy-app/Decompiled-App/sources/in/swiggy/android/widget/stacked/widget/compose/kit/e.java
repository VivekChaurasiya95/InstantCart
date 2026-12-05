package in.swiggy.android.widget.stacked.widget.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78445a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f78446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StackedTabCtaStyle f78447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f78448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f78449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IconColor f78450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f78451h;

    public e(String str, c cVar, c cVar2, StackedTabCtaStyle stackedTabCtaStyle, String str2, TextColor textColor, IconColor iconColor, float f2) {
        stackedTabCtaStyle.getClass();
        textColor.getClass();
        this.f78445a = str;
        this.b = cVar;
        this.f78446c = cVar2;
        this.f78447d = stackedTabCtaStyle;
        this.f78448e = str2;
        this.f78449f = textColor;
        this.f78450g = iconColor;
        this.f78451h = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f78445a.equals(eVar.f78445a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f78446c, eVar.f78446c) && this.f78447d == eVar.f78447d && Intrinsics.e(this.f78448e, eVar.f78448e) && this.f78449f == eVar.f78449f && this.f78450g == eVar.f78450g && Float.compare(this.f78451h, eVar.f78451h) == 0;
    }

    public final int hashCode() {
        int iHashCode = this.f78445a.hashCode() * 31;
        c cVar = this.b;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        c cVar2 = this.f78446c;
        int iHashCode3 = (this.f78447d.hashCode() + ((iHashCode2 + (cVar2 == null ? 0 : cVar2.hashCode())) * 31)) * 31;
        String str = this.f78448e;
        int iC = x0.c(this.f78449f, (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31, 31);
        IconColor iconColor = this.f78450g;
        return Float.hashCode(this.f78451h) + ((iC + (iconColor != null ? iconColor.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StackedTabCtaUiModel(text=");
        sb.append(this.f78445a);
        sb.append(", topSeparator=");
        sb.append(this.b);
        sb.append(", bottomSeparator=");
        sb.append(this.f78446c);
        sb.append(", style=");
        sb.append(this.f78447d);
        sb.append(", backgroundColorHex=");
        o6.y(sb, this.f78448e, ", textColor=", this.f78449f, ", iconTint=");
        sb.append(this.f78450g);
        sb.append(", bottomPaddingDp=");
        sb.append(this.f78451h);
        sb.append(")");
        return sb.toString();
    }
}
