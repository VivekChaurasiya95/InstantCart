package coil.compose;

import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.node.n0;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements coil.size.g, j0 {
    public final q0 b = kotlinx.coroutines.flow.i.a(new androidx.compose.ui.unit.b(s.f13115a));

    @Override // coil.size.g
    public final Object a(kotlin.coroutines.d dVar) {
        return kotlinx.coroutines.flow.i.k(new h(this.b, 1), dVar);
    }

    @Override // androidx.compose.ui.o, androidx.compose.ui.q
    public final boolean all(Function1 function1) {
        return ((Boolean) function1.invoke(this)).booleanValue();
    }

    @Override // androidx.compose.ui.layout.j0
    public final int b(n0 n0Var, y0 y0Var, int i2) {
        return super.b(n0Var, y0Var, i2);
    }

    @Override // androidx.compose.ui.layout.j0
    public final int d(n0 n0Var, y0 y0Var, int i2) {
        return super.d(n0Var, y0Var, i2);
    }

    @Override // androidx.compose.ui.layout.j0
    public final int e(n0 n0Var, y0 y0Var, int i2) {
        return super.e(n0Var, y0Var, i2);
    }

    @Override // androidx.compose.ui.layout.j0
    public final int f(n0 n0Var, y0 y0Var, int i2) {
        return super.f(n0Var, y0Var, i2);
    }

    @Override // androidx.compose.ui.o, androidx.compose.ui.q
    public final Object foldIn(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // androidx.compose.ui.layout.j0
    public final a1 i(b1 b1Var, y0 y0Var, long j2) {
        androidx.compose.ui.unit.b bVar = new androidx.compose.ui.unit.b(j2);
        q0 q0Var = this.b;
        q0Var.getClass();
        q0Var.l(null, bVar);
        final t1 t1VarR = y0Var.R(j2);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, p0.c(), new Function1<s1, Unit>() { // from class: coil.compose.ConstraintsSizeResolver$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((s1) obj).f(t1VarR, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return Unit.f87273a;
            }
        });
    }

    @Override // androidx.compose.ui.q
    public final androidx.compose.ui.q then(androidx.compose.ui.q qVar) {
        return super.then(qVar);
    }
}
