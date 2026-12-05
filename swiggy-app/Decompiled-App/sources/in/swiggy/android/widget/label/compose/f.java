package in.swiggy.android.widget.label.compose;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.firebase.messaging.Constants;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends c2 {
    public final boolean A;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BusinessLine f74568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f74569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f74570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextStyle f74571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextStyle f74572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f74573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextColor f74574j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f74575k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f74576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LabelHorizontalPlacement f74577m;
    public final d n;
    public final d o;
    public final b p;
    public final c q;
    public final c r;
    public final float s;
    public final float t;
    public final int u;
    public final boolean v;
    public final String w;
    public final float x;
    public final boolean y;
    public final TextColor z;

    public f(String str, BusinessLine businessLine, kotlinx.collections.immutable.implementations.immutableList.a aVar, String str2, TextStyle textStyle, TextStyle textStyle2, boolean z, TextColor textColor, TextColor textColor2, boolean z2, LabelHorizontalPlacement labelHorizontalPlacement, d dVar, d dVar2, c cVar, c cVar2, float f2, float f3, int i2, boolean z3, String str3, float f4, boolean z4, TextColor textColor3, boolean z5) {
        businessLine.getClass();
        aVar.getClass();
        str2.getClass();
        textStyle2.getClass();
        textColor.getClass();
        textColor2.getClass();
        labelHorizontalPlacement.getClass();
        textColor3.getClass();
        this.f74567c = str;
        this.f74568d = businessLine;
        this.f74569e = aVar;
        this.f74570f = str2;
        this.f74571g = textStyle;
        this.f74572h = textStyle2;
        this.f74573i = z;
        this.f74574j = textColor;
        this.f74575k = textColor2;
        this.f74576l = z2;
        this.f74577m = labelHorizontalPlacement;
        this.n = dVar;
        this.o = dVar2;
        this.p = b.f74562a;
        this.q = cVar;
        this.r = cVar2;
        this.s = f2;
        this.t = f3;
        this.u = i2;
        this.v = z3;
        this.w = str3;
        this.x = f4;
        this.y = z4;
        this.z = textColor3;
        this.A = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f74567c, fVar.f74567c) && this.f74568d == fVar.f74568d && Intrinsics.e(this.f74569e, fVar.f74569e) && Intrinsics.e(this.f74570f, fVar.f74570f) && this.f74571g == fVar.f74571g && this.f74572h == fVar.f74572h && this.f74573i == fVar.f74573i && this.f74574j == fVar.f74574j && this.f74575k == fVar.f74575k && this.f74576l == fVar.f74576l && this.f74577m == fVar.f74577m && Intrinsics.e(this.n, fVar.n) && Intrinsics.e(this.o, fVar.o) && Intrinsics.e(this.p, fVar.p) && Intrinsics.e(this.q, fVar.q) && Intrinsics.e(this.r, fVar.r) && Float.compare(this.s, fVar.s) == 0 && Float.compare(this.t, fVar.t) == 0 && this.u == fVar.u && this.v == fVar.v && Intrinsics.e(this.w, fVar.w) && Float.compare(this.x, fVar.x) == 0 && this.y == fVar.y && this.z == fVar.z && this.A == fVar.A;
    }

    public final int hashCode() {
        int iHashCode = (this.o.hashCode() + ((this.n.hashCode() + ((this.f74577m.hashCode() + w.c(x0.c(this.f74575k, x0.c(this.f74574j, w.c((this.f74572h.hashCode() + ((this.f74571g.hashCode() + w.b((this.f74569e.hashCode() + ((this.f74568d.hashCode() + (this.f74567c.hashCode() * 31)) * 31)) * 31, 31, this.f74570f)) * 31)) * 31, 31, this.f74573i), 31), 31), 31, this.f74576l)) * 31)) * 31)) * 31;
        this.p.getClass();
        int iC = w.c(l.b(this.u, a1.c(this.t, a1.c(this.s, (this.r.hashCode() + ((this.q.hashCode() + ((794830243 + iHashCode) * 31)) * 31)) * 31, 31), 31), 31), 31, this.v);
        String str = this.w;
        return Boolean.hashCode(this.A) + x0.c(this.z, w.c(a1.c(this.x, (iC + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.y), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return Constants.ScionAnalytics.PARAM_LABEL;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return l2.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f74567c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LabelUiItem(id=");
        sb.append(this.f74567c);
        sb.append(", businessLine=");
        sb.append(this.f74568d);
        sb.append(", segments=");
        sb.append(this.f74569e);
        sb.append(", rawContentDescription=");
        sb.append(this.f74570f);
        sb.append(", normalTextStyle=");
        sb.append(this.f74571g);
        sb.append(", emphasizedTextStyle=");
        sb.append(this.f74572h);
        sb.append(", allCaps=");
        sb.append(this.f74573i);
        sb.append(", normalTextColor=");
        sb.append(this.f74574j);
        sb.append(", emphasizedTextColor=");
        sb.append(this.f74575k);
        sb.append(", underlineEmphasizedText=");
        sb.append(this.f74576l);
        sb.append(", placement=");
        sb.append(this.f74577m);
        sb.append(", margin=");
        sb.append(this.n);
        sb.append(", padding=");
        sb.append(this.o);
        sb.append(", containerBackground=");
        sb.append(this.p);
        sb.append(", labelBackground=");
        sb.append(this.q);
        sb.append(", borderColor=");
        sb.append(this.r);
        sb.append(", borderWidthDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.s, ", borderRadiusDp=", this.t, ", maxLines=");
        com.swiggy.gandalf.widgets.v2.h.B(sb, this.u, ", showDivider=", this.v, ", leadingIconId=");
        sb.append(this.w);
        sb.append(", leadingIconSizeDp=");
        sb.append(this.x);
        sb.append(", showLeadingDivider=");
        sb.append(this.y);
        sb.append(", leadingDividerColor=");
        sb.append(this.z);
        sb.append(", hasOpenAccessibilityAction=");
        return w.q(sb, this.A, ")");
    }
}
