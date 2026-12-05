package kotlinx.serialization.internal;

import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class l2 extends p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l2 f88553c;

    static {
        kotlin.z.b.getClass();
        f88553c = new l2(m2.f88556a);
    }

    @Override // kotlinx.serialization.internal.a
    public final int d(Object obj) {
        return ((kotlin.a0) obj).f87276a.length;
    }

    @Override // kotlinx.serialization.internal.t, kotlinx.serialization.internal.a
    public final void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        k2 k2Var = (k2) obj;
        k2Var.getClass();
        short sQ = aVar.B(this.b, i2).q();
        kotlin.y yVar = kotlin.z.b;
        k2Var.e(sQ);
    }

    @Override // kotlinx.serialization.internal.a
    public final Object g(Object obj) {
        return new k2(((kotlin.a0) obj).f87276a);
    }

    @Override // kotlinx.serialization.internal.p1
    public final Object j() {
        return new kotlin.a0(new short[0]);
    }

    @Override // kotlinx.serialization.internal.p1
    public final void k(kotlinx.serialization.encoding.b bVar, Object obj, int i2) {
        short[] sArr = ((kotlin.a0) obj).f87276a;
        bVar.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            Encoder encoderK = bVar.k(this.b, i3);
            short s = sArr[i3];
            kotlin.y yVar = kotlin.z.b;
            encoderK.q(s);
        }
    }
}
