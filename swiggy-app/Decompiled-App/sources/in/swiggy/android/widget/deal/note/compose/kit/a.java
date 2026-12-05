package in.swiggy.android.widget.deal.note.compose.kit;

import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f70224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f70225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextStyleV2 f70226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f70227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ThemeColorMode f70228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k2 f70229k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l2 f70230l;

    public a(String str, String str2, String str3, boolean z, String str4, TextStyleV2 textStyleV2, ThemeColorMode themeColorMode) {
        TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        textStyleV2.getClass();
        textColor.getClass();
        themeColorMode.getClass();
        this.f70221c = str;
        this.f70222d = str2;
        this.f70223e = str3;
        this.f70224f = z;
        this.f70225g = str4;
        this.f70226h = textStyleV2;
        this.f70227i = textColor;
        this.f70228j = themeColorMode;
        this.f70229k = new k2(1.0f);
        this.f70230l = l2.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f70221c, aVar.f70221c) && Intrinsics.e(this.f70222d, aVar.f70222d) && Intrinsics.e(this.f70223e, aVar.f70223e) && this.f70224f == aVar.f70224f && Intrinsics.e(this.f70225g, aVar.f70225g) && this.f70226h == aVar.f70226h && this.f70227i == aVar.f70227i && this.f70228j == aVar.f70228j;
    }

    public final int hashCode() {
        int iB = w.b(this.f70221c.hashCode() * 31, 31, this.f70222d);
        String str = this.f70223e;
        int iC = w.c((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f70224f);
        String str2 = this.f70225g;
        return this.f70228j.hashCode() + x0.c(this.f70227i, h.b(this.f70226h, (iC + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "deal_note";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f70230l;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f70221c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f70229k;
    }

    public final String toString() {
        StringBuilder sbW = w.w("DealNoteUiItem(id=", this.f70221c, ", title=", this.f70222d, ", subtitleHtml=");
        androidx.compose.ui.unit.a.A(sbW, this.f70223e, ", expandedInitially=", this.f70224f, ", backgroundColorHex=");
        sbW.append(this.f70225g);
        sbW.append(", titleStyle=");
        sbW.append(this.f70226h);
        sbW.append(", titleColor=");
        sbW.append(this.f70227i);
        sbW.append(", themeColorMode=");
        sbW.append(this.f70228j);
        sbW.append(")");
        return sbW.toString();
    }
}
