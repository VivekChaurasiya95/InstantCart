package androidx.compose.runtime.composer.gapbuffer.changelist;

/* JADX INFO: loaded from: classes.dex */
public final class e extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f6335c = new e(0, 2, 1);

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.k0
    public final void a(m0 m0Var, androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var) {
        androidx.compose.runtime.composer.gapbuffer.b bVar2 = (androidx.compose.runtime.composer.gapbuffer.b) m0Var.e(0);
        Object objE = m0Var.e(1);
        if (objE instanceof androidx.compose.runtime.n0) {
            androidx.compose.runtime.n0 n0Var = (androidx.compose.runtime.n0) objE;
            lVar.f6582e.b(n0Var);
            lVar.f6581d.a(n0Var);
        }
        if (kVar.n != 0) {
            androidx.compose.runtime.o.a("Can only append a slot if not current inserting");
        }
        int i2 = kVar.f6416i;
        int i3 = kVar.f6417j;
        int iC = kVar.c(bVar2);
        int iG = kVar.g(kVar.r(iC + 1), kVar.b);
        kVar.f6416i = iG;
        kVar.f6417j = iG;
        kVar.x(1, iC);
        if (i2 >= iG) {
            i2++;
            i3++;
        }
        kVar.f6410c[iG] = objE;
        kVar.f6416i = i2;
        kVar.f6417j = i3;
    }
}
