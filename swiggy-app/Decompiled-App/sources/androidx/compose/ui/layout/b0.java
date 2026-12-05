package androidx.compose.ui.layout;

import androidx.compose.runtime.w2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 extends androidx.compose.ui.p {
    public a0 o;
    public androidx.compose.ui.spatial.d p;
    public androidx.compose.ui.spatial.c q;
    public final Function1 r = new Function1<androidx.compose.ui.spatial.c, Unit>() { // from class: androidx.compose.ui.layout.LayoutBoundsNode$rectChanged$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            androidx.compose.ui.spatial.c cVar = (androidx.compose.ui.spatial.c) obj;
            b0 b0Var = this.b;
            ((w2) b0Var.o.f7610a).setValue(cVar);
            b0Var.q = cVar;
            return Unit.f87273a;
        }
    };

    public b0(a0 a0Var) {
        this.o = a0Var;
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        androidx.compose.ui.spatial.d dVar = this.p;
        if (dVar != null) {
            dVar.b();
        }
        this.p = i0.i(this, this.r);
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        androidx.compose.ui.spatial.d dVar = this.p;
        if (dVar != null) {
            dVar.b();
        }
        ((w2) this.o.f7610a).setValue(null);
    }
}
