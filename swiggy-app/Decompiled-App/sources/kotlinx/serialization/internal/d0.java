package kotlinx.serialization.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 extends p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f88514c;

    static {
        kotlin.jvm.internal.i.f87441a.getClass();
        f88514c = new d0(e0.f88518a);
    }

    @Override // kotlinx.serialization.internal.a
    public final int d(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return fArr.length;
    }

    @Override // kotlinx.serialization.internal.t, kotlinx.serialization.internal.a
    public final void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        c0 c0Var = (c0) obj;
        c0Var.getClass();
        c0Var.e(aVar.s(this.b, i2));
    }

    @Override // kotlinx.serialization.internal.a
    public final Object g(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return new c0(fArr);
    }

    @Override // kotlinx.serialization.internal.p1
    public final Object j() {
        return new float[0];
    }

    @Override // kotlinx.serialization.internal.p1
    public final void k(kotlinx.serialization.encoding.b bVar, Object obj, int i2) {
        float[] fArr = (float[]) obj;
        bVar.getClass();
        fArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            bVar.t(this.b, i3, fArr[i3]);
        }
    }
}
