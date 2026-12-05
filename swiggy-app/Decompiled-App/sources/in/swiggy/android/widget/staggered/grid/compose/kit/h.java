package in.swiggy.android.widget.staggered.grid.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f78705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f78706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f78707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextStyleV2 f78708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f78709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f78710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f78711j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f78712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextStyleV2 f78713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f78714m;
    public final d n;
    public final ArrayList o;
    public final float p;
    public final float q;
    public final float r;
    public final float s;
    public final float t;
    public final BusinessLine u;
    public final ThemeColorMode v;
    public final in.swiggy.android.widget.griddishfirst.view.di.a w;
    public final in.swiggy.android.widget.griddishfirst.view.di.a x;

    public h(String str, boolean z, String str2, TextColor textColor, TextStyleV2 textStyleV2, f fVar, String str3, String str4, TextColor textColor2, TextStyleV2 textStyleV3, String str5, d dVar, ArrayList arrayList, float f2, float f3, float f4, float f5, float f6, BusinessLine businessLine, ThemeColorMode themeColorMode) {
        k2 k2Var = new k2(1.0f);
        str.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        textColor2.getClass();
        textStyleV3.getClass();
        businessLine.getClass();
        themeColorMode.getClass();
        this.f78704c = str;
        this.f78705d = z;
        this.f78706e = str2;
        this.f78707f = textColor;
        this.f78708g = textStyleV2;
        this.f78709h = fVar;
        this.f78710i = str3;
        this.f78711j = str4;
        this.f78712k = textColor2;
        this.f78713l = textStyleV3;
        this.f78714m = str5;
        this.n = dVar;
        this.o = arrayList;
        this.p = f2;
        this.q = f3;
        this.r = f4;
        this.s = f5;
        this.t = f6;
        this.u = businessLine;
        this.v = themeColorMode;
        this.w = k2Var;
        this.x = l2.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f78704c, hVar.f78704c) && this.f78705d == hVar.f78705d && Intrinsics.e(this.f78706e, hVar.f78706e) && this.f78707f == hVar.f78707f && this.f78708g == hVar.f78708g && Intrinsics.e(this.f78709h, hVar.f78709h) && Intrinsics.e(this.f78710i, hVar.f78710i) && Intrinsics.e(this.f78711j, hVar.f78711j) && this.f78712k == hVar.f78712k && this.f78713l == hVar.f78713l && Intrinsics.e(this.f78714m, hVar.f78714m) && Intrinsics.e(this.n, hVar.n) && Intrinsics.e(this.o, hVar.o) && Float.compare(this.p, hVar.p) == 0 && Float.compare(this.q, hVar.q) == 0 && Float.compare(this.r, hVar.r) == 0 && Float.compare(this.s, hVar.s) == 0 && Float.compare(this.t, hVar.t) == 0 && this.u == hVar.u && this.v == hVar.v && Intrinsics.e(this.w, hVar.w) && Intrinsics.e(this.x, hVar.x);
    }

    public final int hashCode() {
        int iHashCode = (this.f78709h.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.f78708g, x0.c(this.f78707f, w.b(w.c(this.f78704c.hashCode() * 31, 31, this.f78705d), 31, this.f78706e), 31), 31)) * 31;
        String str = this.f78710i;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f78711j;
        int iB = com.swiggy.gandalf.widgets.v2.h.b(this.f78713l, x0.c(this.f78712k, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        String str3 = this.f78714m;
        int iHashCode3 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        d dVar = this.n;
        return this.x.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.w, (this.v.hashCode() + ((this.u.hashCode() + a1.c(this.t, a1.c(this.s, a1.c(this.r, a1.c(this.q, a1.c(this.p, androidx.activity.a.c(this.o, (iHashCode3 + (dVar != null ? dVar.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31)) * 31)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "staggered_grid";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.x;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78704c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.w;
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("StaggeredGridUiItem(id=", this.f78704c, ", showHeader=", this.f78705d, ", headerTitle=");
        o6.y(sbR, this.f78706e, ", headerTitleColor=", this.f78707f, ", headerTitleStyle=");
        sbR.append(this.f78708g);
        sbR.append(", headerPadding=");
        sbR.append(this.f78709h);
        sbR.append(", headerIconUrl=");
        androidx.compose.ui.unit.a.z(sbR, this.f78710i, ", headerSubtitle=", this.f78711j, ", headerSubtitleColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f78712k, this.f78713l, ", headerSubtitleStyle=", ", backgroundColorHex=", sbR);
        sbR.append(this.f78714m);
        sbR.append(", background=");
        sbR.append(this.n);
        sbR.append(", tiles=");
        sbR.append(this.o);
        sbR.append(", containerHorizontalPaddingDp=");
        sbR.append(this.p);
        sbR.append(", contentStartPaddingDp=");
        com.google.android.gms.internal.ads.a.x(sbR, this.q, ", contentTopPaddingDp=", this.r, ", contentEndPaddingDp=");
        com.google.android.gms.internal.ads.a.x(sbR, this.s, ", contentBottomPaddingDp=", this.t, ", businessLine=");
        sbR.append(this.u);
        sbR.append(", themeColorMode=");
        sbR.append(this.v);
        sbR.append(", widthDimension=");
        sbR.append(this.w);
        sbR.append(", heightDimension=");
        sbR.append(this.x);
        sbR.append(")");
        return sbR.toString();
    }
}
