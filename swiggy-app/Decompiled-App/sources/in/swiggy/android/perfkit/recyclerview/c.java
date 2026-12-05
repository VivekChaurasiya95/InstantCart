package in.swiggy.android.perfkit.recyclerview;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f62011a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f62012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f62013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f62014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f62015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f62016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f62017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f62018i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f62019j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f62020k;

    public c(int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f62011a = i2;
        this.b = str;
        this.f62012c = str2;
        this.f62013d = 0;
        this.f62014e = 0;
        this.f62015f = 0L;
        this.f62016g = 0L;
        this.f62017h = 0L;
        this.f62018i = 0L;
        this.f62019j = 0;
        this.f62020k = 0;
    }

    public final long a() {
        return this.f62016g;
    }

    public final long b() {
        return this.f62015f;
    }

    public final int c() {
        return this.f62014e;
    }

    public final int d() {
        return this.f62013d;
    }

    public final long e() {
        return this.f62018i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f62011a == cVar.f62011a && this.b.equals(cVar.b) && this.f62012c.equals(cVar.f62012c) && this.f62013d == cVar.f62013d && this.f62014e == cVar.f62014e && this.f62015f == cVar.f62015f && this.f62016g == cVar.f62016g && this.f62017h == cVar.f62017h && this.f62018i == cVar.f62018i && this.f62019j == cVar.f62019j && this.f62020k == cVar.f62020k;
    }

    public final long f() {
        return this.f62017h;
    }

    public final int g() {
        return this.f62020k;
    }

    public final int h() {
        return this.f62019j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f62020k) + l.b(this.f62019j, l.c(l.c(l.c(l.c(l.b(this.f62014e, l.b(this.f62013d, w.b(w.b(Integer.hashCode(this.f62011a) * 31, 31, this.b), 31, this.f62012c), 31), 31), 31, this.f62015f), 31, this.f62016g), 31, this.f62017h), 31, this.f62018i), 31);
    }

    public final void i(long j2) {
        this.f62016g = j2;
    }

    public final void j(long j2) {
        this.f62015f = j2;
    }

    public final void k(int i2) {
        this.f62014e = i2;
    }

    public final void l(int i2) {
        this.f62013d = i2;
    }

    public final void m(long j2) {
        this.f62018i = j2;
    }

    public final void n(long j2) {
        this.f62017h = j2;
    }

    public final void o(int i2) {
        this.f62020k = i2;
    }

    public final void p(int i2) {
        this.f62019j = i2;
    }

    public final String toString() {
        int i2 = this.f62013d;
        int i3 = this.f62014e;
        long j2 = this.f62015f;
        long j3 = this.f62016g;
        long j4 = this.f62017h;
        long j5 = this.f62018i;
        int i4 = this.f62019j;
        int i5 = this.f62020k;
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f62011a, "ViewHolderMetrics(layoutId=", ", screenName=", this.b, ", deepLink=");
        androidx.compose.ui.unit.a.y(sbN, this.f62012c, ", inflationCount=", i2, ", bindingCount=");
        sbN.append(i3);
        sbN.append(", avgInflationTime=");
        sbN.append(j2);
        l.C(j3, ", avgBindingTime=", ", maxInflationTime=", sbN);
        sbN.append(j4);
        l.C(j5, ", maxBindingTime=", ", reuseCount=", sbN);
        return androidx.compose.ui.unit.a.h(i4, i5, ", recycleCount=", ")", sbN);
    }
}
