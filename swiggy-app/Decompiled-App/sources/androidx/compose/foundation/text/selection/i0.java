package androidx.compose.foundation.text.selection;

import androidx.compose.ui.layout.t1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements androidx.compose.ui.layout.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f5166a = new i0();

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(androidx.compose.ui.layout.b1 b1Var, List list, long j2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            t1 t1VarR = ((androidx.compose.ui.layout.y0) list.get(i2)).R(j2);
            iMax = Math.max(iMax, t1VarR.f7711a);
            iMax2 = Math.max(iMax2, t1VarR.b);
            arrayList.add(t1VarR);
        }
        return b1Var.c0(iMax, iMax2, kotlin.collections.p0.c(), new androidx.compose.foundation.w(arrayList, 5));
    }
}
