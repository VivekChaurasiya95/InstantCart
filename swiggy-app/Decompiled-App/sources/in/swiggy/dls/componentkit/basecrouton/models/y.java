package in.swiggy.dls.componentkit.basecrouton.models;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f80163a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f80164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k0 f80165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k0 f80166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f80167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.cardcontainer.a f80168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.cardcontainer.a f80169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f80170i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f80171j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f80172k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextStyleV2 f80173l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextColor f80174m;
    public final TextStyleV2 n;

    public y(int i2, k0 k0Var, k0 k0Var2, in.swiggy.android.dls.cardcontainer.a aVar, in.swiggy.android.dls.cardcontainer.a aVar2, TextColor textColor, TextColor textColor2) {
        TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
        TextStyleV2 textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
        TextColor textColor3 = TextColor.TEXT_COLOR_MED_EMPHASIS;
        TextStyleV2 textStyleV4 = TextStyleV2.BODY2_NEUTRAL_BOLD;
        textColor.getClass();
        textStyleV2.getClass();
        textColor2.getClass();
        textStyleV3.getClass();
        textColor3.getClass();
        textStyleV4.getClass();
        this.f80163a = true;
        this.b = i2;
        this.f80164c = 20.0f;
        this.f80165d = k0Var;
        this.f80166e = k0Var2;
        this.f80167f = 0.7f;
        this.f80168g = aVar;
        this.f80169h = aVar2;
        this.f80170i = textColor;
        this.f80171j = textStyleV2;
        this.f80172k = textColor2;
        this.f80173l = textStyleV3;
        this.f80174m = textColor3;
        this.n = textStyleV4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f80163a == yVar.f80163a && this.b == yVar.b && Float.compare(this.f80164c, yVar.f80164c) == 0 && Intrinsics.e(this.f80165d, yVar.f80165d) && Intrinsics.e(this.f80166e, yVar.f80166e) && Float.compare(this.f80167f, yVar.f80167f) == 0 && Intrinsics.e(this.f80168g, yVar.f80168g) && Intrinsics.e(this.f80169h, yVar.f80169h) && this.f80170i == yVar.f80170i && this.f80171j == yVar.f80171j && this.f80172k == yVar.f80172k && this.f80173l == yVar.f80173l && this.f80174m == yVar.f80174m && this.n == yVar.n;
    }

    public final int hashCode() {
        return this.n.hashCode() + x0.c(this.f80174m, com.swiggy.gandalf.widgets.v2.h.b(this.f80173l, x0.c(this.f80172k, com.swiggy.gandalf.widgets.v2.h.b(this.f80171j, x0.c(this.f80170i, (this.f80169h.hashCode() + ((this.f80168g.hashCode() + a1.c(this.f80167f, (this.f80166e.hashCode() + ((this.f80165d.hashCode() + a1.c(this.f80164c, androidx.camera.camera2.internal.l.b(this.b, Boolean.hashCode(this.f80163a) * 31, 31), 31)) * 31)) * 31, 31)) * 31)) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbI = com.google.android.gms.internal.ads.a.i("CroutonsHalfCardAppearanceConfig(showFooterShadow=", ", footerShadowRes=", this.b, ", topCornerRadiusDp=", this.f80163a);
        sbI.append(this.f80164c);
        sbI.append(", listPadding=");
        sbI.append(this.f80165d);
        sbI.append(", footerPadding=");
        sbI.append(this.f80166e);
        sbI.append(", maxHeightPercent=");
        sbI.append(this.f80167f);
        sbI.append(", primaryCardModel=");
        sbI.append(this.f80168g);
        sbI.append(", secondaryCardModel=");
        sbI.append(this.f80169h);
        sbI.append(", primaryTitleTextColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f80170i, this.f80171j, ", primaryTitleTextStyle=", ", primarySubtitleTextColor=", sbI);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f80172k, this.f80173l, ", primarySubtitleTextStyle=", ", secondaryTitleTextColor=", sbI);
        sbI.append(this.f80174m);
        sbI.append(", secondaryTitleTextStyle=");
        sbI.append(this.n);
        sbI.append(")");
        return sbI.toString();
    }
}
