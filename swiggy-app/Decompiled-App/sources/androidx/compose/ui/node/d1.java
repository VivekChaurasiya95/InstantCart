package androidx.compose.ui.node;

/* JADX INFO: loaded from: classes.dex */
public final class d1 implements f1 {
    @Override // androidx.compose.ui.node.f1
    public final int a() {
        return 16;
    }

    @Override // androidx.compose.ui.node.f1
    public final void b(f0 f0Var, long j2, r rVar, int i2, boolean z) {
        f0Var.A(j2, rVar, i2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // androidx.compose.ui.node.f1
    public final boolean c(androidx.compose.ui.p pVar) {
        ?? cVar = 0;
        while (true) {
            int i2 = 0;
            if (pVar == 0) {
                return false;
            }
            if (pVar instanceof t1) {
                if (((t1) pVar).D()) {
                    return true;
                }
            } else if ((pVar.f7912c & 16) != 0 && (pVar instanceof j)) {
                androidx.compose.ui.p pVar2 = ((j) pVar).p;
                cVar = cVar;
                pVar = pVar;
                while (pVar2 != null) {
                    if ((pVar2.f7912c & 16) != 0) {
                        i2++;
                        cVar = cVar;
                        if (i2 == 1) {
                            pVar = pVar2;
                        } else {
                            if (cVar == 0) {
                                cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                            }
                            if (pVar != 0) {
                                cVar.b(pVar);
                                pVar = 0;
                            }
                            cVar.b(pVar2);
                        }
                    }
                    pVar2 = pVar2.f7915f;
                    cVar = cVar;
                    pVar = pVar;
                }
                if (i2 == 1) {
                }
            }
            pVar = k.c(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // androidx.compose.ui.node.f1
    public final boolean d(r rVar, f0 f0Var) {
        g1 g1Var = (g1) f0Var.G.f7781e;
        g1Var.getClass();
        androidx.compose.ui.p pVarJ1 = g1Var.j1(h1.g(16));
        if (pVarJ1 != null && pVarJ1.n) {
            if (!pVarJ1.f7911a.n) {
                androidx.compose.ui.internal.a.c("visitLocalDescendants called on an unattached node");
            }
            androidx.compose.ui.p pVar = pVarJ1.f7911a;
            if ((pVar.f7913d & 16) != 0) {
                while (pVar != null) {
                    if ((pVar.f7912c & 16) != 0) {
                        ?? C = pVar;
                        ?? cVar = 0;
                        while (C != 0) {
                            if (C instanceof t1) {
                                if (((t1) C).G0()) {
                                    rVar.f7872c = rVar.f7871a.b - 1;
                                    return true;
                                }
                            } else if ((C.f7912c & 16) != 0 && (C instanceof j)) {
                                androidx.compose.ui.p pVar2 = ((j) C).p;
                                int i2 = 0;
                                C = C;
                                cVar = cVar;
                                while (pVar2 != null) {
                                    if ((pVar2.f7912c & 16) != 0) {
                                        i2++;
                                        cVar = cVar;
                                        if (i2 == 1) {
                                            C = pVar2;
                                        } else {
                                            if (cVar == 0) {
                                                cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                            }
                                            if (C != 0) {
                                                cVar.b(C);
                                                C = 0;
                                            }
                                            cVar.b(pVar2);
                                        }
                                    }
                                    pVar2 = pVar2.f7915f;
                                    C = C;
                                    cVar = cVar;
                                }
                                if (i2 == 1) {
                                }
                            }
                            C = k.c(cVar);
                        }
                    }
                    pVar = pVar.f7915f;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.node.f1
    public final boolean e(f0 f0Var) {
        return true;
    }
}
