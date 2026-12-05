package kotlinx.serialization.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f88524c;

    static {
        kotlin.jvm.internal.a.f87430a.getClass();
        f88524c = new g(h.f88527a);
    }

    @Override // kotlinx.serialization.internal.a
    public final int d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return zArr.length;
    }

    @Override // kotlinx.serialization.internal.t, kotlinx.serialization.internal.a
    public final void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        fVar.e(aVar.z(this.b, i2));
    }

    @Override // kotlinx.serialization.internal.a
    public final Object g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return new f(zArr);
    }

    @Override // kotlinx.serialization.internal.p1
    public final Object j() {
        return new boolean[0];
    }

    @Override // kotlinx.serialization.internal.p1
    public final void k(kotlinx.serialization.encoding.b bVar, Object obj, int i2) {
        boolean[] zArr = (boolean[]) obj;
        bVar.getClass();
        zArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            bVar.y(this.b, i3, zArr[i3]);
        }
    }
}
