package androidx.compose.runtime.composer.gapbuffer.changelist;

/* JADX INFO: loaded from: classes.dex */
public final class t extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f6370c = new t(0, 3, 1);

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.k0
    public final void a(m0 m0Var, androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var) {
        in.swiggy.android.mndutils.m mVarI;
        androidx.compose.runtime.composer.gapbuffer.h hVar = (androidx.compose.runtime.composer.gapbuffer.h) m0Var.e(1);
        androidx.compose.runtime.composer.gapbuffer.b bVar2 = (androidx.compose.runtime.composer.gapbuffer.b) m0Var.e(0);
        c cVar = (c) m0Var.e(2);
        androidx.compose.runtime.composer.gapbuffer.k kVarH = hVar.h();
        if (l0Var != null) {
            try {
                mVarI = in.swiggy.android.dish.dishviewmodels.s.i(l0Var, kVar);
            } catch (Throwable th) {
                kVarH.e(false);
                throw th;
            }
        } else {
            mVarI = null;
        }
        if (!cVar.f6331e.S()) {
            androidx.compose.runtime.o.a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        cVar.f6330d.R(bVar, kVarH, lVar, mVarI);
        kVarH.e(true);
        kVar.d();
        bVar2.getClass();
        kVar.A(hVar, hVar.a(bVar2));
        kVar.k();
    }
}
