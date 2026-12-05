package kotlinx.serialization.internal;

import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class f2 extends p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f2 f88523c;

    static {
        kotlin.s.b.getClass();
        f88523c = new f2(g2.f88526a);
    }

    @Override // kotlinx.serialization.internal.a
    public final int d(Object obj) {
        return ((kotlin.t) obj).f87532a.length;
    }

    @Override // kotlinx.serialization.internal.t, kotlinx.serialization.internal.a
    public final void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        e2 e2Var = (e2) obj;
        e2Var.getClass();
        int iJ = aVar.B(this.b, i2).j();
        kotlin.r rVar = kotlin.s.b;
        e2Var.e(iJ);
    }

    @Override // kotlinx.serialization.internal.a
    public final Object g(Object obj) {
        return new e2(((kotlin.t) obj).f87532a);
    }

    @Override // kotlinx.serialization.internal.p1
    public final Object j() {
        return new kotlin.t(new int[0]);
    }

    @Override // kotlinx.serialization.internal.p1
    public final void k(kotlinx.serialization.encoding.b bVar, Object obj, int i2) {
        int[] iArr = ((kotlin.t) obj).f87532a;
        bVar.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            Encoder encoderK = bVar.k(this.b, i3);
            int i4 = iArr[i3];
            kotlin.r rVar = kotlin.s.b;
            encoderK.B(i4);
        }
    }
}
