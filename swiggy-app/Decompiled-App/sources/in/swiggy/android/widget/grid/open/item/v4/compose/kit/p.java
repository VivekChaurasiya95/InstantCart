package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72678a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f72680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f72681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f72682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f72683g;

    public p(String str, String str2, String str3, TextColor textColor, TextColor textColor2) {
        TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
        TextStyleV2 textStyleV3 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
        textStyleV2.getClass();
        textColor.getClass();
        textStyleV3.getClass();
        textColor2.getClass();
        this.f72678a = str;
        this.b = str2;
        this.f72679c = str3;
        this.f72680d = textStyleV2;
        this.f72681e = textColor;
        this.f72682f = textStyleV3;
        this.f72683g = textColor2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f72678a, pVar.f72678a) && Intrinsics.e(this.b, pVar.b) && Intrinsics.e(this.f72679c, pVar.f72679c) && this.f72680d == pVar.f72680d && this.f72681e == pVar.f72681e && this.f72682f == pVar.f72682f && this.f72683g == pVar.f72683g;
    }

    public final int hashCode() {
        int iHashCode = this.f72678a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f72679c;
        return this.f72683g.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.f72682f, x0.c(this.f72681e, com.swiggy.gandalf.widgets.v2.h.b(this.f72680d, (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OpenItemV4EmiUiModel(text=", this.f72678a, ", subtext=", this.b, ", cta=");
        sbW.append(this.f72679c);
        sbW.append(", textStyle=");
        sbW.append(this.f72680d);
        sbW.append(", textColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f72681e, this.f72682f, ", subtextStyle=", ", subtextColor=", sbW);
        return o6.p(sbW, this.f72683g, ")");
    }
}
