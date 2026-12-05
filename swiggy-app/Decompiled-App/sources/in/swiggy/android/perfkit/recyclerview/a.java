package in.swiggy.android.perfkit.recyclerview;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f61998a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f62000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f62001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f62002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f62003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f62004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f62005i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f62006j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f62007k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f62008l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f62009m;

    public a(String str, String str2, int i2, String str3, boolean z) {
        str = (i2 & 1) != 0 ? "" : str;
        str2 = (i2 & 2) != 0 ? "" : str2;
        str3 = (4194304 & i2) != 0 ? "Unknown" : str3;
        z = (i2 & 8388608) != 0 ? false : z;
        str.getClass();
        str2.getClass();
        this.f61998a = str;
        this.b = str2;
        this.f61999c = 0;
        this.f62000d = 0;
        this.f62001e = 0L;
        this.f62002f = 0L;
        this.f62003g = 0;
        this.f62004h = 0;
        this.f62005i = 0;
        this.f62006j = 0;
        this.f62007k = 0;
        this.f62008l = str3;
        this.f62009m = z;
    }

    public final String a() {
        return this.f62008l;
    }

    public final int b() {
        return this.f62005i;
    }

    public final int c() {
        return this.f62004h;
    }

    public final int d() {
        return this.f62007k;
    }

    public final int e() {
        return this.f62006j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f61998a, aVar.f61998a) && Intrinsics.e(this.b, aVar.b) && this.f61999c == aVar.f61999c && this.f62000d == aVar.f62000d && this.f62001e == aVar.f62001e && this.f62002f == aVar.f62002f && this.f62003g == aVar.f62003g && this.f62004h == aVar.f62004h && this.f62005i == aVar.f62005i && this.f62006j == aVar.f62006j && this.f62007k == aVar.f62007k && this.f62008l.equals(aVar.f62008l) && this.f62009m == aVar.f62009m;
    }

    public final long f() {
        return this.f62002f;
    }

    public final int g() {
        return this.f62000d;
    }

    public final long h() {
        return this.f62001e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f62009m) + w.b(l.b(this.f62007k, l.b(this.f62006j, l.b(0, l.b(0, l.b(0, l.b(this.f62005i, l.b(0, l.b(this.f62004h, l.b(this.f62003g, l.b(0, l.b(0, l.b(0, l.b(0, l.b(0, l.c(l.c(l.c(l.c(l.b(this.f62000d, l.b(this.f61999c, w.b(this.f61998a.hashCode() * 31, 31, this.b), 31), 31), 31, this.f62001e), 31, this.f62002f), 31, 0L), 31, 0L), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.f62008l);
    }

    public final int i() {
        return this.f61999c;
    }

    public final int j() {
        return this.f62003g;
    }

    public final boolean k() {
        return this.f62009m;
    }

    public final void l(String str) {
        this.f62008l = str;
    }

    public final void m(String str) {
        str.getClass();
        this.b = str;
    }

    public final void n(int i2) {
        this.f62005i = i2;
    }

    public final void o(int i2) {
        this.f62004h = i2;
    }

    public final void p(int i2) {
        this.f62007k = i2;
    }

    public final void q(int i2) {
        this.f62006j = i2;
    }

    public final void r(String str) {
        str.getClass();
        this.f61998a = str;
    }

    public final void s(long j2) {
        this.f62002f = j2;
    }

    public final void t(int i2) {
        this.f62000d = i2;
    }

    public final String toString() {
        String str = this.f61998a;
        String str2 = this.b;
        int i2 = this.f61999c;
        int i3 = this.f62000d;
        long j2 = this.f62001e;
        long j3 = this.f62002f;
        int i4 = this.f62003g;
        int i5 = this.f62004h;
        int i6 = this.f62005i;
        int i7 = this.f62006j;
        int i8 = this.f62007k;
        String str3 = this.f62008l;
        boolean z = this.f62009m;
        StringBuilder sbW = w.w("RecyclerViewMetrics(screenName=", str, ", deepLink=", str2, ", totalInflations=");
        l.B(i2, i3, ", totalBindings=", ", totalInflationTime=", sbW);
        sbW.append(j2);
        l.C(j3, ", totalBindingTime=", ", maxInflationTime=0, maxBindingTime=0, cacheHits=0, cacheMisses=0, viewHolderReuses=0, viewHolderCreations=0, scrollJankEvents=0, totalItems=", sbW);
        l.B(i4, i5, ", itemsInflated=", ", itemsReused=0, itemsBound=", sbW);
        l.B(i6, i7, ", initialLoadItems=0, scrollCacheHits=0, scrollCacheMisses=0, precacheRequests=", ", precacheHits=", sbW);
        androidx.compose.ui.unit.a.x(sbW, i8, ", adapterType=", str3, ", isUsingThemeableAdapter=");
        return w.q(sbW, z, ")");
    }

    public final void u(long j2) {
        this.f62001e = j2;
    }

    public final void v(int i2) {
        this.f61999c = i2;
    }

    public final void w(int i2) {
        this.f62003g = i2;
    }

    public final void x(boolean z) {
        this.f62009m = z;
    }
}
