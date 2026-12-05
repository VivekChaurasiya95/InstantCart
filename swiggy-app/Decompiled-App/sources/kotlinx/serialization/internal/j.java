package kotlinx.serialization.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f88533c;

    static {
        kotlin.jvm.internal.b.f87435a.getClass();
        f88533c = new j(k.f88537a);
    }

    @Override // kotlinx.serialization.internal.a
    public final int d(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // kotlinx.serialization.internal.t, kotlinx.serialization.internal.a
    public final void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        iVar.e(aVar.h(this.b, i2));
    }

    @Override // kotlinx.serialization.internal.a
    public final Object g(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return new i(bArr);
    }

    @Override // kotlinx.serialization.internal.p1
    public final Object j() {
        return new byte[0];
    }

    @Override // kotlinx.serialization.internal.p1
    public final void k(kotlinx.serialization.encoding.b bVar, Object obj, int i2) {
        byte[] bArr = (byte[]) obj;
        bVar.getClass();
        bArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            bVar.j(this.b, i3, bArr[i3]);
        }
    }
}
