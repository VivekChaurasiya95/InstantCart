package androidx.compose.ui.relocation;

import androidx.compose.runtime.collection.c;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.i;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.y1;
import androidx.compose.ui.p;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final Object a(i iVar, final Function0 function0, ContinuationImpl continuationImpl) {
        Object obj;
        c1 c1Var;
        if (!((p) iVar).f7911a.n) {
            return Unit.f87273a;
        }
        p pVar = (p) iVar;
        if (!pVar.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
        }
        p pVar2 = pVar.f7911a.f7914e;
        f0 f0VarJ = k.j(iVar);
        loop0: while (true) {
            obj = null;
            if (f0VarJ == null) {
                break;
            }
            if ((((p) f0VarJ.G.f7783g).f7913d & 524288) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f7912c & 524288) != 0) {
                        p pVarC = pVar2;
                        c cVar = null;
                        while (pVarC != null) {
                            if (pVarC instanceof a) {
                                obj = pVarC;
                                break loop0;
                            }
                            if ((pVarC.f7912c & 524288) != 0 && (pVarC instanceof j)) {
                                int i2 = 0;
                                for (p pVar3 = ((j) pVarC).p; pVar3 != null; pVar3 = pVar3.f7915f) {
                                    if ((pVar3.f7912c & 524288) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            pVarC = pVar3;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new c(new p[16]);
                                            }
                                            if (pVarC != null) {
                                                cVar.b(pVarC);
                                                pVarC = null;
                                            }
                                            cVar.b(pVar3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            pVarC = k.c(cVar);
                        }
                    }
                    pVar2 = pVar2.f7914e;
                }
            }
            f0VarJ = f0VarJ.v();
            pVar2 = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
        }
        a aVar = (a) obj;
        if (aVar == null) {
            return Unit.f87273a;
        }
        final g1 g1VarI = k.i(iVar);
        Object objN0 = aVar.N0(g1VarI, new Function0<androidx.compose.ui.geometry.c>() { // from class: androidx.compose.ui.relocation.BringIntoViewModifierNodeKt$bringIntoView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                androidx.compose.ui.geometry.c cVar2;
                Function0 function1 = function0;
                if (function1 != null && (cVar2 = (androidx.compose.ui.geometry.c) function1.invoke()) != null) {
                    return cVar2;
                }
                g1 g1Var = g1VarI;
                if (!g1Var.h1().n) {
                    g1Var = null;
                }
                if (g1Var != null) {
                    return u.a(0L, com.facebook.appevents.cloudbridge.c.g0(g1Var.f7712c));
                }
                return null;
            }
        }, continuationImpl);
        return objN0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objN0 : Unit.f87273a;
    }
}
