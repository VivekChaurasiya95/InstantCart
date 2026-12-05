package androidx.compose.ui;

import androidx.compose.runtime.i0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final q a(q qVar, Function1 function1, kotlin.jvm.functions.c cVar) {
        return qVar.then(new i(function1, cVar));
    }

    public static final q c(androidx.compose.runtime.m mVar, q qVar) {
        if (qVar.all(ComposedModifierKt$materializeImpl$1.b)) {
            return qVar;
        }
        final i0 i0Var = (i0) mVar;
        i0Var.k0(1219399079);
        q qVar2 = (q) qVar.foldIn(n.b, new Function2<q, o, q>() { // from class: androidx.compose.ui.ComposedModifierKt$materializeImpl$result$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                q qVar3 = (q) obj;
                q qVarC = (o) obj2;
                if (qVarC instanceof i) {
                    kotlin.jvm.functions.c cVar = ((i) qVarC).f7452k;
                    kotlin.jvm.internal.u.m(3, cVar);
                    n nVar = n.b;
                    androidx.compose.runtime.m mVar2 = i0Var;
                    qVarC = j.c(mVar2, (q) cVar.invoke(nVar, mVar2, 0));
                }
                return qVar3.then(qVarC);
            }
        });
        i0Var.s(false);
        return qVar2;
    }

    public static final q d(androidx.compose.runtime.m mVar, q qVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(439770924);
        q qVarC = c(i0Var, qVar);
        i0Var.s(false);
        return qVarC;
    }
}
