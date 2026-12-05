package androidx.compose.runtime.composer.gapbuffer.changelist;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f6339c = new g(0, 2, 1);

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.k0
    public final void a(m0 m0Var, androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var) {
        int i2 = ((androidx.compose.runtime.internal.h) m0Var.e(0)).f6575a;
        List list = (List) m0Var.e(1);
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            int i4 = i2 + i3;
            bVar.h(i4, obj);
            bVar.d(i4, obj);
        }
    }
}
