package kotlinx.serialization.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 extends p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n0 f88558c;

    static {
        kotlin.jvm.internal.l.f87442a.getClass();
        f88558c = new n0(o0.f88561a);
    }

    @Override // kotlinx.serialization.internal.a
    public final int d(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return iArr.length;
    }

    @Override // kotlinx.serialization.internal.t, kotlinx.serialization.internal.a
    public final void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        m0 m0Var = (m0) obj;
        m0Var.getClass();
        m0Var.e(aVar.k(this.b, i2));
    }

    @Override // kotlinx.serialization.internal.a
    public final Object g(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return new m0(iArr);
    }

    @Override // kotlinx.serialization.internal.p1
    public final Object j() {
        return new int[0];
    }

    @Override // kotlinx.serialization.internal.p1
    public final void k(kotlinx.serialization.encoding.b bVar, Object obj, int i2) {
        int[] iArr = (int[]) obj;
        bVar.getClass();
        iArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            bVar.u(i3, iArr[i3], this.b);
        }
    }
}
