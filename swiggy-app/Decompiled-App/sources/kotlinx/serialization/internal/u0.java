package kotlinx.serialization.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 extends p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u0 f88576c;

    static {
        kotlin.jvm.internal.o.f87455a.getClass();
        f88576c = new u0(v0.f88578a);
    }

    @Override // kotlinx.serialization.internal.a
    public final int d(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return jArr.length;
    }

    @Override // kotlinx.serialization.internal.t, kotlinx.serialization.internal.a
    public final void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        t0 t0Var = (t0) obj;
        t0Var.getClass();
        t0Var.e(aVar.g(this.b, i2));
    }

    @Override // kotlinx.serialization.internal.a
    public final Object g(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return new t0(jArr);
    }

    @Override // kotlinx.serialization.internal.p1
    public final Object j() {
        return new long[0];
    }

    @Override // kotlinx.serialization.internal.p1
    public final void k(kotlinx.serialization.encoding.b bVar, Object obj, int i2) {
        long[] jArr = (long[]) obj;
        bVar.getClass();
        jArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            bVar.F(this.b, i3, jArr[i3]);
        }
    }
}
