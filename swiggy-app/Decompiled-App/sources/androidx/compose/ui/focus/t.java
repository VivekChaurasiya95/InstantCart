package androidx.compose.ui.focus;

import androidx.compose.ui.node.g1;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    public static final z a(z zVar) {
        z zVarI = ((m) androidx.compose.ui.node.k.k(zVar).getFocusOwner()).i();
        if (zVarI == null || !zVarI.n) {
            return null;
        }
        return zVarI;
    }

    public static final androidx.compose.ui.geometry.c b(z zVar) {
        g1 g1Var;
        if (zVar.n && (g1Var = zVar.f7917h) != null) {
            androidx.compose.ui.layout.c0 c0VarO = com.facebook.internal.x.O(g1Var);
            if (!c0VarO.f()) {
                c0VarO = null;
            }
            if (c0VarO != null) {
                return zVar.d1(c0VarO);
            }
        }
        return androidx.compose.ui.geometry.c.f6992e;
    }

    public static final androidx.compose.ui.q c(androidx.compose.ui.q qVar, r rVar) {
        return qVar.then(new s(rVar));
    }

    public static final z d(z zVar) {
        boolean z = zVar.f7911a.n;
        if (z) {
            if (!z) {
                androidx.compose.ui.internal.a.c("visitChildren called on an unattached node");
            }
            androidx.compose.runtime.collection.c cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
            androidx.compose.ui.p pVar = zVar.f7911a;
            androidx.compose.ui.p pVar2 = pVar.f7915f;
            if (pVar2 == null) {
                androidx.compose.ui.node.k.a(cVar, pVar);
            } else {
                cVar.b(pVar2);
            }
            while (true) {
                int i2 = cVar.f6311c;
                if (i2 == 0) {
                    break;
                }
                androidx.compose.ui.p pVarC = (androidx.compose.ui.p) cVar.k(i2 - 1);
                if ((pVarC.f7913d & 1024) == 0) {
                    androidx.compose.ui.node.k.a(cVar, pVarC);
                } else {
                    while (pVarC != null) {
                        if ((pVarC.f7912c & 1024) != 0) {
                            androidx.compose.runtime.collection.c cVar2 = null;
                            while (pVarC != null) {
                                if (pVarC instanceof z) {
                                    z zVar2 = (z) pVarC;
                                    if (zVar2.f7911a.n) {
                                        int i3 = b0.b[zVar2.f1().ordinal()];
                                        if (i3 == 1 || i3 == 2 || i3 == 3) {
                                            return zVar2;
                                        }
                                        if (i3 != 4) {
                                            androidx.work.impl.model.p.j();
                                            return null;
                                        }
                                    }
                                } else if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                    int i4 = 0;
                                    for (androidx.compose.ui.p pVar3 = ((androidx.compose.ui.node.j) pVarC).p; pVar3 != null; pVar3 = pVar3.f7915f) {
                                        if ((pVar3.f7912c & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                pVarC = pVar3;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                }
                                                if (pVarC != null) {
                                                    cVar2.b(pVarC);
                                                    pVarC = null;
                                                }
                                                cVar2.b(pVar3);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                pVarC = androidx.compose.ui.node.k.c(cVar2);
                            }
                            break;
                        }
                        pVarC = pVarC.f7915f;
                    }
                }
            }
        }
        return null;
    }

    public static final boolean e(z zVar) {
        androidx.compose.ui.node.f0 f0Var;
        g1 g1Var;
        androidx.compose.ui.node.f0 f0Var2;
        g1 g1Var2 = zVar.f7917h;
        return (g1Var2 == null || (f0Var = g1Var2.p) == null || !f0Var.I() || (g1Var = zVar.f7917h) == null || (f0Var2 = g1Var.p) == null || !f0Var2.H()) ? false : true;
    }
}
