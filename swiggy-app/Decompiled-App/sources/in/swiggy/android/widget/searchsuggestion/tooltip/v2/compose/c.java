package in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f78310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f78311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f78312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f78313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f78314h;

    public c(String str, kotlinx.collections.immutable.b bVar, String str2, TextColor textColor, TextColor textColor2, String str3) {
        bVar.getClass();
        textColor.getClass();
        textColor2.getClass();
        str3.getClass();
        this.f78309c = str;
        this.f78310d = bVar;
        this.f78311e = str2;
        this.f78312f = textColor;
        this.f78313g = textColor2;
        this.f78314h = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f78309c, cVar.f78309c) && Intrinsics.e(this.f78310d, cVar.f78310d) && Intrinsics.e(this.f78311e, cVar.f78311e) && this.f78312f == cVar.f78312f && this.f78313g == cVar.f78313g && Intrinsics.e(this.f78314h, cVar.f78314h);
    }

    public final int hashCode() {
        return this.f78314h.hashCode() + x0.c(this.f78313g, x0.c(this.f78312f, w.b((this.f78310d.hashCode() + (this.f78309c.hashCode() * 31)) * 31, 31, this.f78311e), 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "search_suggestion_tooltip_v2";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return l2.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78309c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuggestionTooltipV2UiItem(id=");
        sb.append(this.f78309c);
        sb.append(", mainTextSegments=");
        sb.append(this.f78310d);
        sb.append(", ctaText=");
        o6.y(sb, this.f78311e, ", mainTextColor=", this.f78312f, ", ctaTextColor=");
        sb.append(this.f78313g);
        sb.append(", rawContentDescription=");
        sb.append(this.f78314h);
        sb.append(")");
        return sb.toString();
    }
}
