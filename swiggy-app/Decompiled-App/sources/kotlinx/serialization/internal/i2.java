package kotlinx.serialization.internal;

import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class i2 extends p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i2 f88532c;

    static {
        kotlin.v.b.getClass();
        f88532c = new i2(j2.f88536a);
    }

    @Override // kotlinx.serialization.internal.a
    public final int d(Object obj) {
        return ((kotlin.w) obj).f87599a.length;
    }

    @Override // kotlinx.serialization.internal.t, kotlinx.serialization.internal.a
    public final void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        h2 h2Var = (h2) obj;
        h2Var.getClass();
        long jL = aVar.B(this.b, i2).l();
        kotlin.u uVar = kotlin.v.b;
        h2Var.e(jL);
    }

    @Override // kotlinx.serialization.internal.a
    public final Object g(Object obj) {
        return new h2(((kotlin.w) obj).f87599a);
    }

    @Override // kotlinx.serialization.internal.p1
    public final Object j() {
        return new kotlin.w(new long[0]);
    }

    @Override // kotlinx.serialization.internal.p1
    public final void k(kotlinx.serialization.encoding.b bVar, Object obj, int i2) {
        long[] jArr = ((kotlin.w) obj).f87599a;
        bVar.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            Encoder encoderK = bVar.k(this.b, i3);
            long j2 = jArr[i3];
            kotlin.u uVar = kotlin.v.b;
            encoderK.n(j2);
        }
    }
}
