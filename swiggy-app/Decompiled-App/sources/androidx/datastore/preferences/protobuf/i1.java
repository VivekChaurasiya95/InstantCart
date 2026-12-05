package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
public final class i1 extends l1 {
    public i1(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final boolean c(long j2, Object obj) {
        return m1.f10452g ? m1.b(j2, obj) : m1.c(j2, obj);
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final double d(long j2, Object obj) {
        return Double.longBitsToDouble(g(j2, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final float e(long j2, Object obj) {
        return Float.intBitsToFloat(f(j2, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final void j(Object obj, long j2, boolean z) {
        if (m1.f10452g) {
            m1.k(obj, j2, z ? (byte) 1 : (byte) 0);
        } else {
            m1.l(obj, j2, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final void k(Object obj, long j2, byte b) {
        if (m1.f10452g) {
            m1.k(obj, j2, b);
        } else {
            m1.l(obj, j2, b);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final void l(Object obj, long j2, double d2) {
        o(obj, j2, Double.doubleToLongBits(d2));
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final void m(Object obj, long j2, float f2) {
        n(j2, obj, Float.floatToIntBits(f2));
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final boolean r() {
        return false;
    }
}
