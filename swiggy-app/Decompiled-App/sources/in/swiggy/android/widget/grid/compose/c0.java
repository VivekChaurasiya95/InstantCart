package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {
    public final boolean A;
    public final String B;
    public final boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71526a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f71528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f71529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f71532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f71533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f71534j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f71535k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextStyleV2 f71536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextStyleV2 f71537m;
    public final TextColor n;
    public final TextColor o;
    public final h0 p;
    public final float q;
    public final String r;
    public final GridContentAlignmentUi s;
    public final boolean t;
    public final a0 u;
    public final boolean v;
    public final boolean w;
    public final String x;
    public final k1 y;
    public final boolean z;

    public c0(String str, String str2, String str3, String str4, String str5, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, String str6, String str7, String str8, String str9, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, TextColor textColor, TextColor textColor2, h0 h0Var, float f2, String str10, GridContentAlignmentUi gridContentAlignmentUi, boolean z, a0 a0Var, boolean z2, boolean z3, String str11, k1 k1Var, boolean z4, boolean z5, String str12, boolean z6) {
        textStyleV2.getClass();
        textStyleV3.getClass();
        textColor.getClass();
        textColor2.getClass();
        gridContentAlignmentUi.getClass();
        this.f71526a = str;
        this.b = str2;
        this.f71527c = str3;
        this.f71528d = str4;
        this.f71529e = str5;
        this.f71530f = aVar;
        this.f71531g = aVar2;
        this.f71532h = str6;
        this.f71533i = str7;
        this.f71534j = str8;
        this.f71535k = str9;
        this.f71536l = textStyleV2;
        this.f71537m = textStyleV3;
        this.n = textColor;
        this.o = textColor2;
        this.p = h0Var;
        this.q = f2;
        this.r = str10;
        this.s = gridContentAlignmentUi;
        this.t = z;
        this.u = a0Var;
        this.v = z2;
        this.w = z3;
        this.x = str11;
        this.y = k1Var;
        this.z = z4;
        this.A = z5;
        this.B = str12;
        this.C = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.e(this.f71526a, c0Var.f71526a) && Intrinsics.e(this.b, c0Var.b) && Intrinsics.e(this.f71527c, c0Var.f71527c) && Intrinsics.e(this.f71528d, c0Var.f71528d) && Intrinsics.e(this.f71529e, c0Var.f71529e) && this.f71530f.equals(c0Var.f71530f) && this.f71531g.equals(c0Var.f71531g) && Intrinsics.e(this.f71532h, c0Var.f71532h) && Intrinsics.e(this.f71533i, c0Var.f71533i) && Intrinsics.e(this.f71534j, c0Var.f71534j) && Intrinsics.e(this.f71535k, c0Var.f71535k) && this.f71536l == c0Var.f71536l && this.f71537m == c0Var.f71537m && this.n == c0Var.n && this.o == c0Var.o && this.p.equals(c0Var.p) && Float.compare(this.q, c0Var.q) == 0 && Intrinsics.e(this.r, c0Var.r) && this.s == c0Var.s && this.t == c0Var.t && Intrinsics.e(this.u, c0Var.u) && this.v == c0Var.v && this.w == c0Var.w && Intrinsics.e(this.x, c0Var.x) && Intrinsics.e(this.y, c0Var.y) && this.z == c0Var.z && this.A == c0Var.A && Intrinsics.e(this.B, c0Var.B) && this.C == c0Var.C;
    }

    public final int hashCode() {
        String str = this.f71526a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f71527c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f71528d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f71529e;
        int iC = com.swiggy.gandalf.widgets.v2.h.c(this.f71531g, com.swiggy.gandalf.widgets.v2.h.c(this.f71530f, (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31), 31);
        String str6 = this.f71532h;
        int iHashCode5 = (iC + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f71533i;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f71534j;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f71535k;
        int iC2 = androidx.appcompat.widget.a1.c(this.q, (this.p.hashCode() + com.swiggy.assure.v1.x0.c(this.o, com.swiggy.assure.v1.x0.c(this.n, com.swiggy.gandalf.widgets.v2.h.b(this.f71537m, com.swiggy.gandalf.widgets.v2.h.b(this.f71536l, (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31, 31), 31), 31), 31)) * 31, 31);
        String str10 = this.r;
        int iC3 = defpackage.w.c((this.s.hashCode() + ((iC2 + (str10 == null ? 0 : str10.hashCode())) * 31)) * 31, 31, this.t);
        a0 a0Var = this.u;
        int iC4 = defpackage.w.c(defpackage.w.c((iC3 + (a0Var == null ? 0 : a0Var.hashCode())) * 31, 31, this.v), 31, this.w);
        String str11 = this.x;
        int iHashCode8 = (iC4 + (str11 == null ? 0 : str11.hashCode())) * 31;
        k1 k1Var = this.y;
        int iC5 = defpackage.w.c(defpackage.w.c((iHashCode8 + (k1Var == null ? 0 : k1Var.hashCode())) * 31, 31, this.z), 31, this.A);
        String str12 = this.B;
        return Boolean.hashCode(this.C) + ((iC5 + (str12 != null ? str12.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GridHeaderUiModel(title=", this.f71526a, ", rawTitle=", this.b, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f71527c, ", leadingText=", this.f71528d, ", imageUrl=");
        sbW.append(this.f71529e);
        sbW.append(", imageWidthDimension=");
        sbW.append(this.f71530f);
        sbW.append(", imageHeightDimension=");
        sbW.append(this.f71531g);
        sbW.append(", titlePrefixIconUrl=");
        sbW.append(this.f71532h);
        sbW.append(", titleSuffixIconUrl=");
        androidx.compose.ui.unit.a.z(sbW, this.f71533i, ", subtitlePrefixIconUrl=", this.f71534j, ", subtitleSuffixIconUrl=");
        sbW.append(this.f71535k);
        sbW.append(", titleTextStyle=");
        sbW.append(this.f71536l);
        sbW.append(", subtitleTextStyle=");
        j4.s(this.n, this.f71537m, ", titleTextColor=", ", subtitleTextColor=", sbW);
        sbW.append(this.o);
        sbW.append(", padding=");
        sbW.append(this.p);
        sbW.append(", subtitleTopPaddingDp=");
        sbW.append(this.q);
        sbW.append(", backgroundColorHex=");
        sbW.append(this.r);
        sbW.append(", alignment=");
        sbW.append(this.s);
        sbW.append(", showSeparator=");
        sbW.append(this.t);
        sbW.append(", action=");
        sbW.append(this.u);
        sbW.append(", collapsible=");
        sbW.append(this.v);
        sbW.append(", collapsed=");
        androidx.compose.ui.unit.a.B(sbW, this.w, ", collapseIconUrl=", this.x, ", sectionIntro=");
        sbW.append(this.y);
        sbW.append(", showCollapseChevron=");
        sbW.append(this.z);
        sbW.append(", initialCollapsed=");
        androidx.compose.ui.unit.a.B(sbW, this.A, ", actionText=", this.B, ", showAction=");
        return defpackage.w.q(sbW, this.C, ")");
    }
}
