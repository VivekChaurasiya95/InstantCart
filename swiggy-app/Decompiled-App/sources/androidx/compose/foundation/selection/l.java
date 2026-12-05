package androidx.compose.foundation.selection;

import androidx.compose.foundation.g0;
import androidx.compose.ui.autofill.o;
import androidx.compose.ui.autofill.s;
import androidx.compose.ui.semantics.a0;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.state.ToggleableState;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends g0 {
    public ToggleableState N;

    @Override // androidx.compose.foundation.c
    public final void d1(b0 b0Var) {
        y.p(b0Var, this.N);
        a0 a0Var = w.s;
        kotlin.reflect.k[] kVarArr = y.f8268a;
        kotlin.reflect.k kVar = kVarArr[9];
        b0Var.a(a0Var, o.b);
        androidx.compose.ui.autofill.g gVarC = s.c(this.N != ToggleableState.Indeterminate);
        if (gVarC != null) {
            a0 a0Var2 = w.t;
            kotlin.reflect.k kVar2 = kVarArr[10];
            b0Var.a(a0Var2, gVarC);
        }
        y.f(b0Var, new i(b0Var, 1));
    }
}
