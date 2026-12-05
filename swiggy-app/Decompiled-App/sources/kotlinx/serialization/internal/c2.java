package kotlinx.serialization.internal;

import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class c2 extends p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c2 f88513c;

    static {
        kotlin.o.b.getClass();
        f88513c = new c2(d2.f88516a);
    }

    @Override // kotlinx.serialization.internal.a
    public final int d(Object obj) {
        return ((kotlin.q) obj).f87472a.length;
    }

    @Override // kotlinx.serialization.internal.t, kotlinx.serialization.internal.a
    public final void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        b2 b2Var = (b2) obj;
        b2Var.getClass();
        byte bE = aVar.B(this.b, i2).E();
        kotlin.n nVar = kotlin.o.b;
        b2Var.e(bE);
    }

    @Override // kotlinx.serialization.internal.a
    public final Object g(Object obj) {
        return new b2(((kotlin.q) obj).f87472a);
    }

    @Override // kotlinx.serialization.internal.p1
    public final Object j() {
        return new kotlin.q(new byte[0]);
    }

    @Override // kotlinx.serialization.internal.p1
    public final void k(kotlinx.serialization.encoding.b bVar, Object obj, int i2) {
        byte[] bArr = ((kotlin.q) obj).f87472a;
        bVar.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            Encoder encoderK = bVar.k(this.b, i3);
            byte b = bArr[i3];
            kotlin.n nVar = kotlin.o.b;
            encoderK.h(b);
        }
    }
}
