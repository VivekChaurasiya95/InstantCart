package androidx.compose.ui.focus;

import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.y1;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e0 {
    /* JADX WARN: Code duplicated, block: B:41:0x008b A[RETURN] */
    public static final boolean a(z zVar, Function1 function1) {
        FocusStateImpl focusStateImplF1 = zVar.f1();
        int[] iArr = d0.f6954a;
        int i2 = iArr[focusStateImplF1.ordinal()];
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3) {
                return f(zVar, function1);
            }
            if (i2 != 4) {
                androidx.work.impl.model.p.j();
                return false;
            }
            if (!f(zVar, function1)) {
                if (!(zVar.c1().f6971a ? ((Boolean) ((FocusOwnerImpl$focusSearch$1) function1).invoke(zVar)).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        z zVarD = t.d(zVar);
        if (zVarD == null) {
            defpackage.e.f("ActiveParent must have a focusedChild");
            return false;
        }
        int i3 = iArr[zVarD.f1().ordinal()];
        if (i3 == 1) {
            if (a(zVarD, function1) || c(zVar, zVarD, 2, function1) || (zVarD.c1().f6971a && ((Boolean) ((FocusOwnerImpl$focusSearch$1) function1).invoke(zVarD)).booleanValue())) {
                return true;
            }
            return false;
        }
        if (i3 == 2 || i3 == 3) {
            return c(zVar, zVarD, 2, function1);
        }
        if (i3 != 4) {
            androidx.work.impl.model.p.j();
            return false;
        }
        defpackage.e.f("ActiveParent must have a focusedChild");
        return false;
    }

    public static final boolean b(z zVar, Function1 function1) {
        int i2 = d0.f6954a[zVar.f1().ordinal()];
        if (i2 == 1) {
            z zVarD = t.d(zVar);
            if (zVarD != null) {
                return b(zVarD, function1) || c(zVar, zVarD, 1, function1);
            }
            defpackage.e.f("ActiveParent must have a focusedChild");
            return false;
        }
        if (i2 == 2 || i2 == 3) {
            return g(zVar, function1);
        }
        if (i2 == 4) {
            return zVar.c1().f6971a ? ((Boolean) ((FocusOwnerImpl$focusSearch$1) function1).invoke(zVar)).booleanValue() : g(zVar, function1);
        }
        androidx.work.impl.model.p.j();
        return false;
    }

    public static final boolean c(final z zVar, final z zVar2, final int i2, final Function1 function1) {
        if (h(zVar, zVar2, i2, function1)) {
            return true;
        }
        final z zVarI = ((m) androidx.compose.ui.node.k.k(zVar).getFocusOwner()).i();
        Boolean bool = (Boolean) h0.k(zVar, i2, new Function1<androidx.compose.ui.layout.j, Boolean>() { // from class: androidx.compose.ui.focus.OneDimensionalFocusSearchKt$generateAndSearchChildren$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.layout.j jVar = (androidx.compose.ui.layout.j) obj;
                z zVar3 = zVar;
                if (zVarI != ((m) androidx.compose.ui.node.k.k(zVar3).getFocusOwner()).i()) {
                    return Boolean.TRUE;
                }
                boolean zH = e0.h(zVar3, zVar2, i2, function1);
                Boolean boolValueOf = Boolean.valueOf(zH);
                if (zH || !jVar.a()) {
                    return boolValueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(q qVar) {
        if (!((androidx.compose.ui.p) qVar).f7911a.n) {
            androidx.compose.ui.internal.a.c("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.c cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
        androidx.compose.ui.p pVar = ((androidx.compose.ui.p) qVar).f7911a;
        androidx.compose.ui.p pVar2 = pVar.f7915f;
        if (pVar2 == null) {
            androidx.compose.ui.node.k.a(cVar, pVar);
        } else {
            cVar.b(pVar2);
        }
        while (true) {
            int i2 = cVar.f6311c;
            if (i2 == 0) {
                return;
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
                                z zVar = (z) pVarC;
                                h hVar = ((m) androidx.compose.ui.node.k.k(zVar).getFocusOwner()).f6965d;
                                if (hVar.f6959c.a(zVar)) {
                                    hVar.a();
                                }
                            } else if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                int i3 = 0;
                                for (androidx.compose.ui.p pVar3 = ((androidx.compose.ui.node.j) pVarC).p; pVar3 != null; pVar3 = pVar3.f7915f) {
                                    if ((pVar3.f7912c & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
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
                                if (i3 == 1) {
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

    public static final boolean e(z zVar, int i2, Function1 function1) {
        if (i2 == 1) {
            return b(zVar, function1);
        }
        if (i2 == 2) {
            return a(zVar, function1);
        }
        defpackage.e.f("This function should only be used for 1-D focus search");
        return false;
    }

    public static final boolean f(z zVar, Function1 function1) {
        Object[] objArr = new z[16];
        if (!zVar.f7911a.n) {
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
        int i2 = 0;
        while (true) {
            int i3 = cVar.f6311c;
            if (i3 == 0) {
                break;
            }
            androidx.compose.ui.p pVarC = (androidx.compose.ui.p) cVar.k(i3 - 1);
            if ((pVarC.f7913d & 1024) == 0) {
                androidx.compose.ui.node.k.a(cVar, pVarC);
            } else {
                while (pVarC != null) {
                    if ((pVarC.f7912c & 1024) != 0) {
                        androidx.compose.runtime.collection.c cVar2 = null;
                        while (pVarC != null) {
                            if (pVarC instanceof z) {
                                z zVar2 = (z) pVarC;
                                int i4 = i2 + 1;
                                if (objArr.length < i4) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i4, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i2] = zVar2;
                                i2 = i4;
                            } else if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                int i5 = 0;
                                for (androidx.compose.ui.p pVar3 = ((androidx.compose.ui.node.j) pVarC).p; pVar3 != null; pVar3 = pVar3.f7915f) {
                                    if ((pVar3.f7912c & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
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
                                if (i5 == 1) {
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
        Arrays.sort(objArr, 0, i2, c0.f6953a);
        int i6 = i2 - 1;
        if (i6 < objArr.length) {
            while (i6 >= 0) {
                z zVar3 = (z) objArr[i6];
                if (t.e(zVar3) && a(zVar3, function1)) {
                    return true;
                }
                i6--;
            }
        }
        return false;
    }

    public static final boolean g(z zVar, Function1 function1) {
        Object[] objArr = new z[16];
        if (!zVar.f7911a.n) {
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
        int i2 = 0;
        while (true) {
            int i3 = cVar.f6311c;
            if (i3 == 0) {
                break;
            }
            androidx.compose.ui.p pVarC = (androidx.compose.ui.p) cVar.k(i3 - 1);
            if ((pVarC.f7913d & 1024) == 0) {
                androidx.compose.ui.node.k.a(cVar, pVarC);
            } else {
                while (pVarC != null) {
                    if ((pVarC.f7912c & 1024) != 0) {
                        androidx.compose.runtime.collection.c cVar2 = null;
                        while (pVarC != null) {
                            if (pVarC instanceof z) {
                                z zVar2 = (z) pVarC;
                                int i4 = i2 + 1;
                                if (objArr.length < i4) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i4, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i2] = zVar2;
                                i2 = i4;
                            } else if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                int i5 = 0;
                                for (androidx.compose.ui.p pVar3 = ((androidx.compose.ui.node.j) pVarC).p; pVar3 != null; pVar3 = pVar3.f7915f) {
                                    if ((pVar3.f7912c & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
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
                                if (i5 == 1) {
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
        Arrays.sort(objArr, 0, i2, c0.f6953a);
        for (int i6 = 0; i6 < i2; i6++) {
            z zVar3 = (z) objArr[i6];
            if (t.e(zVar3) && b(zVar3, function1)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014c  */
    /* JADX WARN: Code duplicated, block: B:129:0x019e  */
    /* JADX WARN: Code duplicated, block: B:158:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x013a A[ADDED_TO_REGION, LOOP:6: B:92:0x013a->B:120:0x0187, LOOP_START, PHI: r13
  0x013a: PHI (r13v13 androidx.compose.ui.p) = (r13v7 androidx.compose.ui.p), (r13v14 androidx.compose.ui.p) binds: [B:91:0x0138, B:120:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x013c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0142  */
    /* JADX WARN: Code duplicated, block: B:97:0x0146  */
    public static final boolean h(z zVar, z zVar2, int i2, Function1 function1) {
        androidx.compose.ui.p pVar;
        androidx.compose.ui.p pVar2;
        androidx.compose.ui.node.f0 f0VarJ;
        c1 c1Var;
        androidx.compose.ui.p pVarC;
        androidx.compose.runtime.collection.c cVar;
        if (zVar.f1() != FocusStateImpl.ActiveParent) {
            defpackage.e.f("This function should only be used within a parent that has focus.");
            return false;
        }
        Object[] objArr = new z[16];
        if (!zVar.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.c cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
        androidx.compose.ui.p pVar3 = zVar.f7911a;
        androidx.compose.ui.p pVar4 = pVar3.f7915f;
        if (pVar4 == null) {
            androidx.compose.ui.node.k.a(cVar2, pVar3);
        } else {
            cVar2.b(pVar4);
        }
        int i3 = 0;
        while (true) {
            int i4 = cVar2.f6311c;
            pVar = null;
            if (i4 == 0) {
                break;
            }
            androidx.compose.ui.p pVarC2 = (androidx.compose.ui.p) cVar2.k(i4 - 1);
            if ((pVarC2.f7913d & 1024) == 0) {
                androidx.compose.ui.node.k.a(cVar2, pVarC2);
            } else {
                while (pVarC2 != null) {
                    if ((pVarC2.f7912c & 1024) != 0) {
                        androidx.compose.runtime.collection.c cVar3 = null;
                        while (pVarC2 != null) {
                            if (pVarC2 instanceof z) {
                                z zVar3 = (z) pVarC2;
                                int i5 = i3 + 1;
                                if (objArr.length < i5) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i5, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i3] = zVar3;
                                i3 = i5;
                            } else if ((pVarC2.f7912c & 1024) != 0 && (pVarC2 instanceof androidx.compose.ui.node.j)) {
                                int i6 = 0;
                                for (androidx.compose.ui.p pVar5 = ((androidx.compose.ui.node.j) pVarC2).p; pVar5 != null; pVar5 = pVar5.f7915f) {
                                    if ((pVar5.f7912c & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            pVarC2 = pVar5;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                            }
                                            if (pVarC2 != null) {
                                                cVar3.b(pVarC2);
                                                pVarC2 = null;
                                            }
                                            cVar3.b(pVar5);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            pVarC2 = androidx.compose.ui.node.k.c(cVar3);
                        }
                        break;
                    }
                    pVarC2 = pVarC2.f7915f;
                }
            }
        }
        Arrays.sort(objArr, 0, i3, c0.f6953a);
        if (i2 != 1) {
            if (i2 != 2) {
                defpackage.e.f("This function should only be used for 1-D focus search");
                return false;
            }
            IntRange intRangeK = kotlin.ranges.r.k(0, i3);
            int i7 = intRangeK.f87487a;
            int i8 = intRangeK.b;
            if (i7 <= i8) {
                boolean z = false;
                while (true) {
                    if (z) {
                        z zVar4 = (z) objArr[i8];
                        if (t.e(zVar4) && a(zVar4, function1)) {
                            return true;
                        }
                    }
                    if (Intrinsics.e(objArr[i8], zVar2)) {
                        z = true;
                    }
                    if (i8 == i7) {
                        break;
                    }
                    i8--;
                }
            }
            if (i2 != 1) {
                if (!zVar.f7911a.n) {
                    androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
                }
                pVar2 = zVar.f7911a.f7914e;
                f0VarJ = androidx.compose.ui.node.k.j(zVar);
                loop5: while (f0VarJ != null) {
                    if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 1024) != 0) {
                        while (pVar2 != null) {
                            if ((pVar2.f7912c & 1024) != 0) {
                                pVarC = pVar2;
                                cVar = null;
                                while (pVarC != null) {
                                    if (pVarC instanceof z) {
                                        pVar = pVarC;
                                        break loop5;
                                    }
                                    if ((pVarC.f7912c & 1024) == 0) {
                                    }
                                    pVarC = androidx.compose.ui.node.k.c(cVar);
                                }
                            }
                            pVar2 = pVar2.f7914e;
                        }
                    }
                    f0VarJ = f0VarJ.v();
                    if (f0VarJ != null) {
                    }
                }
                if (pVar != null) {
                    return ((Boolean) ((FocusOwnerImpl$focusSearch$1) function1).invoke(zVar)).booleanValue();
                }
            }
            return false;
        }
        IntRange intRangeK2 = kotlin.ranges.r.k(0, i3);
        int i9 = intRangeK2.f87487a;
        int i10 = intRangeK2.b;
        if (i9 <= i10) {
            boolean z2 = false;
            while (true) {
                if (z2) {
                    z zVar5 = (z) objArr[i9];
                    if (t.e(zVar5) && b(zVar5, function1)) {
                        return true;
                    }
                }
                if (Intrinsics.e(objArr[i9], zVar2)) {
                    z2 = true;
                }
                if (i9 == i10) {
                    break;
                }
                i9++;
            }
        }
        if (i2 != 1 && zVar.c1().f6971a) {
            if (!zVar.f7911a.n) {
                androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
            }
            pVar2 = zVar.f7911a.f7914e;
            f0VarJ = androidx.compose.ui.node.k.j(zVar);
            loop5: while (f0VarJ != null) {
                if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 1024) != 0) {
                    while (pVar2 != null) {
                        if ((pVar2.f7912c & 1024) != 0) {
                            pVarC = pVar2;
                            cVar = null;
                            while (pVarC != null) {
                                if (pVarC instanceof z) {
                                    pVar = pVarC;
                                    break loop5;
                                }
                                if ((pVarC.f7912c & 1024) == 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                    int i11 = 0;
                                    for (androidx.compose.ui.p pVar6 = ((androidx.compose.ui.node.j) pVarC).p; pVar6 != null; pVar6 = pVar6.f7915f) {
                                        if ((pVar6.f7912c & 1024) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                pVarC = pVar6;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                }
                                                if (pVarC != null) {
                                                    cVar.b(pVarC);
                                                    pVarC = null;
                                                }
                                                cVar.b(pVar6);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                pVarC = androidx.compose.ui.node.k.c(cVar);
                            }
                        }
                        pVar2 = pVar2.f7914e;
                    }
                }
                f0VarJ = f0VarJ.v();
                pVar2 = (f0VarJ != null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
            }
            if (pVar != null) {
                return ((Boolean) ((FocusOwnerImpl$focusSearch$1) function1).invoke(zVar)).booleanValue();
            }
        }
        return false;
    }
}
