package in.swiggy.android.menu.common.components.compose;

import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.unit.j;
import java.util.List;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f55752a = new f();

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        b1Var.getClass();
        list.getClass();
        t1 t1VarR = ((y0) list.get(0)).R(androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15));
        t1 t1VarR2 = ((y0) list.get(1)).R(androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15));
        int iS = b1Var.S(3.0f);
        int iS2 = b1Var.S(1.0f);
        y0 y0Var = (y0) list.get(2);
        int i2 = t1VarR2.b;
        if (!((i2 >= 0) & (iS2 >= 0))) {
            j.a("width and height must be >= 0");
        }
        t1 t1VarR3 = y0Var.R(androidx.compose.ui.unit.c.h(iS2, iS2, i2, i2));
        int i3 = (iS * 2) + t1VarR.f7711a + t1VarR2.f7711a + t1VarR3.f7711a;
        int i4 = androidx.compose.ui.unit.b.i(j2) - i3;
        if (i4 < 0) {
            i4 = 0;
        }
        t1 t1VarR4 = ((y0) list.get(3)).R(androidx.compose.ui.unit.c.b(0, i4, 0, androidx.compose.ui.unit.b.h(j2), 5));
        int iD = kotlin.comparisons.b.d(t1VarR.b, t1VarR2.b, t1VarR3.b, t1VarR4.b);
        int i5 = i3 + t1VarR4.f7711a;
        int i6 = androidx.compose.ui.unit.b.i(j2);
        if (i5 > i6) {
            i5 = i6;
        }
        return b1Var.c0(i5, iD, p0.c(), new e(t1VarR, iD, t1VarR2, iS, t1VarR3, t1VarR4, 0));
    }
}
