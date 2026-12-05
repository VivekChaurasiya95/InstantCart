package in.swiggy.android.compose.search.result;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f36574a;
    public final androidx.compose.foundation.lazy.staggeredgrid.t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0 f36575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f36577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.filters.i0 f36578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.filters.i0 f36579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f36580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.filters.m f36581i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.overlays.p f36582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a0 f36583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.overlays.r f36584l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.overlays.q f36585m;
    public final in.swiggy.android.compose.mrocart.a n;

    public c0(List list, androidx.compose.foundation.lazy.staggeredgrid.t tVar, i0 i0Var, String str, Map map, in.swiggy.android.compose.search.result.filters.i0 i0Var2, in.swiggy.android.compose.search.result.filters.i0 i0Var3, boolean z, in.swiggy.android.commonapp.search.compose.result.filters.m mVar, in.swiggy.android.commonapp.search.compose.result.overlays.p pVar, a0 a0Var, in.swiggy.android.commonapp.search.compose.result.overlays.r rVar, in.swiggy.android.commonapp.search.compose.result.overlays.q qVar, in.swiggy.android.compose.mrocart.a aVar) {
        list.getClass();
        this.f36574a = list;
        this.b = tVar;
        this.f36575c = i0Var;
        this.f36576d = str;
        this.f36577e = map;
        this.f36578f = i0Var2;
        this.f36579g = i0Var3;
        this.f36580h = z;
        this.f36581i = mVar;
        this.f36582j = pVar;
        this.f36583k = a0Var;
        this.f36584l = rVar;
        this.f36585m = qVar;
        this.n = aVar;
    }

    public final in.swiggy.android.commonapp.search.compose.result.overlays.p a() {
        return this.f36582j;
    }

    public final in.swiggy.android.compose.mrocart.a b() {
        return this.n;
    }

    public final in.swiggy.android.commonapp.search.compose.result.overlays.q c() {
        return this.f36585m;
    }

    public final boolean d() {
        return this.f36580h;
    }

    public final androidx.compose.foundation.lazy.staggeredgrid.t e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.e(this.f36574a, c0Var.f36574a) && Intrinsics.e(this.b, c0Var.b) && Intrinsics.e(this.f36575c, c0Var.f36575c) && Intrinsics.e(this.f36576d, c0Var.f36576d) && Intrinsics.e(this.f36577e, c0Var.f36577e) && Intrinsics.e(this.f36578f, c0Var.f36578f) && Intrinsics.e(this.f36579g, c0Var.f36579g) && this.f36580h == c0Var.f36580h && Intrinsics.e(this.f36581i, c0Var.f36581i) && Intrinsics.e(this.f36582j, c0Var.f36582j) && Intrinsics.e(this.f36583k, c0Var.f36583k) && Intrinsics.e(this.f36584l, c0Var.f36584l) && Intrinsics.e(this.f36585m, c0Var.f36585m) && this.n.equals(c0Var.n);
    }

    public final Map f() {
        return this.f36577e;
    }

    public final in.swiggy.android.compose.search.result.filters.i0 g() {
        return this.f36578f;
    }

    public final a0 h() {
        return this.f36583k;
    }

    public final int hashCode() {
        int iHashCode = this.f36574a.hashCode() * 31;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar = this.b;
        int iHashCode2 = (iHashCode + (tVar == null ? 0 : tVar.hashCode())) * 31;
        i0 i0Var = this.f36575c;
        int iHashCode3 = (iHashCode2 + (i0Var == null ? 0 : i0Var.hashCode())) * 31;
        String str = this.f36576d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Map map = this.f36577e;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        in.swiggy.android.compose.search.result.filters.i0 i0Var2 = this.f36578f;
        int iHashCode6 = (iHashCode5 + (i0Var2 == null ? 0 : i0Var2.hashCode())) * 31;
        in.swiggy.android.compose.search.result.filters.i0 i0Var3 = this.f36579g;
        int iC = defpackage.w.c((iHashCode6 + (i0Var3 == null ? 0 : i0Var3.hashCode())) * 31, 31, this.f36580h);
        in.swiggy.android.commonapp.search.compose.result.filters.m mVar = this.f36581i;
        int iHashCode7 = (iC + (mVar == null ? 0 : mVar.hashCode())) * 31;
        in.swiggy.android.commonapp.search.compose.result.overlays.p pVar = this.f36582j;
        int iHashCode8 = (iHashCode7 + (pVar == null ? 0 : pVar.f31664a.hashCode())) * 31;
        a0 a0Var = this.f36583k;
        int iHashCode9 = (iHashCode8 + (a0Var == null ? 0 : a0Var.hashCode())) * 31;
        in.swiggy.android.commonapp.search.compose.result.overlays.r rVar = this.f36584l;
        int iHashCode10 = (iHashCode9 + (rVar == null ? 0 : rVar.hashCode())) * 31;
        in.swiggy.android.commonapp.search.compose.result.overlays.q qVar = this.f36585m;
        return this.n.hashCode() + ((iHashCode10 + (qVar != null ? qVar.hashCode() : 0)) * 31);
    }

    public final List i() {
        return this.f36574a;
    }

    public final in.swiggy.android.compose.search.result.filters.i0 j() {
        return this.f36579g;
    }

    public final String k() {
        return this.f36576d;
    }

    public final String toString() {
        return "SearchResultResponse(rows=" + this.f36574a + ", navigation=" + this.b + ", tabHighPriorityMetadata=" + this.f36575c + ", tabName=" + this.f36576d + ", navigationMetaMap=" + this.f36577e + ", primaryFilters=" + this.f36578f + ", secondaryFilters=" + this.f36579g + ", hideTabsFromPrimaryFilters=" + this.f36580h + ", smartFilterIntroduction=" + this.f36581i + ", backToTopConfig=" + this.f36582j + ", redirection=" + this.f36583k + ", nextQueryPrediction=" + this.f36584l + ", categories=" + this.f36585m + ", cartCroutonBanner=" + this.n + ")";
    }
}
