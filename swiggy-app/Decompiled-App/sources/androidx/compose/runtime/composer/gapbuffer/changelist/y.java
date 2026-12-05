package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.collection.p0;
import androidx.collection.w0;
import androidx.compose.runtime.y1;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class y extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f6375c = new y(0, 1, 1);

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.k0
    public final void a(m0 m0Var, androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var) {
        y1 y1Var = (y1) m0Var.e(0);
        Set set = lVar.f6579a;
        if (set == null) {
            return;
        }
        androidx.compose.runtime.internal.i iVar = new androidx.compose.runtime.internal.i(set);
        p0 p0Var = lVar.f6586i;
        if (p0Var == null) {
            long[] jArr = w0.f2204a;
            p0Var = new p0();
            lVar.f6586i = p0Var;
        }
        p0Var.m(y1Var, iVar);
        lVar.f6582e.b(new androidx.compose.runtime.n0(iVar, -1));
    }
}
