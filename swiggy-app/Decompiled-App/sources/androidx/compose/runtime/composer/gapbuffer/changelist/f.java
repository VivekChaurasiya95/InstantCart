package androidx.compose.runtime.composer.gapbuffer.changelist;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f6337c = new f(0, 2, 1);

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.k0
    public final void a(m0 m0Var, androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var) {
        androidx.compose.runtime.internal.h hVar = (androidx.compose.runtime.internal.h) m0Var.e(1);
        int i2 = hVar != null ? hVar.f6575a : 0;
        a aVar = (a) m0Var.e(0);
        if (i2 > 0) {
            bVar = new in.swiggy.android.mxn.grid.helpers.i(bVar, i2);
        }
        aVar.Y(bVar, kVar, lVar, l0Var != null ? new in.swiggy.android.mndutils.m(3, l0Var, kVar) : null);
    }
}
