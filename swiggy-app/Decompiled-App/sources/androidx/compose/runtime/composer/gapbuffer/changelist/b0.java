package androidx.compose.runtime.composer.gapbuffer.changelist;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f6329c = new b0(0, 0, 3);

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.k0
    public final void a(m0 m0Var, androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var) {
        if (kVar.n != 0) {
            androidx.compose.runtime.o.a("Cannot reset when inserting");
        }
        kVar.I();
        kVar.t = 0;
        kVar.u = kVar.o() - kVar.f6415h;
        kVar.f6416i = 0;
        kVar.f6417j = 0;
        kVar.o = 0;
    }
}
