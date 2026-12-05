package kotlinx.serialization.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f88563c;

    static {
        kotlin.jvm.internal.c.f87436a.getClass();
        f88563c = new p(q.f88565a);
    }

    @Override // kotlinx.serialization.internal.a
    public final int d(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return cArr.length;
    }

    @Override // kotlinx.serialization.internal.t, kotlinx.serialization.internal.a
    public final void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        oVar.e(aVar.e(this.b, i2));
    }

    @Override // kotlinx.serialization.internal.a
    public final Object g(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return new o(cArr);
    }

    @Override // kotlinx.serialization.internal.p1
    public final Object j() {
        return new char[0];
    }

    @Override // kotlinx.serialization.internal.p1
    public final void k(kotlinx.serialization.encoding.b bVar, Object obj, int i2) {
        char[] cArr = (char[]) obj;
        bVar.getClass();
        cArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            bVar.g(this.b, i3, cArr[i3]);
        }
    }
}
