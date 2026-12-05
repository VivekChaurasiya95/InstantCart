package kotlinx.serialization.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f88579c;

    static {
        kotlin.jvm.internal.h.f87440a.getClass();
        f88579c = new w(x.f88583a);
    }

    @Override // kotlinx.serialization.internal.a
    public final int d(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return dArr.length;
    }

    @Override // kotlinx.serialization.internal.t, kotlinx.serialization.internal.a
    public final void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        v vVar = (v) obj;
        vVar.getClass();
        vVar.e(aVar.C(this.b, i2));
    }

    @Override // kotlinx.serialization.internal.a
    public final Object g(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return new v(dArr);
    }

    @Override // kotlinx.serialization.internal.p1
    public final Object j() {
        return new double[0];
    }

    @Override // kotlinx.serialization.internal.p1
    public final void k(kotlinx.serialization.encoding.b bVar, Object obj, int i2) {
        double[] dArr = (double[]) obj;
        bVar.getClass();
        dArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            bVar.E(this.b, i3, dArr[i3]);
        }
    }
}
