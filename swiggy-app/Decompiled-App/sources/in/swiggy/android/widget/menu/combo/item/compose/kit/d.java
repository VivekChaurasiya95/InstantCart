package in.swiggy.android.widget.menu.combo.item.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74988a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f74989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f74990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f74991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f74992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f74993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f74994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f74995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f74996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f74997k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextStyleV2 f74998l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextColor f74999m;
    public final TextStyleV2 n;
    public final TextColor o;
    public final IconColor p;
    public final c q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;

    public d(String str, String str2, boolean z, boolean z2, int i2, String str3, boolean z3, float f2, float f3, float f4, float f5, TextStyleV2 textStyleV2, TextColor textColor, TextStyleV2 textStyleV3, TextColor textColor2, IconColor iconColor, c cVar, String str4, String str5, String str6, String str7, String str8, String str9) {
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        textStyleV3.getClass();
        textColor2.getClass();
        iconColor.getClass();
        this.f74988a = str;
        this.b = str2;
        this.f74989c = z;
        this.f74990d = z2;
        this.f74991e = i2;
        this.f74992f = str3;
        this.f74993g = z3;
        this.f74994h = f2;
        this.f74995i = f3;
        this.f74996j = f4;
        this.f74997k = f5;
        this.f74998l = textStyleV2;
        this.f74999m = textColor;
        this.n = textStyleV3;
        this.o = textColor2;
        this.p = iconColor;
        this.q = cVar;
        this.r = str4;
        this.s = str5;
        this.t = str6;
        this.u = str7;
        this.v = str8;
        this.w = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f74988a, dVar.f74988a) && Intrinsics.e(this.b, dVar.b) && this.f74989c == dVar.f74989c && this.f74990d == dVar.f74990d && this.f74991e == dVar.f74991e && Intrinsics.e(this.f74992f, dVar.f74992f) && this.f74993g == dVar.f74993g && Float.compare(this.f74994h, dVar.f74994h) == 0 && Float.compare(this.f74995i, dVar.f74995i) == 0 && Float.compare(this.f74996j, dVar.f74996j) == 0 && Float.compare(this.f74997k, dVar.f74997k) == 0 && this.f74998l == dVar.f74998l && this.f74999m == dVar.f74999m && this.n == dVar.n && this.o == dVar.o && this.p == dVar.p && this.q.equals(dVar.q) && Intrinsics.e(this.r, dVar.r) && this.s.equals(dVar.s) && this.t.equals(dVar.t) && this.u.equals(dVar.u) && this.v.equals(dVar.v) && this.w.equals(dVar.w);
    }

    public final int hashCode() {
        int iHashCode = this.f74988a.hashCode() * 31;
        String str = this.b;
        int iB = androidx.camera.camera2.internal.l.b(this.f74991e, w.c(w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f74989c), 31, this.f74990d), 31);
        String str2 = this.f74992f;
        int iHashCode2 = (this.q.hashCode() + ((this.p.hashCode() + x0.c(this.o, com.swiggy.gandalf.widgets.v2.h.b(this.n, x0.c(this.f74999m, com.swiggy.gandalf.widgets.v2.h.b(this.f74998l, a1.c(this.f74997k, a1.c(this.f74996j, a1.c(this.f74995i, a1.c(this.f74994h, w.c((iB + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f74993g), 31), 31), 31), 31), 31), 31), 31), 31)) * 31)) * 31;
        String str3 = this.r;
        return this.w.hashCode() + w.b(w.b(w.b(w.b((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.s), 31, this.t), 31, this.u), 31, this.v);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MenuComboHeaderUiData(title=", this.f74988a, ", subtitle=", this.b, ", showNewTag=");
        com.airbnb.lottie.compose.a.A(sbW, this.f74989c, ", showTopDivider=", this.f74990d, ", itemCount=");
        androidx.compose.ui.unit.a.x(sbW, this.f74991e, ", fabTitle=", this.f74992f, ", isExpanded=");
        sbW.append(this.f74993g);
        sbW.append(", topPaddingDp=");
        sbW.append(this.f74994h);
        sbW.append(", bottomPaddingDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f74995i, ", startPaddingDp=", this.f74996j, ", endPaddingDp=");
        sbW.append(this.f74997k);
        sbW.append(", titleTextStyle=");
        sbW.append(this.f74998l);
        sbW.append(", titleTextColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f74999m, this.n, ", subtitleTextStyle=", ", subtitleTextColor=", sbW);
        sbW.append(this.o);
        sbW.append(", chevronTint=");
        sbW.append(this.p);
        sbW.append(", separator=");
        sbW.append(this.q);
        sbW.append(", accessibilityDescription=");
        sbW.append(this.r);
        sbW.append(", newTagAccessibilityLabel=");
        androidx.compose.ui.unit.a.z(sbW, this.s, ", expandedStateDescription=", this.t, ", collapsedStateDescription=");
        androidx.compose.ui.unit.a.z(sbW, this.u, ", expandActionLabel=", this.v, ", collapseActionLabel=");
        return androidx.camera.camera2.internal.l.v(sbW, this.w, ")");
    }
}
