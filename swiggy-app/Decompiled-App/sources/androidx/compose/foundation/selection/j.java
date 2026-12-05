package androidx.compose.foundation.selection;

import androidx.compose.foundation.g0;
import androidx.compose.ui.autofill.o;
import androidx.compose.ui.autofill.s;
import androidx.compose.ui.semantics.a0;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends g0 {
    public boolean N;
    public Function1 O;
    public final androidx.activity.e P;

    public j(boolean z, androidx.compose.foundation.interaction.l lVar, boolean z2, androidx.compose.ui.semantics.k kVar, Function1 function1) {
        super(lVar, null, z2, true, null, kVar, new h(0, function1, z));
        this.N = z;
        this.O = function1;
        this.P = new androidx.activity.e(this, 7);
    }

    @Override // androidx.compose.foundation.c
    public final void d1(b0 b0Var) {
        y.p(b0Var, this.N ? ToggleableState.On : ToggleableState.Off);
        a0 a0Var = w.s;
        kotlin.reflect.k[] kVarArr = y.f8268a;
        kotlin.reflect.k kVar = kVarArr[9];
        b0Var.a(a0Var, o.b);
        androidx.compose.ui.autofill.g gVarC = s.c(this.N);
        if (gVarC != null) {
            a0 a0Var2 = w.t;
            kotlin.reflect.k kVar2 = kVarArr[10];
            b0Var.a(a0Var2, gVarC);
        }
        y.f(b0Var, new i(b0Var, 0));
    }
}
