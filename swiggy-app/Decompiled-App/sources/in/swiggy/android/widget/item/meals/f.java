package in.swiggy.android.widget.item.meals;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThemeType f74530a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f74532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.jvm.functions.d f74534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f74535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f74536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f74537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f74538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f74539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f74540l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final BusinessLine f74541m;
    public final int n;
    public final int o;
    public final Map p;
    public final GridItemOrdering q;
    public final Function0 r;
    public final CTA s;
    public final in.swiggy.android.cartkit.interfaces.a t;
    public final String u;
    public final String v;
    public final Map w;

    public f(ThemeType themeType, int i2, int i3, String str, String str2, kotlin.jvm.functions.d dVar, String str3, int i4, int i5, boolean z, String str4, String str5, BusinessLine businessLine, int i6, int i7, Map map, GridItemOrdering gridItemOrdering, Function0 function0, CTA cta, in.swiggy.android.cartkit.interfaces.a aVar, String str6, String str7, Map map2) {
        themeType.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        businessLine.getClass();
        str7.getClass();
        map2.getClass();
        this.f74530a = themeType;
        this.b = i2;
        this.f74531c = i3;
        this.f74532d = str;
        this.f74533e = str2;
        this.f74534f = dVar;
        this.f74535g = str3;
        this.f74536h = i4;
        this.f74537i = i5;
        this.f74538j = z;
        this.f74539k = str4;
        this.f74540l = str5;
        this.f74541m = businessLine;
        this.n = i6;
        this.o = i7;
        this.p = map;
        this.q = gridItemOrdering;
        this.r = function0;
        this.s = cta;
        this.t = aVar;
        this.u = str6;
        this.v = str7;
        this.w = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f74530a == fVar.f74530a && this.b == fVar.b && this.f74531c == fVar.f74531c && Intrinsics.e(this.f74532d, fVar.f74532d) && Intrinsics.e(this.f74533e, fVar.f74533e) && this.f74534f.equals(fVar.f74534f) && Intrinsics.e(this.f74535g, fVar.f74535g) && this.f74536h == fVar.f74536h && this.f74537i == fVar.f74537i && this.f74538j == fVar.f74538j && this.f74539k.equals(fVar.f74539k) && Intrinsics.e(this.f74540l, fVar.f74540l) && this.f74541m == fVar.f74541m && this.n == fVar.n && this.o == fVar.o && Intrinsics.e(this.p, fVar.p) && this.q == fVar.q && Intrinsics.e(this.r, fVar.r) && this.s.equals(fVar.s) && Intrinsics.e(this.t, fVar.t) && this.u.equals(fVar.u) && Intrinsics.e(this.v, fVar.v) && Intrinsics.e(this.w, fVar.w);
    }

    public final int hashCode() {
        int iB = w.b(w.c(l.b(this.f74537i, l.b(this.f74536h, w.b((this.f74534f.hashCode() + w.b(w.b(l.b(this.f74531c, l.b(this.b, this.f74530a.hashCode() * 31, 31), 31), 31, this.f74532d), 31, this.f74533e)) * 31, 31, this.f74535g), 31), 31), 31, this.f74538j), 31, this.f74539k);
        String str = this.f74540l;
        int iB2 = l.b(this.o, l.b(this.n, (this.f74541m.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31), 31);
        Map map = this.p;
        int iHashCode = (iB2 + (map == null ? 0 : map.hashCode())) * 31;
        GridItemOrdering gridItemOrdering = this.q;
        int iHashCode2 = (iHashCode + (gridItemOrdering == null ? 0 : gridItemOrdering.hashCode())) * 31;
        Function0 function0 = this.r;
        int iHashCode3 = (this.s.hashCode() + ((iHashCode2 + (function0 == null ? 0 : function0.hashCode())) * 31)) * 31;
        in.swiggy.android.cartkit.interfaces.a aVar = this.t;
        return this.w.hashCode() + w.b(w.b((iHashCode3 + (aVar != null ? aVar.hashCode() : 0)) * 31, 31, this.u), 31, this.v);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MealItemViewModelParams(dlsThemeType=");
        sb.append(this.f74530a);
        sb.append(", widthPx=");
        sb.append(this.b);
        sb.append(", heightPx=");
        androidx.compose.ui.unit.a.x(sb, this.f74531c, ", widgetId=", this.f74532d, ", screenName=");
        sb.append(this.f74533e);
        sb.append(", cta=");
        sb.append(this.f74534f);
        sb.append(", source=");
        androidx.compose.ui.unit.a.y(sb, this.f74535g, ", verticalPosition=", this.f74536h, ", position=");
        com.swiggy.gandalf.widgets.v2.h.B(sb, this.f74537i, ", cpvImpressionEnabled=", this.f74538j, ", requestId=");
        androidx.compose.ui.unit.a.z(sb, this.f74539k, ", orderId=", this.f74540l, ", businessLine=");
        sb.append(this.f74541m);
        sb.append(", numColumns=");
        sb.append(this.n);
        sb.append(", numRows=");
        sb.append(this.o);
        sb.append(", parentAnalyticsParams=");
        sb.append(this.p);
        sb.append(", itemOrdering=");
        sb.append(this.q);
        sb.append(", parentData=");
        sb.append(this.r);
        sb.append(", collectionCta=");
        sb.append(this.s);
        sb.append(", cartCommunicationService=");
        sb.append(this.t);
        sb.append(", collectionId=");
        androidx.compose.ui.unit.a.z(sb, this.u, ", categoryName=", this.v, ", analyticsExtras=");
        return a1.n(sb, this.w, ")");
    }
}
