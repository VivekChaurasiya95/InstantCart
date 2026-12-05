package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71643a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f71645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f71650i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f71651j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f71652k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextColor f71653l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h0 f71654m;

    public k1(String str, String str2, String str3, String str4, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, in.swiggy.android.widget.griddishfirst.view.di.a aVar3, in.swiggy.android.widget.griddishfirst.view.di.a aVar4, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, TextColor textColor, TextColor textColor2, h0 h0Var) {
        textStyleV2.getClass();
        textStyleV3.getClass();
        textColor.getClass();
        textColor2.getClass();
        this.f71643a = str;
        this.b = str2;
        this.f71644c = str3;
        this.f71645d = str4;
        this.f71646e = aVar;
        this.f71647f = aVar2;
        this.f71648g = aVar3;
        this.f71649h = aVar4;
        this.f71650i = textStyleV2;
        this.f71651j = textStyleV3;
        this.f71652k = textColor;
        this.f71653l = textColor2;
        this.f71654m = h0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return Intrinsics.e(this.f71643a, k1Var.f71643a) && Intrinsics.e(this.b, k1Var.b) && Intrinsics.e(this.f71644c, k1Var.f71644c) && Intrinsics.e(this.f71645d, k1Var.f71645d) && this.f71646e.equals(k1Var.f71646e) && this.f71647f.equals(k1Var.f71647f) && this.f71648g.equals(k1Var.f71648g) && this.f71649h.equals(k1Var.f71649h) && this.f71650i == k1Var.f71650i && this.f71651j == k1Var.f71651j && this.f71652k == k1Var.f71652k && this.f71653l == k1Var.f71653l && this.f71654m.equals(k1Var.f71654m);
    }

    public final int hashCode() {
        String str = this.f71643a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f71644c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f71645d;
        return this.f71654m.hashCode() + com.swiggy.assure.v1.x0.c(this.f71653l, com.swiggy.assure.v1.x0.c(this.f71652k, com.swiggy.gandalf.widgets.v2.h.b(this.f71651j, com.swiggy.gandalf.widgets.v2.h.b(this.f71650i, com.swiggy.gandalf.widgets.v2.h.c(this.f71649h, com.swiggy.gandalf.widgets.v2.h.c(this.f71648g, com.swiggy.gandalf.widgets.v2.h.c(this.f71647f, com.swiggy.gandalf.widgets.v2.h.c(this.f71646e, (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GridSectionIntroUiModel(title=", this.f71643a, ", subtitle=", this.b, ", imageUrl=");
        androidx.compose.ui.unit.a.z(sbW, this.f71644c, ", backgroundImageUrl=", this.f71645d, ", widthDimension=");
        sbW.append(this.f71646e);
        sbW.append(", heightDimension=");
        sbW.append(this.f71647f);
        sbW.append(", imageWidthDimension=");
        sbW.append(this.f71648g);
        sbW.append(", imageHeightDimension=");
        sbW.append(this.f71649h);
        sbW.append(", titleTextStyle=");
        sbW.append(this.f71650i);
        sbW.append(", subtitleTextStyle=");
        sbW.append(this.f71651j);
        sbW.append(", titleTextColor=");
        com.swiggy.assure.v1.x0.B(sbW, this.f71652k, ", subtitleTextColor=", this.f71653l, ", padding=");
        sbW.append(this.f71654m);
        sbW.append(")");
        return sbW.toString();
    }
}
