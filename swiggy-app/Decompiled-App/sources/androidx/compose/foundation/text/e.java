package androidx.compose.foundation.text;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements androidx.compose.ui.layout.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f4691a = new e();

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(androidx.compose.ui.layout.b1 b1Var, List list, long j2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((androidx.compose.ui.layout.y0) list.get(i2)).R(j2));
        }
        return b1Var.c0(androidx.compose.ui.unit.b.i(j2), androidx.compose.ui.unit.b.h(j2), kotlin.collections.p0.c(), new androidx.compose.foundation.pager.x(1, arrayList));
    }
}
