package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7711a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7712c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7713d = u1.b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7714e = 0;

    public final void D0(long j2) {
        if (androidx.compose.ui.unit.m.b(this.f7712c, j2)) {
            return;
        }
        this.f7712c = j2;
        r0();
    }

    public final void F0(long j2) {
        if (androidx.compose.ui.unit.b.c(this.f7713d, j2)) {
            return;
        }
        this.f7713d = j2;
        r0();
    }

    public abstract int g0(a aVar);

    public int k0() {
        return (int) (this.f7712c & 4294967295L);
    }

    public Object m() {
        return null;
    }

    public int m0() {
        return (int) (this.f7712c >> 32);
    }

    public final void r0() {
        this.f7711a = kotlin.ranges.r.d((int) (this.f7712c >> 32), androidx.compose.ui.unit.b.k(this.f7713d), androidx.compose.ui.unit.b.i(this.f7713d));
        int iD = kotlin.ranges.r.d((int) (this.f7712c & 4294967295L), androidx.compose.ui.unit.b.j(this.f7713d), androidx.compose.ui.unit.b.h(this.f7713d));
        this.b = iD;
        int i2 = this.f7711a;
        long j2 = this.f7712c;
        this.f7714e = (((long) ((i2 - ((int) (j2 >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iD - ((int) (j2 & 4294967295L))) / 2)));
    }

    public void w0(long j2, float f2, androidx.compose.ui.graphics.layer.b bVar) {
        z0(j2, f2, null);
    }

    public abstract void z0(long j2, float f2, Function1 function1);
}
