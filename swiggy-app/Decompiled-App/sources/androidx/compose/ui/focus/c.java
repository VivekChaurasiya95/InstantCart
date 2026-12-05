package androidx.compose.ui.focus;

import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.y1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final boolean a(z zVar, boolean z) {
        int i2 = a0.f6951a[zVar.f1().ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                return z;
            }
            if (i2 == 3) {
                z zVarD = t.d(zVar);
                if (!(zVarD != null ? a(zVarD, z) : true)) {
                    return false;
                }
                zVar.b1(FocusStateImpl.ActiveParent, FocusStateImpl.Inactive);
                return true;
            }
            if (i2 != 4) {
                androidx.work.impl.model.p.j();
                return false;
            }
        }
        return true;
    }

    public static final androidx.compose.ui.q b(androidx.compose.ui.q qVar, Function1 function1) {
        return qVar.then(new b(function1));
    }

    public static final CustomDestinationResult c(z zVar, int i2) {
        int i3 = a0.f6951a[zVar.f1().ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                return CustomDestinationResult.Cancelled;
            }
            if (i3 == 3) {
                z zVarD = t.d(zVar);
                if (zVarD == null) {
                    com.google.gson.internal.c.t("ActiveParent with no focused child");
                    return null;
                }
                CustomDestinationResult customDestinationResultC = c(zVarD, i2);
                CustomDestinationResult customDestinationResult = CustomDestinationResult.None;
                CustomDestinationResult customDestinationResult2 = customDestinationResultC != customDestinationResult ? customDestinationResultC : null;
                if (customDestinationResult2 != null) {
                    return customDestinationResult2;
                }
                if (zVar.q) {
                    return customDestinationResult;
                }
                zVar.q = true;
                try {
                    p pVarC1 = zVar.c1();
                    a aVar = new a(i2);
                    m mVar = (m) androidx.compose.ui.node.k.k(zVar).getFocusOwner();
                    z zVarI = mVar.i();
                    pVarC1.f6980k.invoke(aVar);
                    z zVarI2 = mVar.i();
                    if (aVar.b) {
                        r rVar = r.b;
                        return CustomDestinationResult.Cancelled;
                    }
                    if (zVarI == zVarI2 || zVarI2 == null) {
                        return customDestinationResult;
                    }
                    return r.f6983d == r.f6982c ? CustomDestinationResult.Cancelled : CustomDestinationResult.Redirected;
                } finally {
                    zVar.q = false;
                }
            }
            if (i3 != 4) {
                androidx.work.impl.model.p.j();
                return null;
            }
        }
        return CustomDestinationResult.None;
    }

    public static final CustomDestinationResult d(z zVar, int i2) {
        if (!zVar.r) {
            zVar.r = true;
            try {
                p pVarC1 = zVar.c1();
                a aVar = new a(i2);
                m mVar = (m) androidx.compose.ui.node.k.k(zVar).getFocusOwner();
                z zVarI = mVar.i();
                pVarC1.f6979j.invoke(aVar);
                z zVarI2 = mVar.i();
                if (aVar.b) {
                    r rVar = r.b;
                    return CustomDestinationResult.Cancelled;
                }
                if (zVarI != zVarI2 && zVarI2 != null) {
                    return r.f6983d == r.f6982c ? CustomDestinationResult.Cancelled : CustomDestinationResult.Redirected;
                }
            } finally {
                zVar.r = false;
            }
        }
        return CustomDestinationResult.None;
    }

    public static final CustomDestinationResult e(z zVar, int i2) {
        androidx.compose.ui.p pVarC;
        c1 c1Var;
        int i3 = a0.f6951a[zVar.f1().ordinal()];
        if (i3 == 1 || i3 == 2) {
            return CustomDestinationResult.None;
        }
        if (i3 == 3) {
            z zVarD = t.d(zVar);
            if (zVarD != null) {
                return c(zVarD, i2);
            }
            com.google.gson.internal.c.t("ActiveParent with no focused child");
            return null;
        }
        if (i3 != 4) {
            androidx.work.impl.model.p.j();
            return null;
        }
        if (!zVar.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.p pVar = zVar.f7911a.f7914e;
        androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(zVar);
        loop0: while (true) {
            if (f0VarJ == null) {
                pVarC = null;
                break;
            }
            if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 1024) != 0) {
                while (pVar != null) {
                    if ((pVar.f7912c & 1024) != 0) {
                        pVarC = pVar;
                        androidx.compose.runtime.collection.c cVar = null;
                        while (pVarC != null) {
                            if (pVarC instanceof z) {
                                break loop0;
                            }
                            if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                int i4 = 0;
                                for (androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                    if ((pVar2.f7912c & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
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
                                if (i4 == 1) {
                                }
                            }
                            pVarC = androidx.compose.ui.node.k.c(cVar);
                        }
                    }
                    pVar = pVar.f7914e;
                }
            }
            f0VarJ = f0VarJ.v();
            pVar = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
        }
        z zVar2 = (z) pVarC;
        if (zVar2 == null) {
            return CustomDestinationResult.None;
        }
        int i5 = a0.f6951a[zVar2.f1().ordinal()];
        if (i5 == 1) {
            return d(zVar2, i2);
        }
        if (i5 == 2) {
            return CustomDestinationResult.Cancelled;
        }
        if (i5 == 3) {
            return e(zVar2, i2);
        }
        if (i5 != 4) {
            androidx.work.impl.model.p.j();
            return null;
        }
        CustomDestinationResult customDestinationResultE = e(zVar2, i2);
        CustomDestinationResult customDestinationResult = customDestinationResultE != CustomDestinationResult.None ? customDestinationResultE : null;
        return customDestinationResult == null ? d(zVar2, i2) : customDestinationResult;
    }

    public static final boolean f(final z zVar) {
        androidx.compose.runtime.collection.c cVar;
        c1 c1Var;
        boolean z;
        c1 c1Var2;
        m mVar = (m) androidx.compose.ui.node.k.k(zVar).getFocusOwner();
        z zVarI = mVar.i();
        FocusStateImpl focusStateImplF1 = zVar.f1();
        if (zVarI == zVar) {
            zVar.b1(focusStateImplF1, focusStateImplF1);
            return true;
        }
        if ((zVarI == null || zVarI.o) && !zVar.o && !((m) androidx.compose.ui.node.k.k(zVar).getFocusOwner()).f6963a.E()) {
            return false;
        }
        if (zVarI != null) {
            cVar = new androidx.compose.runtime.collection.c(new z[16]);
            if (!zVarI.f7911a.n) {
                androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.p pVar = zVarI.f7911a.f7914e;
            androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(zVarI);
            while (f0VarJ != null) {
                if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 1024) != 0) {
                    while (pVar != null) {
                        if ((pVar.f7912c & 1024) != 0) {
                            androidx.compose.ui.p pVarC = pVar;
                            androidx.compose.runtime.collection.c cVar2 = null;
                            while (pVarC != null) {
                                if (pVarC instanceof z) {
                                    cVar.b((z) pVarC);
                                } else if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                    int i2 = 0;
                                    for (androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                        if ((pVar2.f7912c & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                pVarC = pVar2;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                }
                                                if (pVarC != null) {
                                                    cVar2.b(pVarC);
                                                    pVarC = null;
                                                }
                                                cVar2.b(pVar2);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                pVarC = androidx.compose.ui.node.k.c(cVar2);
                            }
                        }
                        pVar = pVar.f7914e;
                    }
                }
                f0VarJ = f0VarJ.v();
                pVar = (f0VarJ == null || (c1Var2 = f0VarJ.G) == null) ? null : (y1) c1Var2.f7782f;
            }
        } else {
            cVar = null;
        }
        Object[] objArr = new z[16];
        Object[] objArr2 = new z[16];
        if (!zVar.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.p pVar3 = zVar.f7911a.f7914e;
        androidx.compose.ui.node.f0 f0VarJ2 = androidx.compose.ui.node.k.j(zVar);
        boolean z2 = true;
        int i3 = 0;
        int i4 = 0;
        while (f0VarJ2 != null) {
            if ((((androidx.compose.ui.p) f0VarJ2.G.f7783g).f7913d & 1024) != 0) {
                while (pVar3 != null) {
                    if ((pVar3.f7912c & 1024) != 0) {
                        androidx.compose.ui.p pVarC2 = pVar3;
                        androidx.compose.runtime.collection.c cVar3 = null;
                        while (pVarC2 != null) {
                            if (pVarC2 instanceof z) {
                                z zVar2 = (z) pVarC2;
                                if (Intrinsics.e(cVar != null ? Boolean.valueOf(cVar.j(zVar2)) : null, Boolean.TRUE)) {
                                    int i5 = i3 + 1;
                                    if (objArr.length < i5) {
                                        int length = objArr.length;
                                        Object[] objArr3 = new Object[Math.max(i5, length * 2)];
                                        System.arraycopy(objArr, 0, objArr3, 0, length);
                                        objArr = objArr3;
                                    }
                                    objArr[i3] = zVar2;
                                    i3 = i5;
                                } else {
                                    mVar = mVar;
                                    int i6 = i4 + 1;
                                    if (objArr2.length < i6) {
                                        int length2 = objArr2.length;
                                        Object[] objArr4 = new Object[Math.max(i6, length2 * 2)];
                                        System.arraycopy(objArr2, 0, objArr4, 0, length2);
                                        objArr2 = objArr4;
                                    }
                                    objArr2[i4] = zVar2;
                                    i4 = i6;
                                }
                                if (zVar2 == zVarI) {
                                    z2 = false;
                                }
                                z = false;
                            } else {
                                mVar = mVar;
                                z = true;
                            }
                            if (z && (pVarC2.f7912c & 1024) != 0 && (pVarC2 instanceof androidx.compose.ui.node.j)) {
                                int i7 = 0;
                                for (androidx.compose.ui.p pVar4 = ((androidx.compose.ui.node.j) pVarC2).p; pVar4 != null; pVar4 = pVar4.f7915f) {
                                    if ((pVar4.f7912c & 1024) != 0) {
                                        int i8 = i7 + 1;
                                        if (i8 == 1) {
                                            pVarC2 = pVar4;
                                            i8 = i8;
                                        } else {
                                            androidx.compose.runtime.collection.c cVar4 = cVar3 == null ? new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]) : cVar3;
                                            if (pVarC2 != null) {
                                                cVar4.b(pVarC2);
                                                pVarC2 = null;
                                            }
                                            cVar4.b(pVar4);
                                            cVar3 = cVar4;
                                        }
                                        i7 = i8;
                                    }
                                }
                                if (i7 != 1) {
                                    pVarC2 = androidx.compose.ui.node.k.c(cVar3);
                                }
                            } else {
                                pVarC2 = androidx.compose.ui.node.k.c(cVar3);
                            }
                        }
                    }
                    pVar3 = pVar3.f7914e;
                    mVar = mVar;
                }
            }
            m mVar2 = mVar;
            f0VarJ2 = f0VarJ2.v();
            pVar3 = (f0VarJ2 == null || (c1Var = f0VarJ2.G) == null) ? null : (y1) c1Var.f7782f;
            mVar = mVar2;
        }
        m mVar3 = mVar;
        if (z2 && zVarI != null && !a(zVarI, false)) {
            return false;
        }
        androidx.compose.ui.node.c0.g(zVar, new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusTransactionsKt$grantFocus$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                zVar.c1();
                return Unit.f87273a;
            }
        });
        int i9 = a0.f6951a[zVar.f1().ordinal()];
        if (i9 != 1 && i9 != 2) {
            if (i9 != 3 && i9 != 4) {
                androidx.work.impl.model.p.j();
                return false;
            }
            ((m) androidx.compose.ui.node.k.k(zVar).getFocusOwner()).l(zVar);
        }
        if (z2 && zVarI != null) {
            zVarI.b1(FocusStateImpl.Active, FocusStateImpl.Inactive);
        }
        if (cVar != null) {
            int i10 = cVar.f6311c - 1;
            Object[] objArr5 = cVar.f6310a;
            if (i10 < objArr5.length) {
                while (i10 >= 0) {
                    z zVar3 = (z) objArr5[i10];
                    if (mVar3.i() != zVar) {
                        return false;
                    }
                    zVar3.b1(FocusStateImpl.ActiveParent, FocusStateImpl.Inactive);
                    i10--;
                }
            }
        }
        int i11 = i4 - 1;
        if (i11 < objArr2.length) {
            while (i11 >= 0) {
                z zVar4 = (z) objArr2[i11];
                if (mVar3.i() != zVar) {
                    return false;
                }
                zVar4.b1(zVar4 == zVarI ? FocusStateImpl.Active : FocusStateImpl.Inactive, FocusStateImpl.ActiveParent);
                i11--;
            }
        }
        if (mVar3.i() != zVar) {
            return false;
        }
        zVar.b1(focusStateImplF1, FocusStateImpl.Active);
        return mVar3.i() == zVar;
    }
}
