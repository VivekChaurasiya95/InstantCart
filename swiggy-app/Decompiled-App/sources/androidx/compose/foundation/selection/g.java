package androidx.compose.foundation.selection;

import androidx.compose.foundation.e1;
import androidx.compose.material.z2;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static final q a(q qVar, boolean z, androidx.compose.foundation.interaction.l lVar, androidx.compose.ui.semantics.k kVar, Function1 function1) {
        return qVar.then(new e(z, lVar, false, kVar, function1));
    }

    public static q b(q qVar, boolean z, androidx.compose.ui.semantics.k kVar, Function1 function1) {
        return qVar.then(new e(z, null, true, kVar, function1));
    }

    public static final q c(q qVar, ToggleableState toggleableState, androidx.compose.foundation.interaction.l lVar, z2 z2Var, boolean z, androidx.compose.ui.semantics.k kVar, Function0 function0) {
        q qVarA;
        if (z2Var != null) {
            qVarA = new k(toggleableState, lVar, z2Var, z, kVar, function0);
        } else if (z2Var == null) {
            qVarA = new k(toggleableState, lVar, null, z, kVar, function0);
        } else if (lVar != null) {
            qVarA = e1.b(lVar, z2Var).then(new k(toggleableState, lVar, null, z, kVar, function0));
        } else {
            qVarA = androidx.compose.ui.j.a(n.b, t1.a(), new f(z2Var, toggleableState, z, kVar, function0));
        }
        return qVar.then(qVarA);
    }
}
