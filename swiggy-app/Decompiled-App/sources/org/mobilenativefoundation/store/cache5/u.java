package org.mobilenativefoundation.store.cache5;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class u {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final in.swiggy.dls.do_component_kit.offerwidget.v2.c f90417j = new in.swiggy.dls.do_component_kit.offerwidget.v2.c(0, 11);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f90418k = new f();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final e f90419l = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f90420a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final coil.network.b[] f90421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f90422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function2 f90423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f90424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f90425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f90426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f90427i;

    public u(a aVar) {
        long j2 = aVar.b;
        kotlin.time.f.b.getClass();
        long j3 = (kotlin.time.f.d(j2, 0L) || kotlin.time.f.d(aVar.f90390c, 0L)) ? 0L : aVar.f90389a;
        this.f90422d = j3;
        char c2 = 2;
        in.swiggy.dls.do_component_kit.offerwidget.v2.c cVar = f90417j;
        kotlin.jvm.internal.u.m(2, cVar);
        this.f90423e = cVar;
        long j4 = aVar.b;
        long j5 = kotlin.time.f.f87576c;
        this.f90424f = kotlin.time.f.f(kotlin.time.f.d(j4, j5) ? 0L : aVar.b);
        this.f90425g = kotlin.time.f.f(kotlin.time.f.d(aVar.f90390c, j5) ? 0L : aVar.f90390c);
        this.f90426h = (d() || c()) ? v.f90428a : new kotlinx.datetime.v(25);
        h[] hVarArr = h.f90399a;
        int i2 = 0;
        int i3 = 1;
        char c3 = (e() || c()) ? (char) 1 : (char) 0;
        if (!d() && !d()) {
            c2 = 0;
        }
        this.f90427i = h.f90399a[c3 | c2];
        int iMin = b() ? Math.min(16, (int) j3) : 16;
        int i4 = 0;
        int i5 = 1;
        while (i5 < 4 && (!b() || i5 * 20 <= this.f90422d)) {
            i4++;
            i5 <<= 1;
        }
        this.b = 32 - i4;
        this.f90420a = i5 - 1;
        this.f90421c = new coil.network.b[i5];
        int i6 = iMin / i5;
        while (i3 < (i6 * i5 < iMin ? i6 + 1 : i6)) {
            i3 <<= 1;
        }
        if (!b()) {
            int length = this.f90421c.length;
            while (i2 < length) {
                this.f90421c[i2] = new coil.network.b(this, i3, -1L);
                i2++;
            }
            return;
        }
        long j6 = this.f90422d;
        long j7 = i5;
        long j8 = (j6 / j7) + 1;
        long j9 = j6 % j7;
        int length2 = this.f90421c.length;
        while (i2 < length2) {
            if (i2 == j9) {
                j8--;
            }
            this.f90421c[i2] = new coil.network.b(this, i3, j8);
            i2++;
        }
    }

    public static final boolean a(u uVar, m mVar, long j2) {
        if (!uVar.c() || j2 - mVar.n() < uVar.f90424f) {
            return uVar.d() && j2 - mVar.j() >= uVar.f90425g;
        }
        return true;
    }

    public static int f(Object obj) {
        int iHashCode = obj.hashCode();
        int i2 = iHashCode + ((iHashCode << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = (i5 << 2) + (i5 << 14) + i5;
        return (i6 >>> 16) ^ i6;
    }

    public final boolean b() {
        return this.f90422d >= 0;
    }

    public final boolean c() {
        return this.f90424f > 0;
    }

    public final boolean d() {
        return this.f90425g > 0;
    }

    public final boolean e() {
        return c() || b();
    }
}
