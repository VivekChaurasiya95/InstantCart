package in.swiggy.android.widget.background.layout.compose;

import androidx.compose.foundation.p1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.unit.j;
import kotlin.collections.p0;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69010a;
    public final /* synthetic */ float b;

    public /* synthetic */ g(float f2, int i2) {
        this.f69010a = i2;
        this.b = f2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f69010a;
        float f2 = this.b;
        b1 b1Var = (b1) obj;
        y0 y0Var = (y0) obj2;
        androidx.compose.ui.unit.b bVar = (androidx.compose.ui.unit.b) obj3;
        switch (i2) {
            case 0:
                b1Var.getClass();
                y0Var.getClass();
                t1 t1VarR = y0Var.R(bVar.f8722a);
                return b1Var.c0(t1VarR.f7711a, r.d(kotlin.math.c.b(t1VarR.b * f2), 0, t1VarR.b), p0.c(), new p1(t1VarR, 9));
            default:
                b1Var.getClass();
                y0Var.getClass();
                long j2 = bVar.f8722a;
                if (!androidx.compose.ui.unit.b.e(j2) || androidx.compose.ui.unit.b.j(j2) != 0 || kotlin.math.c.b(androidx.compose.ui.unit.b.i(j2) / f2) != 0) {
                    t1 t1VarR2 = y0Var.R(j2);
                    return b1Var.c0(t1VarR2.f7711a, t1VarR2.b, p0.c(), new p1(t1VarR2, 11));
                }
                int i3 = androidx.compose.ui.unit.b.i(j2);
                if (i3 < 0) {
                    j.a("width and height must be >= 0");
                }
                t1 t1VarR3 = y0Var.R(androidx.compose.ui.unit.c.h(i3, i3, 0, 0));
                return b1Var.c0(t1VarR3.f7711a, 0, p0.c(), new p1(t1VarR3, 10));
        }
    }
}
