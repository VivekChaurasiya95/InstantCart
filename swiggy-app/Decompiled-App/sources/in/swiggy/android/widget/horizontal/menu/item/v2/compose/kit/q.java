package in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73337a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f73339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f73340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HorizontalMenuItemV2RatingPresentation f73341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f73342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextColor f73343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f73344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextColor f73345j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextStyleV2 f73346k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextColor f73347l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o f73348m;
    public final p n;

    public q(String str, String str2, boolean z, TextStyleV2 textStyleV2, TextColor textColor, HorizontalMenuItemV2RatingPresentation horizontalMenuItemV2RatingPresentation, boolean z2, TextColor textColor2, TextStyleV2 textStyleV3, TextColor textColor3, TextStyleV2 textStyleV4, TextColor textColor4, o oVar, p pVar) {
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        horizontalMenuItemV2RatingPresentation.getClass();
        textColor2.getClass();
        textStyleV3.getClass();
        textColor3.getClass();
        textStyleV4.getClass();
        textColor4.getClass();
        this.f73337a = str;
        this.b = str2;
        this.f73338c = z;
        this.f73339d = textStyleV2;
        this.f73340e = textColor;
        this.f73341f = horizontalMenuItemV2RatingPresentation;
        this.f73342g = z2;
        this.f73343h = textColor2;
        this.f73344i = textStyleV3;
        this.f73345j = textColor3;
        this.f73346k = textStyleV4;
        this.f73347l = textColor4;
        this.f73348m = oVar;
        this.n = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f73337a, qVar.f73337a) && Intrinsics.e(this.b, qVar.b) && this.f73338c == qVar.f73338c && this.f73339d == qVar.f73339d && this.f73340e == qVar.f73340e && this.f73341f == qVar.f73341f && this.f73342g == qVar.f73342g && this.f73343h == qVar.f73343h && this.f73344i == qVar.f73344i && this.f73345j == qVar.f73345j && this.f73346k == qVar.f73346k && this.f73347l == qVar.f73347l && Intrinsics.e(this.f73348m, qVar.f73348m) && Intrinsics.e(this.n, qVar.n);
    }

    public final int hashCode() {
        int iHashCode = this.f73337a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.f73348m.hashCode() + x0.c(this.f73347l, com.swiggy.gandalf.widgets.v2.h.b(this.f73346k, x0.c(this.f73345j, com.swiggy.gandalf.widgets.v2.h.b(this.f73344i, x0.c(this.f73343h, w.c((this.f73341f.hashCode() + x0.c(this.f73340e, com.swiggy.gandalf.widgets.v2.h.b(this.f73339d, w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f73338c), 31), 31)) * 31, 31, this.f73342g), 31), 31), 31), 31), 31)) * 31;
        p pVar = this.n;
        return iHashCode2 + (pVar != null ? pVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("HorizontalMenuItemV2RatingUiModel(value=", this.f73337a, ", count=", this.b, ", hasBackground=");
        sbW.append(this.f73338c);
        sbW.append(", textStyle=");
        sbW.append(this.f73339d);
        sbW.append(", textColor=");
        sbW.append(this.f73340e);
        sbW.append(", presentation=");
        sbW.append(this.f73341f);
        sbW.append(", showIcon=");
        sbW.append(this.f73342g);
        sbW.append(", iconColor=");
        sbW.append(this.f73343h);
        sbW.append(", valueTextStyle=");
        j4.s(this.f73345j, this.f73344i, ", valueTextColor=", ", countTextStyle=", sbW);
        j4.s(this.f73347l, this.f73346k, ", countTextColor=", ", background=", sbW);
        sbW.append(this.f73348m);
        sbW.append(", layoutConfig=");
        sbW.append(this.n);
        sbW.append(")");
        return sbW.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ q(String str, String str2, boolean z, TextStyleV2 textStyleV2, TextColor textColor, HorizontalMenuItemV2RatingPresentation horizontalMenuItemV2RatingPresentation, boolean z2, TextColor textColor2, TextStyleV2 textStyleV3, TextColor textColor3, TextStyleV2 textStyleV4, TextColor textColor4, o oVar, int i2) {
        TextStyleV2 textStyleV5 = (i2 & 8) != 0 ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : textStyleV2;
        TextColor textColor5 = (i2 & 16) != 0 ? TextColor.COLOR_POSITIVE : textColor;
        this(str, str2, z, textStyleV5, textColor5, horizontalMenuItemV2RatingPresentation, z2, (i2 & 128) != 0 ? textColor5 : textColor2, textStyleV3, textColor3, textStyleV4, textColor4, oVar, (p) null);
    }
}
