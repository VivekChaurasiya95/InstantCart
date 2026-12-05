package in.swiggy.android.widget.restaurant.highlights.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77278a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f77279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f77280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f77281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f77282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f77283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f77284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f77285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f77286j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f77287k;

    public d(String str, float f2, float f3, String str2, TextColor textColor, TextStyleV2 textStyleV2, boolean z, String str3, TextColor textColor2, TextStyleV2 textStyleV3, boolean z2) {
        str.getClass();
        str2.getClass();
        textColor.getClass();
        str3.getClass();
        textColor2.getClass();
        this.f77278a = str;
        this.b = f2;
        this.f77279c = f3;
        this.f77280d = str2;
        this.f77281e = textColor;
        this.f77282f = textStyleV2;
        this.f77283g = z;
        this.f77284h = str3;
        this.f77285i = textColor2;
        this.f77286j = textStyleV3;
        this.f77287k = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f77278a, dVar.f77278a) && Float.compare(this.b, dVar.b) == 0 && Float.compare(this.f77279c, dVar.f77279c) == 0 && Intrinsics.e(this.f77280d, dVar.f77280d) && this.f77281e == dVar.f77281e && this.f77282f == dVar.f77282f && this.f77283g == dVar.f77283g && Intrinsics.e(this.f77284h, dVar.f77284h) && this.f77285i == dVar.f77285i && this.f77286j == dVar.f77286j && this.f77287k == dVar.f77287k;
    }

    public final int hashCode() {
        int iC = x0.c(this.f77281e, w.b(a1.c(this.f77279c, a1.c(this.b, this.f77278a.hashCode() * 31, 31), 31), 31, this.f77280d), 31);
        TextStyleV2 textStyleV2 = this.f77282f;
        int iC2 = x0.c(this.f77285i, w.b(w.c((iC + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31, 31, this.f77283g), 31, this.f77284h), 31);
        TextStyleV2 textStyleV3 = this.f77286j;
        return Boolean.hashCode(this.f77287k) + ((iC2 + (textStyleV3 != null ? textStyleV3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("RestaurantHighlightV2Item(iconUrl=", this.f77278a, ", iconWidthDp=", this.b, ", iconHeightDp=");
        sbJ.append(this.f77279c);
        sbJ.append(", title=");
        sbJ.append(this.f77280d);
        sbJ.append(", titleColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f77281e, this.f77282f, ", titleStyle=", ", showTitle=", sbJ);
        androidx.compose.ui.unit.a.B(sbJ, this.f77283g, ", subtitle=", this.f77284h, ", subtitleColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f77285i, this.f77286j, ", subtitleStyle=", ", showSubtitle=", sbJ);
        return w.q(sbJ, this.f77287k, ")");
    }
}
