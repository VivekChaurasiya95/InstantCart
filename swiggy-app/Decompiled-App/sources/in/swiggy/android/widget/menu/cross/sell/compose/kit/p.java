package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75134a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f75135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MenuCrossSellGradientOrientation f75136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f75137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f75138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f75139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextStyleV2 f75140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f75141i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f75142j;

    public p(String str, String str2, List list, MenuCrossSellGradientOrientation menuCrossSellGradientOrientation, TextColor textColor, TextColor textColor2, TextColor textColor3, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, boolean z) {
        list.getClass();
        menuCrossSellGradientOrientation.getClass();
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        textStyleV2.getClass();
        textStyleV3.getClass();
        this.f75134a = str;
        this.b = str2;
        this.f75135c = list;
        this.f75136d = menuCrossSellGradientOrientation;
        this.f75137e = textColor;
        this.f75138f = textColor2;
        this.f75139g = textColor3;
        this.f75140h = textStyleV2;
        this.f75141i = textStyleV3;
        this.f75142j = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f75134a.equals(pVar.f75134a) && Intrinsics.e(this.b, pVar.b) && Intrinsics.e(this.f75135c, pVar.f75135c) && this.f75136d == pVar.f75136d && this.f75137e == pVar.f75137e && this.f75138f == pVar.f75138f && this.f75139g == pVar.f75139g && this.f75140h == pVar.f75140h && this.f75141i == pVar.f75141i && this.f75142j == pVar.f75142j;
    }

    public final int hashCode() {
        int iHashCode = this.f75134a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.f75142j) + com.swiggy.gandalf.widgets.v2.h.b(this.f75141i, com.swiggy.gandalf.widgets.v2.h.b(this.f75140h, x0.c(this.f75139g, x0.c(this.f75138f, x0.c(this.f75137e, (this.f75136d.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f75135c)) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MenuCrossSellRatingUiData(value=", this.f75134a, ", count=", this.b, ", gradientColors=");
        sbW.append(this.f75135c);
        sbW.append(", gradientOrientation=");
        sbW.append(this.f75136d);
        sbW.append(", iconColor=");
        x0.B(sbW, this.f75137e, ", valueColor=", this.f75138f, ", countColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f75139g, this.f75140h, ", valueStyle=", ", countStyle=", sbW);
        sbW.append(this.f75141i);
        sbW.append(", usesPresentation=");
        sbW.append(this.f75142j);
        sbW.append(")");
        return sbW.toString();
    }
}
