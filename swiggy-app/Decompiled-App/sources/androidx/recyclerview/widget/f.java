package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11442a = 0;
    public f b;

    public final void a(int i2) {
        if (i2 < 64) {
            this.f11442a &= ~(1 << i2);
            return;
        }
        f fVar = this.b;
        if (fVar != null) {
            fVar.a(i2 - 64);
        }
    }

    public final int b(int i2) {
        f fVar = this.b;
        if (fVar == null) {
            long j2 = this.f11442a;
            return i2 >= 64 ? Long.bitCount(j2) : Long.bitCount(((1 << i2) - 1) & j2);
        }
        if (i2 < 64) {
            return Long.bitCount(((1 << i2) - 1) & this.f11442a);
        }
        return Long.bitCount(this.f11442a) + fVar.b(i2 - 64);
    }

    public final void c() {
        if (this.b == null) {
            this.b = new f();
        }
    }

    public final boolean d(int i2) {
        if (i2 < 64) {
            return ((1 << i2) & this.f11442a) != 0;
        }
        c();
        return this.b.d(i2 - 64);
    }

    public final void e(int i2, boolean z) {
        if (i2 >= 64) {
            c();
            this.b.e(i2 - 64, z);
            return;
        }
        long j2 = this.f11442a;
        boolean z2 = (Long.MIN_VALUE & j2) != 0;
        long j3 = (1 << i2) - 1;
        this.f11442a = ((j2 & (~j3)) << 1) | (j2 & j3);
        if (z) {
            h(i2);
        } else {
            a(i2);
        }
        if (z2 || this.b != null) {
            c();
            this.b.e(0, z2);
        }
    }

    public final boolean f(int i2) {
        if (i2 >= 64) {
            c();
            return this.b.f(i2 - 64);
        }
        long j2 = 1 << i2;
        long j3 = this.f11442a;
        boolean z = (j3 & j2) != 0;
        long j4 = j3 & (~j2);
        this.f11442a = j4;
        long j5 = j2 - 1;
        this.f11442a = (j4 & j5) | Long.rotateRight((~j5) & j4, 1);
        f fVar = this.b;
        if (fVar != null) {
            if (fVar.d(0)) {
                h(63);
            }
            this.b.f(0);
        }
        return z;
    }

    public final void g() {
        this.f11442a = 0L;
        f fVar = this.b;
        if (fVar != null) {
            fVar.g();
        }
    }

    public final void h(int i2) {
        if (i2 < 64) {
            this.f11442a |= 1 << i2;
        } else {
            c();
            this.b.h(i2 - 64);
        }
    }

    public final String toString() {
        if (this.b == null) {
            return Long.toBinaryString(this.f11442a);
        }
        return this.b.toString() + "xx" + Long.toBinaryString(this.f11442a);
    }
}
