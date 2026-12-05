package in.swiggy.android.widget.horizontal.menu.item.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73214a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f73216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f73217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HorizontalMenuItemRatingPresentation f73218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f73219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextColor f73220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f73221i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextColor f73222j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextStyleV2 f73223k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextColor f73224l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q f73225m;
    public final r n;

    public s(String str, String str2, boolean z, TextStyleV2 textStyleV2, TextColor textColor, HorizontalMenuItemRatingPresentation horizontalMenuItemRatingPresentation, boolean z2, TextColor textColor2, TextStyleV2 textStyleV3, TextColor textColor3, TextStyleV2 textStyleV4, TextColor textColor4, q qVar, r rVar) {
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        horizontalMenuItemRatingPresentation.getClass();
        textColor2.getClass();
        textStyleV3.getClass();
        textColor3.getClass();
        textStyleV4.getClass();
        textColor4.getClass();
        this.f73214a = str;
        this.b = str2;
        this.f73215c = z;
        this.f73216d = textStyleV2;
        this.f73217e = textColor;
        this.f73218f = horizontalMenuItemRatingPresentation;
        this.f73219g = z2;
        this.f73220h = textColor2;
        this.f73221i = textStyleV3;
        this.f73222j = textColor3;
        this.f73223k = textStyleV4;
        this.f73224l = textColor4;
        this.f73225m = qVar;
        this.n = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f73214a, sVar.f73214a) && Intrinsics.e(this.b, sVar.b) && this.f73215c == sVar.f73215c && this.f73216d == sVar.f73216d && this.f73217e == sVar.f73217e && this.f73218f == sVar.f73218f && this.f73219g == sVar.f73219g && this.f73220h == sVar.f73220h && this.f73221i == sVar.f73221i && this.f73222j == sVar.f73222j && this.f73223k == sVar.f73223k && this.f73224l == sVar.f73224l && Intrinsics.e(this.f73225m, sVar.f73225m) && Intrinsics.e(this.n, sVar.n);
    }

    public final int hashCode() {
        int iHashCode = this.f73214a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.f73225m.hashCode() + x0.c(this.f73224l, com.swiggy.gandalf.widgets.v2.h.b(this.f73223k, x0.c(this.f73222j, com.swiggy.gandalf.widgets.v2.h.b(this.f73221i, x0.c(this.f73220h, defpackage.w.c((this.f73218f.hashCode() + x0.c(this.f73217e, com.swiggy.gandalf.widgets.v2.h.b(this.f73216d, defpackage.w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f73215c), 31), 31)) * 31, 31, this.f73219g), 31), 31), 31), 31), 31)) * 31;
        r rVar = this.n;
        return iHashCode2 + (rVar != null ? rVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("HorizontalMenuItemRatingUiModel(value=", this.f73214a, ", count=", this.b, ", hasBackground=");
        sbW.append(this.f73215c);
        sbW.append(", textStyle=");
        sbW.append(this.f73216d);
        sbW.append(", textColor=");
        sbW.append(this.f73217e);
        sbW.append(", presentation=");
        sbW.append(this.f73218f);
        sbW.append(", showIcon=");
        sbW.append(this.f73219g);
        sbW.append(", iconColor=");
        sbW.append(this.f73220h);
        sbW.append(", valueTextStyle=");
        j4.s(this.f73222j, this.f73221i, ", valueTextColor=", ", countTextStyle=", sbW);
        j4.s(this.f73224l, this.f73223k, ", countTextColor=", ", background=", sbW);
        sbW.append(this.f73225m);
        sbW.append(", layoutConfig=");
        sbW.append(this.n);
        sbW.append(")");
        return sbW.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ s(String str, String str2, boolean z, TextStyleV2 textStyleV2, TextColor textColor, HorizontalMenuItemRatingPresentation horizontalMenuItemRatingPresentation, boolean z2, TextColor textColor2, TextStyleV2 textStyleV3, TextColor textColor3, TextStyleV2 textStyleV4, TextColor textColor4, q qVar, int i2) {
        TextStyleV2 textStyleV5 = (i2 & 8) != 0 ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : textStyleV2;
        TextColor textColor5 = (i2 & 16) != 0 ? TextColor.COLOR_POSITIVE : textColor;
        this(str, str2, z, textStyleV5, textColor5, horizontalMenuItemRatingPresentation, z2, (i2 & 128) != 0 ? textColor5 : textColor2, textStyleV3, textColor3, textStyleV4, textColor4, qVar, (r) null);
    }
}
