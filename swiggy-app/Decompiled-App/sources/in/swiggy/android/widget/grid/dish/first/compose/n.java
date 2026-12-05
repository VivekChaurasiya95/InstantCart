package in.swiggy.android.widget.grid.dish.first.compose;

import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements androidx.compose.ui.layout.z0 {
    public static final n b = new n(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f72307c = new n(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72308a;

    public /* synthetic */ n(int i2) {
        this.f72308a = i2;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        int i2 = this.f72308a;
        b1Var.getClass();
        list.getClass();
        switch (i2) {
            case 0:
                t1 t1VarR = ((androidx.compose.ui.layout.y0) list.get(0)).R(androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15));
                t1 t1VarR2 = ((androidx.compose.ui.layout.y0) list.get(1)).R(androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15));
                int iS = b1Var.S(1.0f);
                androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list.get(2);
                int i3 = t1VarR2.b;
                if (!((i3 >= 0) & (iS >= 0))) {
                    androidx.compose.ui.unit.j.a("width and height must be >= 0");
                }
                t1 t1VarR3 = y0Var.R(androidx.compose.ui.unit.c.h(iS, iS, i3, i3));
                t1 t1VarR4 = ((androidx.compose.ui.layout.y0) list.get(3)).R(androidx.compose.ui.unit.c.b(0, androidx.compose.ui.unit.b.i(j2), 0, androidx.compose.ui.unit.b.h(j2), 5));
                int iS2 = b1Var.S(3.0f);
                int iD = kotlin.comparisons.b.d(t1VarR.b, t1VarR2.b, t1VarR3.b, t1VarR4.b);
                return b1Var.c0(androidx.compose.ui.unit.b.i(j2), iD, kotlin.collections.p0.c(), new in.swiggy.android.menu.common.components.compose.e(t1VarR, iD, t1VarR2, iS2, t1VarR3, t1VarR4, 1));
            default:
                final int i4 = androidx.compose.ui.unit.b.i(j2);
                final int iS3 = b1Var.S(6.0f);
                final int iS4 = b1Var.S(6.0f);
                final int iS5 = b1Var.S(6.0f);
                final t1 t1VarR5 = ((androidx.compose.ui.layout.y0) list.get(3)).R(androidx.compose.ui.unit.c.b(0, i4, 0, 0, 13));
                final t1 t1VarR6 = ((androidx.compose.ui.layout.y0) list.get(0)).R(androidx.compose.ui.unit.c.b(0, i4, 0, 0, 13));
                int iS6 = ((i4 - t1VarR5.f7711a) - iS3) - b1Var.S(12.0f);
                if (iS6 < 0) {
                    iS6 = 0;
                }
                androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) list.get(1);
                int iS7 = b1Var.S(1.0f);
                if (!((iS7 >= 0) & (iS6 >= 0))) {
                    androidx.compose.ui.unit.j.a("width and height must be >= 0");
                }
                final t1 t1VarR7 = y0Var2.R(androidx.compose.ui.unit.c.h(iS6, iS6, iS7, iS7));
                final t1 t1VarR8 = ((androidx.compose.ui.layout.y0) list.get(2)).R(androidx.compose.ui.unit.c.b(0, i4 + iS5, 0, 0, 13));
                final int iS8 = b1Var.S(40.0f) + iS4;
                return b1Var.c0(i4, iS8, kotlin.collections.p0.c(), new Function1() { // from class: in.swiggy.android.widget.grid.dish.first.compose.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        s1 s1Var = (s1) obj;
                        s1Var.getClass();
                        int iS9 = s1Var.S(4.0f);
                        int i5 = iS8;
                        t1 t1Var = t1VarR8;
                        int i6 = (i5 - iS9) - t1Var.b;
                        s1.k(s1Var, t1Var, -iS5, i6);
                        int iS10 = i6 - s1Var.S(2.0f);
                        t1 t1Var2 = t1VarR7;
                        int i7 = iS10 - t1Var2.b;
                        s1.k(s1Var, t1Var2, 0, i7);
                        int iS11 = i7 - s1Var.S(4.0f);
                        t1 t1Var3 = t1VarR6;
                        s1.k(s1Var, t1Var3, 0, iS11 - t1Var3.b);
                        int i8 = i4 - iS3;
                        t1 t1Var4 = t1VarR5;
                        s1.k(s1Var, t1Var4, i8 - t1Var4.f7711a, (i5 - iS4) - t1Var4.b);
                        return Unit.f87273a;
                    }
                });
        }
    }
}
