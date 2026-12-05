package androidx.compose.ui.focus;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final r b = new r();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f6982c = new r();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f6983d = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f6984a = new androidx.compose.runtime.collection.c(new u[16]);

    public static boolean a(r rVar) {
        rVar.getClass();
        if (rVar == b) {
            defpackage.e.f("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return false;
        }
        if (rVar == f6982c) {
            defpackage.e.f("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return false;
        }
        androidx.compose.runtime.collection.c cVar = rVar.f6984a;
        int i2 = cVar.f6311c;
        if (i2 == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        Object[] objArr = cVar.f6310a;
        boolean z = false;
        for (int i3 = 0; i3 < i2; i3++) {
            androidx.compose.ui.node.i iVar = (u) objArr[i3];
            if (!((androidx.compose.ui.p) iVar).f7911a.n) {
                androidx.compose.ui.internal.a.c("visitChildren called on an unattached node");
            }
            androidx.compose.runtime.collection.c cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
            androidx.compose.ui.p pVar = ((androidx.compose.ui.p) iVar).f7911a;
            androidx.compose.ui.p pVar2 = pVar.f7915f;
            if (pVar2 == null) {
                androidx.compose.ui.node.k.a(cVar2, pVar);
            } else {
                cVar2.b(pVar2);
            }
            while (true) {
                int i4 = cVar2.f6311c;
                if (i4 == 0) {
                    break;
                }
                androidx.compose.ui.p pVarC = (androidx.compose.ui.p) cVar2.k(i4 - 1);
                if ((pVarC.f7913d & 1024) == 0) {
                    androidx.compose.ui.node.k.a(cVar2, pVarC);
                } else {
                    while (pVarC != null) {
                        if ((pVarC.f7912c & 1024) != 0) {
                            androidx.compose.runtime.collection.c cVar3 = null;
                            while (pVarC != null) {
                                if (pVarC instanceof z) {
                                    if (((z) pVarC).h1(7)) {
                                        z = true;
                                        break;
                                    }
                                } else if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                    int i5 = 0;
                                    for (androidx.compose.ui.p pVar3 = ((androidx.compose.ui.node.j) pVarC).p; pVar3 != null; pVar3 = pVar3.f7915f) {
                                        if ((pVar3.f7912c & 1024) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                pVarC = pVar3;
                                            } else {
                                                if (cVar3 == null) {
                                                    cVar3 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                }
                                                if (pVarC != null) {
                                                    cVar3.b(pVarC);
                                                    pVarC = null;
                                                }
                                                cVar3.b(pVar3);
                                            }
                                        }
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                pVarC = androidx.compose.ui.node.k.c(cVar3);
                            }
                            break;
                        }
                        pVarC = pVarC.f7915f;
                    }
                }
            }
        }
        return z;
    }
}
