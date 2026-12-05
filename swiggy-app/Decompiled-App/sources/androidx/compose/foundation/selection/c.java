package androidx.compose.foundation.selection;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h1;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final q a(q qVar, boolean z, androidx.compose.foundation.interaction.l lVar, h1 h1Var, boolean z2, androidx.compose.ui.semantics.k kVar, Function0 function0) {
        q qVarA;
        if (h1Var != null) {
            qVarA = new a(z, lVar, h1Var, false, z2, kVar, function0);
        } else if (h1Var == null) {
            qVarA = new a(z, lVar, null, false, z2, kVar, function0);
        } else if (lVar != null) {
            qVarA = e1.b(lVar, h1Var).then(new a(z, lVar, null, false, z2, kVar, function0));
        } else {
            qVarA = androidx.compose.ui.j.a(n.b, t1.a(), new b(h1Var, z, z2, kVar, function0));
        }
        return qVar.then(qVarA);
    }

    public static q b(boolean z, androidx.compose.ui.semantics.k kVar, Function0 function0) {
        return new a(z, null, null, true, true, kVar, function0);
    }
}
