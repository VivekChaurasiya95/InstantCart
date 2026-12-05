package in.swiggy.android.widget.animated.carousel.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends c2 {
    public final q0 A;
    public final q0 B;
    public final q0 C;
    public final in.swiggy.android.widget.griddishfirst.view.di.a D;
    public final in.swiggy.android.widget.griddishfirst.view.di.a E;
    public final ThemeColorMode F;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f68910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f68911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f68912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f68913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p f68914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f68915i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p f68916j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p f68917k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f68918l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f68919m;
    public final float n;
    public final float o;
    public final float p;
    public final float q;
    public final float r;
    public final boolean s;
    public final long t;
    public final long u;
    public final long v;
    public final int w;
    public final boolean x;
    public final o y;
    public final ThemeColorMode z;

    public n(String str, String str2, String str3, String str4, ArrayList arrayList, p pVar, p pVar2, p pVar3, p pVar4, float f2, float f3, float f4, float f5, boolean z, long j2, long j3, long j4, int i2, boolean z2, o oVar, ThemeColorMode themeColorMode, q0 q0Var, q0 q0Var2, q0 q0Var3) {
        k2 k2Var = new k2(1.0f);
        ThemeColorMode themeColorMode2 = ThemeColorMode.GourmetDark;
        themeColorMode.getClass();
        themeColorMode2.getClass();
        this.f68909c = str;
        this.f68910d = str2;
        this.f68911e = str3;
        this.f68912f = str4;
        this.f68913g = arrayList;
        this.f68914h = pVar;
        this.f68915i = pVar2;
        this.f68916j = pVar3;
        this.f68917k = pVar4;
        this.f68918l = f2;
        this.f68919m = f3;
        this.n = 4.0f;
        this.o = f4;
        this.p = f5;
        this.q = 45.0f;
        this.r = 6.0f;
        this.s = z;
        this.t = j2;
        this.u = j3;
        this.v = j4;
        this.w = i2;
        this.x = z2;
        this.y = oVar;
        this.z = themeColorMode;
        this.A = q0Var;
        this.B = q0Var2;
        this.C = q0Var3;
        this.D = k2Var;
        this.E = l2.b;
        this.F = themeColorMode2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f68909c, nVar.f68909c) && Intrinsics.e(this.f68910d, nVar.f68910d) && Intrinsics.e(this.f68911e, nVar.f68911e) && Intrinsics.e(this.f68912f, nVar.f68912f) && Intrinsics.e(this.f68913g, nVar.f68913g) && Intrinsics.e(this.f68914h, nVar.f68914h) && Intrinsics.e(this.f68915i, nVar.f68915i) && Intrinsics.e(this.f68916j, nVar.f68916j) && Intrinsics.e(this.f68917k, nVar.f68917k) && Float.compare(this.f68918l, nVar.f68918l) == 0 && Float.compare(this.f68919m, nVar.f68919m) == 0 && Float.compare(this.n, nVar.n) == 0 && Float.compare(this.o, nVar.o) == 0 && Float.compare(this.p, nVar.p) == 0 && Float.compare(this.q, nVar.q) == 0 && Float.compare(this.r, nVar.r) == 0 && this.s == nVar.s && this.t == nVar.t && this.u == nVar.u && this.v == nVar.v && this.w == nVar.w && this.x == nVar.x && Intrinsics.e(this.y, nVar.y) && this.z == nVar.z && Intrinsics.e(this.A, nVar.A) && Intrinsics.e(this.B, nVar.B) && Intrinsics.e(this.C, nVar.C) && Intrinsics.e(this.D, nVar.D) && Intrinsics.e(this.E, nVar.E) && this.F == nVar.F;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f68909c.hashCode() * 31, 31, this.f68910d), 31, this.f68911e);
        String str = this.f68912f;
        int iC = w.c(androidx.camera.camera2.internal.l.b(this.w, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(w.c(a1.c(this.r, a1.c(this.q, a1.c(this.p, a1.c(this.o, a1.c(this.n, a1.c(this.f68919m, a1.c(this.f68918l, (this.f68917k.hashCode() + ((this.f68916j.hashCode() + ((this.f68915i.hashCode() + ((this.f68914h.hashCode() + androidx.activity.a.c(this.f68913g, (iB + (str == null ? 0 : str.hashCode())) * 31, 31)) * 31)) * 31)) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.s), 31, this.t), 31, this.u), 31, this.v), 31), 31, this.x);
        o oVar = this.y;
        return this.F.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.E, com.swiggy.gandalf.widgets.v2.h.c(this.D, (this.C.hashCode() + ((this.B.hashCode() + ((this.A.hashCode() + ((this.z.hashCode() + ((iC + (oVar != null ? oVar.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.E;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f68909c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.D;
    }

    public final String toString() {
        StringBuilder sbW = w.w("AnimatedCarouselUiItem(id=", this.f68909c, ", title=", this.f68910d, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f68911e, ", backgroundImageUrl=", this.f68912f, ", pages=");
        sbW.append(this.f68913g);
        sbW.append(", headerPadding=");
        sbW.append(this.f68914h);
        sbW.append(", widgetPadding=");
        sbW.append(this.f68915i);
        sbW.append(", containerPadding=");
        sbW.append(this.f68916j);
        sbW.append(", indicatorPadding=");
        sbW.append(this.f68917k);
        sbW.append(", itemWidthFraction=");
        sbW.append(this.f68918l);
        sbW.append(", itemHeightToWidthRatio=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f68919m, ", itemCornerRadiusDp=", this.n, ", itemTopMarginDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.o, ", itemBottomMarginDp=", this.p, ", leadingContentPaddingDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.q, ", pagerEndMarginDp=", this.r, ", autoScrollEnabled=");
        sbW.append(this.s);
        sbW.append(", autoScrollDurationMillis=");
        sbW.append(this.t);
        androidx.camera.camera2.internal.l.C(this.u, ", autoScrollStartDelayMillis=", ", autoScrollResetDurationMillis=", sbW);
        sbW.append(this.v);
        sbW.append(", autoScrollFrequencyCap=");
        sbW.append(this.w);
        sbW.append(", useSlideTransformer=");
        sbW.append(this.x);
        sbW.append(", dotIndicator=");
        sbW.append(this.y);
        sbW.append(", themeColorMode=");
        sbW.append(this.z);
        sbW.append(", isMuted=");
        sbW.append(this.A);
        sbW.append(", quantities=");
        sbW.append(this.B);
        sbW.append(", stopAutoScroll=");
        sbW.append(this.C);
        sbW.append(", widthDimension=");
        sbW.append(this.D);
        sbW.append(", heightDimension=");
        sbW.append(this.E);
        sbW.append(", buttonTheme=");
        sbW.append(this.F);
        sbW.append(")");
        return sbW.toString();
    }
}
