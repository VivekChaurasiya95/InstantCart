package androidx.compose.ui.node;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l1 f7831a = new l1(1);

    public static final void a(androidx.compose.runtime.collection.c cVar, androidx.compose.ui.p pVar) {
        androidx.compose.runtime.collection.c cVarZ = j(pVar).z();
        int i2 = cVarZ.f6311c - 1;
        Object[] objArr = cVarZ.f6310a;
        if (i2 < objArr.length) {
            while (i2 >= 0) {
                cVar.b((androidx.compose.ui.p) ((f0) objArr[i2]).G.f7783g);
                i2--;
            }
        }
    }

    public static final androidx.compose.ui.p b(i iVar, int i2) {
        androidx.compose.ui.p pVar = ((androidx.compose.ui.p) iVar).f7911a.f7915f;
        if (pVar == null || (pVar.f7913d & i2) == 0) {
            return null;
        }
        while (pVar != null) {
            int i3 = pVar.f7912c;
            if ((i3 & 2) != 0) {
                return null;
            }
            if ((i3 & i2) != 0) {
                return pVar;
            }
            pVar = pVar.f7915f;
        }
        return null;
    }

    public static final androidx.compose.ui.p c(androidx.compose.runtime.collection.c cVar) {
        int i2;
        if (cVar == null || (i2 = cVar.f6311c) == 0) {
            return null;
        }
        return (androidx.compose.ui.p) cVar.k(i2 - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final w d(androidx.compose.ui.p pVar) {
        if ((pVar.f7912c & 2) != 0) {
            if (pVar instanceof w) {
                return (w) pVar;
            }
            if (pVar instanceof j) {
                androidx.compose.ui.p pVar2 = ((j) pVar).p;
                while (pVar2 != 0) {
                    if (pVar2 instanceof w) {
                        return (w) pVar2;
                    }
                    pVar2 = (!(pVar2 instanceof j) || (pVar2.f7912c & 2) == 0) ? pVar2.f7915f : ((j) pVar2).p;
                }
            }
        }
        return null;
    }

    public static final b2 e(j jVar, Object obj) {
        c1 c1Var;
        if (!jVar.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.p pVar = jVar.f7911a.f7914e;
        f0 f0VarJ = j(jVar);
        while (f0VarJ != null) {
            if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 262144) != 0) {
                while (pVar != null) {
                    if ((pVar.f7912c & 262144) != 0) {
                        androidx.compose.ui.p pVarC = pVar;
                        androidx.compose.runtime.collection.c cVar = null;
                        while (pVarC != null) {
                            if (pVarC instanceof b2) {
                                b2 b2Var = (b2) pVarC;
                                if (obj.equals(b2Var.m())) {
                                    return b2Var;
                                }
                            }
                            if ((pVarC.f7912c & 262144) != 0 && (pVarC instanceof j)) {
                                int i2 = 0;
                                for (androidx.compose.ui.p pVar2 = ((j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                    if ((pVar2.f7912c & 262144) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            pVarC = pVar2;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                            }
                                            if (pVarC != null) {
                                                cVar.b(pVarC);
                                                pVarC = null;
                                            }
                                            cVar.b(pVar2);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            pVarC = c(cVar);
                        }
                    }
                    pVar = pVar.f7914e;
                }
            }
            f0VarJ = f0VarJ.v();
            pVar = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(o oVar) {
        if (((androidx.compose.ui.p) oVar).f7911a.n) {
            g(oVar, 1).o1();
        }
    }

    public static final g1 g(i iVar, int i2) {
        g1 g1Var = ((androidx.compose.ui.p) iVar).f7911a.f7917h;
        g1Var.getClass();
        if (g1Var.h1() != iVar || !h1.g(i2)) {
            return g1Var;
        }
        g1 g1Var2 = g1Var.s;
        g1Var2.getClass();
        return g1Var2;
    }

    public static final androidx.compose.ui.graphics.g0 h(i iVar) {
        return k(iVar).getGraphicsContext();
    }

    public static final g1 i(i iVar) {
        if (!((androidx.compose.ui.p) iVar).f7911a.n) {
            androidx.compose.ui.internal.a.c("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        g1 g1VarG = g(iVar, 2);
        if (!g1VarG.h1().n) {
            androidx.compose.ui.internal.a.c("LayoutCoordinates is not attached.");
        }
        return g1VarG;
    }

    public static final f0 j(i iVar) {
        g1 g1Var = ((androidx.compose.ui.p) iVar).f7911a.f7917h;
        if (g1Var != null) {
            return g1Var.p;
        }
        throw androidx.camera.camera2.internal.l.A("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final o1 k(i iVar) {
        o1 o1Var = j(iVar).o;
        if (o1Var != null) {
            return o1Var;
        }
        throw androidx.camera.camera2.internal.l.A("This node does not have an owner.");
    }

    public static final void l(i iVar, Object obj, Function1 function1) {
        c1 c1Var;
        boolean z;
        if (!((androidx.compose.ui.p) iVar).f7911a.n) {
            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.p pVar = ((androidx.compose.ui.p) iVar).f7911a.f7914e;
        f0 f0VarJ = j(iVar);
        while (f0VarJ != null) {
            if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 262144) != 0) {
                while (pVar != null) {
                    if ((pVar.f7912c & 262144) != 0) {
                        androidx.compose.ui.p pVarC = pVar;
                        androidx.compose.runtime.collection.c cVar = null;
                        while (pVarC != null) {
                            if (pVarC instanceof b2) {
                                b2 b2Var = (b2) pVarC;
                                if (!(obj.equals(b2Var.m()) ? ((Boolean) function1.invoke(b2Var)).booleanValue() : true)) {
                                    return;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                            if (z) {
                                if (((pVarC.f7912c & 262144) != 0) && (pVarC instanceof j)) {
                                    int i2 = 0;
                                    for (androidx.compose.ui.p pVar2 = ((j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                        if ((pVar2.f7912c & 262144) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                pVarC = pVar2;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                }
                                                if (pVarC != null) {
                                                    cVar.b(pVarC);
                                                    pVarC = null;
                                                }
                                                cVar.b(pVar2);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                            }
                            pVarC = c(cVar);
                        }
                    }
                    pVar = pVar.f7914e;
                }
            }
            f0VarJ = f0VarJ.v();
            pVar = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(b2 b2Var, Function1 function1) {
        c1 c1Var;
        boolean z;
        androidx.compose.ui.p pVar = (androidx.compose.ui.p) b2Var;
        if (!pVar.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.p pVar2 = pVar.f7911a.f7914e;
        f0 f0VarJ = j(b2Var);
        while (f0VarJ != null) {
            if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 262144) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f7912c & 262144) != 0) {
                        androidx.compose.ui.p pVarC = pVar2;
                        androidx.compose.runtime.collection.c cVar = null;
                        while (pVarC != null) {
                            if (pVarC instanceof b2) {
                                b2 b2Var2 = (b2) pVarC;
                                if (!((Intrinsics.e(b2Var.m(), b2Var2.m()) && b2Var.getClass() == b2Var2.getClass()) ? ((Boolean) function1.invoke(b2Var2)).booleanValue() : true)) {
                                    return;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                            if (z) {
                                if (((pVarC.f7912c & 262144) != 0) && (pVarC instanceof j)) {
                                    int i2 = 0;
                                    for (androidx.compose.ui.p pVar3 = ((j) pVarC).p; pVar3 != null; pVar3 = pVar3.f7915f) {
                                        if ((pVar3.f7912c & 262144) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                pVarC = pVar3;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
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
                            }
                            pVarC = c(cVar);
                        }
                    }
                    pVar2 = pVar2.f7914e;
                }
            }
            f0VarJ = f0VarJ.v();
            pVar2 = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public static final void n(androidx.compose.ui.p pVar, String str, Function1 function1) {
        if (!pVar.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.c cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
        androidx.compose.ui.p pVar2 = pVar.f7911a;
        androidx.compose.ui.p pVar3 = pVar2.f7915f;
        if (pVar3 == null) {
            a(cVar, pVar2);
        } else {
            cVar.b(pVar3);
        }
        while (true) {
            int i2 = cVar.f6311c;
            if (i2 == 0) {
                return;
            }
            androidx.compose.ui.p pVar4 = (androidx.compose.ui.p) cVar.k(i2 - 1);
            if ((pVar4.f7913d & 262144) != 0) {
                androidx.compose.ui.p pVar5 = pVar4;
                while (true) {
                    if (pVar5 != null && pVar5.n) {
                        if ((pVar5.f7912c & 262144) != 0) {
                            ?? C = pVar5;
                            ?? cVar2 = 0;
                            while (C != 0) {
                                if (C instanceof b2) {
                                    b2 b2Var = (b2) C;
                                    TraversableNode$Companion$TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction = str.equals(b2Var.m()) ? (TraversableNode$Companion$TraverseDescendantsAction) function1.invoke(b2Var) : TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
                                    if (traversableNode$Companion$TraverseDescendantsAction != TraversableNode$Companion$TraverseDescendantsAction.CancelTraversal) {
                                        if (traversableNode$Companion$TraverseDescendantsAction == TraversableNode$Companion$TraverseDescendantsAction.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((C.f7912c & 262144) != 0 && (C instanceof j)) {
                                    androidx.compose.ui.p pVar6 = ((j) C).p;
                                    int i3 = 0;
                                    C = C;
                                    cVar2 = cVar2;
                                    while (pVar6 != null) {
                                        if ((pVar6.f7912c & 262144) != 0) {
                                            i3++;
                                            cVar2 = cVar2;
                                            if (i3 == 1) {
                                                C = pVar6;
                                            } else {
                                                if (cVar2 == 0) {
                                                    cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                }
                                                if (C != 0) {
                                                    cVar2.b(C);
                                                    C = 0;
                                                }
                                                cVar2.b(pVar6);
                                            }
                                        }
                                        pVar6 = pVar6.f7915f;
                                        C = C;
                                        cVar2 = cVar2;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                C = c(cVar2);
                            }
                        }
                        pVar5 = pVar5.f7915f;
                    }
                }
            }
            a(cVar, pVar4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [androidx.compose.ui.node.b2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static final void o(b2 b2Var, Function1 function1) {
        androidx.compose.ui.p pVar = (androidx.compose.ui.p) b2Var;
        if (!pVar.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.c cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
        androidx.compose.ui.p pVar2 = pVar.f7911a;
        androidx.compose.ui.p pVar3 = pVar2.f7915f;
        if (pVar3 == null) {
            a(cVar, pVar2);
        } else {
            cVar.b(pVar3);
        }
        while (true) {
            int i2 = cVar.f6311c;
            if (i2 == 0) {
                return;
            }
            androidx.compose.ui.p pVar4 = (androidx.compose.ui.p) cVar.k(i2 - 1);
            if ((pVar4.f7913d & 262144) != 0) {
                androidx.compose.ui.p pVar5 = pVar4;
                while (true) {
                    if (pVar5 != null && pVar5.n) {
                        if ((pVar5.f7912c & 262144) != 0) {
                            ?? C = pVar5;
                            ?? cVar2 = 0;
                            while (C != 0) {
                                if (C instanceof b2) {
                                    b2 b2Var2 = (b2) C;
                                    TraversableNode$Companion$TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction = (Intrinsics.e(b2Var.m(), b2Var2.m()) && b2Var.getClass() == b2Var2.getClass()) ? (TraversableNode$Companion$TraverseDescendantsAction) function1.invoke(b2Var2) : TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
                                    if (traversableNode$Companion$TraverseDescendantsAction != TraversableNode$Companion$TraverseDescendantsAction.CancelTraversal) {
                                        if (traversableNode$Companion$TraverseDescendantsAction == TraversableNode$Companion$TraverseDescendantsAction.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((C.f7912c & 262144) != 0 && (C instanceof j)) {
                                    androidx.compose.ui.p pVar6 = ((j) C).p;
                                    int i3 = 0;
                                    C = C;
                                    cVar2 = cVar2;
                                    while (pVar6 != null) {
                                        if ((pVar6.f7912c & 262144) != 0) {
                                            i3++;
                                            cVar2 = cVar2;
                                            if (i3 == 1) {
                                                C = pVar6;
                                            } else {
                                                if (cVar2 == 0) {
                                                    cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                }
                                                if (C != 0) {
                                                    cVar2.b(C);
                                                    C = 0;
                                                }
                                                cVar2.b(pVar6);
                                            }
                                        }
                                        pVar6 = pVar6.f7915f;
                                        C = C;
                                        cVar2 = cVar2;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                C = c(cVar2);
                            }
                        }
                        pVar5 = pVar5.f7915f;
                    }
                }
            }
            a(cVar, pVar4);
        }
    }
}
