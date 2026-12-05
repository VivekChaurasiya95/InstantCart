package in.swiggy.android.widget.presearchquery.compose;

import androidx.appcompat.widget.a1;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PreSearchQueryPresentation f76157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f76158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f76159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PreSearchQueryTitleStyle f76160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f76161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f76162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f76163j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f76164k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f76165l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f76166m;
    public final boolean n;
    public final float o;
    public final float p;
    public final PreSearchQueryWidgetBackground q;
    public final Integer r;
    public final String s;
    public final Integer t;
    public final long u;

    public d0(String str, PreSearchQueryPresentation preSearchQueryPresentation, o oVar, String str2, PreSearchQueryTitleStyle preSearchQueryTitleStyle, kotlinx.collections.immutable.b bVar, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, float f2, float f3, PreSearchQueryWidgetBackground preSearchQueryWidgetBackground, Integer num, String str3, Integer num2, long j2) {
        str.getClass();
        preSearchQueryPresentation.getClass();
        oVar.getClass();
        preSearchQueryTitleStyle.getClass();
        bVar.getClass();
        preSearchQueryWidgetBackground.getClass();
        this.f76156c = str;
        this.f76157d = preSearchQueryPresentation;
        this.f76158e = oVar;
        this.f76159f = str2;
        this.f76160g = preSearchQueryTitleStyle;
        this.f76161h = bVar;
        this.f76162i = i2;
        this.f76163j = i3;
        this.f76164k = z;
        this.f76165l = z2;
        this.f76166m = z3;
        this.n = z4;
        this.o = f2;
        this.p = f3;
        this.q = preSearchQueryWidgetBackground;
        this.r = num;
        this.s = str3;
        this.t = num2;
        this.u = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.f76156c, d0Var.f76156c) && this.f76157d == d0Var.f76157d && Intrinsics.e(this.f76158e, d0Var.f76158e) && Intrinsics.e(this.f76159f, d0Var.f76159f) && this.f76160g == d0Var.f76160g && Intrinsics.e(this.f76161h, d0Var.f76161h) && this.f76162i == d0Var.f76162i && this.f76163j == d0Var.f76163j && this.f76164k == d0Var.f76164k && this.f76165l == d0Var.f76165l && this.f76166m == d0Var.f76166m && this.n == d0Var.n && Float.compare(this.o, d0Var.o) == 0 && Float.compare(this.p, d0Var.p) == 0 && this.q == d0Var.q && Intrinsics.e(this.r, d0Var.r) && Intrinsics.e(this.s, d0Var.s) && Intrinsics.e(this.t, d0Var.t) && this.u == d0Var.u;
    }

    public final int hashCode() {
        int iHashCode = (this.f76158e.f76228a.hashCode() + ((this.f76157d.hashCode() + (this.f76156c.hashCode() * 31)) * 31)) * 31;
        String str = this.f76159f;
        int iHashCode2 = (this.q.hashCode() + a1.c(this.p, a1.c(this.o, defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f76163j, androidx.camera.camera2.internal.l.b(this.f76162i, (this.f76161h.hashCode() + ((this.f76160g.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31), 31), 31, this.f76164k), 31, this.f76165l), 31, this.f76166m), 31, this.n), 31), 31)) * 31;
        Integer num = this.r;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.s;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.t;
        return Long.hashCode(this.u) + ((iHashCode4 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "pre_search_query_widget";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return l2.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76156c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PreSearchQueryWidgetUiItem(id=");
        sb.append(this.f76156c);
        sb.append(", presentation=");
        sb.append(this.f76157d);
        sb.append(", title=");
        sb.append(this.f76158e);
        sb.append(", titleContentDescription=");
        sb.append(this.f76159f);
        sb.append(", titleStyle=");
        sb.append(this.f76160g);
        sb.append(", items=");
        sb.append(this.f76161h);
        sb.append(", maximumLines=");
        androidx.camera.camera2.internal.l.B(this.f76162i, this.f76163j, ", scrollableRows=", ", useRecentSquirclePills=", sb);
        com.airbnb.lottie.compose.a.A(sb, this.f76164k, ", visible=", this.f76165l, ", showBottomDivider=");
        com.airbnb.lottie.compose.a.A(sb, this.f76166m, ", showTitleDivider=", this.n, ", titleTopPaddingDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.o, ", contentBottomPaddingDp=", this.p, ", background=");
        sb.append(this.q);
        sb.append(", rowCount=");
        sb.append(this.r);
        sb.append(", leadingIconUrl=");
        androidx.activity.a.y(this.t, this.s, ", leadingIconResourceId=", ", bindInstanceId=", sb);
        return defpackage.w.i(this.u, ")", sb);
    }
}
