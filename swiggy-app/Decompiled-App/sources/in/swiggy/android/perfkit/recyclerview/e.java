package in.swiggy.android.perfkit.recyclerview;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62022a = 0;
    public long b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f62023c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f62024d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f62025e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f62026f = 0;

    public final int a() {
        return this.f62024d;
    }

    public final int b() {
        return this.f62022a;
    }

    public final long c() {
        return this.f62026f;
    }

    public final long d() {
        return this.f62023c;
    }

    public final long e() {
        return this.f62025e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f62022a == eVar.f62022a && this.b == eVar.b && this.f62023c == eVar.f62023c && this.f62024d == eVar.f62024d && this.f62025e == eVar.f62025e && this.f62026f == eVar.f62026f;
    }

    public final long f() {
        return this.b;
    }

    public final void g(int i2) {
        this.f62024d = i2;
    }

    public final void h(int i2) {
        this.f62022a = i2;
    }

    public final int hashCode() {
        return Long.hashCode(this.f62026f) + l.c(l.b(this.f62024d, l.c(l.c(Integer.hashCode(this.f62022a) * 31, 31, this.b), 31, this.f62023c), 31), 31, this.f62025e);
    }

    public final void i(long j2) {
        this.f62026f = j2;
    }

    public final void j(long j2) {
        this.f62023c = j2;
    }

    public final void k(long j2) {
        this.f62025e = j2;
    }

    public final void l(long j2) {
        this.b = j2;
    }

    public final String toString() {
        int i2 = this.f62022a;
        long j2 = this.b;
        long j3 = this.f62023c;
        int i3 = this.f62024d;
        long j4 = this.f62025e;
        long j5 = this.f62026f;
        StringBuilder sb = new StringBuilder("WidgetTimingMetrics(inflationCount=");
        sb.append(i2);
        sb.append(", totalInflationTimeNanos=");
        sb.append(j2);
        l.C(j3, ", maxInflationTimeNanos=", ", bindingCount=", sb);
        sb.append(i3);
        sb.append(", totalBindingTimeNanos=");
        sb.append(j4);
        return androidx.compose.ui.unit.a.k(j5, ", maxBindingTimeNanos=", ")", sb);
    }
}
