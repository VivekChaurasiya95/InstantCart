package kotlinx.serialization.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class x1 extends p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x1 f88585c;

    static {
        kotlin.jvm.internal.s.f87458a.getClass();
        f88585c = new x1(y1.f88590a);
    }

    @Override // kotlinx.serialization.internal.a
    public final int d(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return sArr.length;
    }

    @Override // kotlinx.serialization.internal.t, kotlinx.serialization.internal.a
    public final void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        w1 w1Var = (w1) obj;
        w1Var.getClass();
        w1Var.e(aVar.u(this.b, i2));
    }

    @Override // kotlinx.serialization.internal.a
    public final Object g(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return new w1(sArr);
    }

    @Override // kotlinx.serialization.internal.p1
    public final Object j() {
        return new short[0];
    }

    @Override // kotlinx.serialization.internal.p1
    public final void k(kotlinx.serialization.encoding.b bVar, Object obj, int i2) {
        short[] sArr = (short[]) obj;
        bVar.getClass();
        sArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            bVar.r(this.b, i3, sArr[i3]);
        }
    }
}
