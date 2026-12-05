package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.collection.p0;
import androidx.compose.runtime.y1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f6361c = new o(0, 1, 1);

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.k0
    public final void a(m0 m0Var, androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var) {
        androidx.compose.runtime.collection.c cVar;
        y1 y1Var = (y1) m0Var.e(0);
        p0 p0Var = lVar.f6586i;
        if (p0Var == null || ((androidx.compose.runtime.internal.i) p0Var.g(y1Var)) == null) {
            return;
        }
        ArrayList arrayList = lVar.f6587j;
        if (arrayList != null && (cVar = (androidx.compose.runtime.collection.c) arrayList.remove(arrayList.size() - 1)) != null) {
            lVar.f6582e = cVar;
        }
        p0Var.k(y1Var);
    }
}
