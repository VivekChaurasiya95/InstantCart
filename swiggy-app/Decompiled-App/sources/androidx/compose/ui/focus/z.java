package androidx.compose.ui.focus;

import android.os.Trace;
import androidx.compose.runtime.w2;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.j1;
import androidx.compose.ui.node.y1;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final class z extends androidx.compose.ui.p implements androidx.compose.ui.node.h, androidx.compose.ui.node.v, j1, androidx.compose.ui.modifier.d, androidx.compose.ui.node.i {
    public final boolean o;
    public final Function2 p;
    public boolean q;
    public boolean r;
    public final int s;

    public z(int i2, int i3, Function2 function2) {
        i2 = (i3 & 1) != 0 ? 1 : i2;
        boolean z = (i3 & 2) == 0;
        function2 = (i3 & 4) != 0 ? null : function2;
        this.o = z;
        this.p = function2;
        this.s = i2;
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        g1();
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        int i2 = y.b[f1().ordinal()];
        if (i2 == 1 || i2 == 2) {
            m mVar = (m) androidx.compose.ui.node.k.k(this).getFocusOwner();
            mVar.e(8, true, false);
            if (this.o) {
                mVar.f6963a.E();
            }
            mVar.f6965d.a();
            return;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return;
            }
            androidx.work.impl.model.p.j();
            return;
        }
        j focusOwner = androidx.compose.ui.node.k.k(this).getFocusOwner();
        z zVarA = t.a(this);
        if (zVarA == null || !zVarA.o) {
            return;
        }
        m mVar2 = (m) focusOwner;
        mVar2.f6963a.E();
        mVar2.f6965d.a();
    }

    @Override // androidx.compose.ui.p
    public final void U0() {
        if (f1().isFocused()) {
            ((m) androidx.compose.ui.node.k.k(this).getFocusOwner()).e(8, true, true);
        }
    }

    public final boolean a1(int i2) {
        int i3 = y.f6986a[c.e(this, i2).ordinal()];
        if (i3 == 1) {
            return c.f(this);
        }
        if (i3 == 2) {
            return true;
        }
        if (i3 == 3 || i3 == 4) {
            return false;
        }
        androidx.work.impl.model.p.j();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void b1(FocusStateImpl focusStateImpl, FocusStateImpl focusStateImpl2) {
        c1 c1Var;
        Function2 function2;
        m mVar = (m) androidx.compose.ui.node.k.k(this).getFocusOwner();
        z zVarI = mVar.i();
        if (!Intrinsics.e(focusStateImpl, focusStateImpl2) && (function2 = this.p) != null) {
            function2.invoke(focusStateImpl, focusStateImpl2);
        }
        androidx.compose.ui.p pVar = this.f7911a;
        if (!pVar.n) {
            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.p pVar2 = this.f7911a;
        androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(this);
        while (f0VarJ != null) {
            if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 5120) != 0) {
                while (pVar2 != null) {
                    int i2 = pVar2.f7912c;
                    if ((i2 & 5120) != 0) {
                        if (pVar2 != pVar && (i2 & 1024) != 0) {
                            return;
                        }
                        if ((i2 & 4096) != 0) {
                            ?? C = pVar2;
                            ?? cVar = 0;
                            while (C != 0) {
                                if (C instanceof f) {
                                    f fVar = (f) C;
                                    if (zVarI == mVar.i()) {
                                        fVar.O(focusStateImpl2);
                                    }
                                } else if ((C.f7912c & 4096) != 0 && (C instanceof androidx.compose.ui.node.j)) {
                                    androidx.compose.ui.p pVar3 = ((androidx.compose.ui.node.j) C).p;
                                    int i3 = 0;
                                    C = C;
                                    cVar = cVar;
                                    while (pVar3 != null) {
                                        if ((pVar3.f7912c & 4096) != 0) {
                                            i3++;
                                            cVar = cVar;
                                            if (i3 == 1) {
                                                C = pVar3;
                                            } else {
                                                if (cVar == 0) {
                                                    cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                }
                                                if (C != 0) {
                                                    cVar.b(C);
                                                    C = 0;
                                                }
                                                cVar.b(pVar3);
                                            }
                                        }
                                        pVar3 = pVar3.f7915f;
                                        C = C;
                                        cVar = cVar;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                C = androidx.compose.ui.node.k.c(cVar);
                            }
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
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final p c1() {
        boolean z;
        c1 c1Var;
        p pVar = new p();
        pVar.f6971a = true;
        r rVar = r.b;
        pVar.b = rVar;
        pVar.f6972c = rVar;
        pVar.f6973d = rVar;
        pVar.f6974e = rVar;
        pVar.f6975f = rVar;
        pVar.f6976g = rVar;
        pVar.f6977h = rVar;
        pVar.f6978i = rVar;
        pVar.f6979j = FocusPropertiesImpl$onEnter$1.b;
        pVar.f6980k = FocusPropertiesImpl$onExit$1.b;
        pVar.f6981l = n.f6970a;
        int i2 = this.s;
        if (i2 == 1) {
            z = true;
        } else if (i2 == 0) {
            z = !(((androidx.compose.ui.input.a) ((w2) ((androidx.compose.ui.input.c) ((androidx.compose.ui.input.b) androidx.compose.ui.node.c0.a(this, i1.f8071m))).f7454a).getValue()).f7453a == 1);
        } else {
            if (i2 != 2) {
                defpackage.e.f("Unknown Focusability");
                return null;
            }
            z = false;
        }
        pVar.f6971a = z;
        androidx.compose.ui.p pVar2 = this.f7911a;
        if (!pVar2.n) {
            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.p pVar3 = this.f7911a;
        androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(this);
        loop0: while (f0VarJ != null) {
            if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 3072) != 0) {
                while (pVar3 != null) {
                    int i3 = pVar3.f7912c;
                    if ((i3 & 3072) != 0) {
                        if (pVar3 != pVar2 && (i3 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i3 & Barcode.FORMAT_PDF417) != 0) {
                            ?? cVar = 0;
                            ?? C = pVar3;
                            while (C != 0) {
                                if (C instanceof q) {
                                    ((q) C).e0(pVar);
                                } else if ((C.f7912c & Barcode.FORMAT_PDF417) != 0 && (C instanceof androidx.compose.ui.node.j)) {
                                    androidx.compose.ui.p pVar4 = ((androidx.compose.ui.node.j) C).p;
                                    int i4 = 0;
                                    C = C;
                                    cVar = cVar;
                                    while (pVar4 != null) {
                                        if ((pVar4.f7912c & Barcode.FORMAT_PDF417) != 0) {
                                            i4++;
                                            cVar = cVar;
                                            if (i4 == 1) {
                                                C = pVar4;
                                            } else {
                                                if (cVar == 0) {
                                                    cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                }
                                                if (C != 0) {
                                                    cVar.b(C);
                                                    C = 0;
                                                }
                                                cVar.b(pVar4);
                                            }
                                        }
                                        pVar4 = pVar4.f7915f;
                                        C = C;
                                        cVar = cVar;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                C = androidx.compose.ui.node.k.c(cVar);
                            }
                        }
                    }
                    pVar3 = pVar3.f7914e;
                }
            }
            f0VarJ = f0VarJ.v();
            pVar3 = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
        }
        return pVar;
    }

    public final androidx.compose.ui.geometry.c d1(androidx.compose.ui.layout.c0 c0Var) {
        androidx.compose.ui.geometry.c cVar = c1().f6981l;
        if (cVar != n.f6970a) {
            return c0Var == null ? cVar : cVar.i(c0Var.c(androidx.compose.ui.node.k.i(this), 0L, (6 & 4) != 0));
        }
        return c0Var != null ? c0Var.G(androidx.compose.ui.node.k.i(this), false) : kotlin.jvm.internal.u.a(0L, com.facebook.appevents.cloudbridge.c.g0(androidx.compose.ui.node.k.i(this).f7712c));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public final androidx.compose.foundation.lazy.layout.w e1() {
        c1 c1Var;
        ?? r4;
        if (!this.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.p pVar = this.f7911a.f7914e;
        androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(this);
        loop0: while (f0VarJ != null) {
            ?? r0 = pVar;
            if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 8388640) != 0) {
                while (r0 != 0) {
                    int i2 = r0.f7912c;
                    if ((i2 & 8388640) != 0) {
                        if ((8388608 & i2) != 0) {
                            if (!(r0 instanceof androidx.compose.ui.layout.l)) {
                                if (r0 instanceof androidx.compose.ui.node.j) {
                                    androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) r0).p;
                                    r0 = 0;
                                    while (pVar2 != null) {
                                        if (pVar2 instanceof androidx.compose.ui.layout.l) {
                                            r0 = pVar2;
                                        }
                                        pVar2 = pVar2.f7915f;
                                        r0 = r0;
                                    }
                                } else {
                                    r0 = 0;
                                }
                            }
                            androidx.compose.ui.layout.l lVar = (androidx.compose.ui.layout.l) r0;
                            if (lVar == null) {
                                break loop0;
                            }
                            return (androidx.compose.foundation.lazy.layout.w) lVar;
                        }
                        if ((i2 & 32) == 0) {
                            continue;
                        } else {
                            if (r0 instanceof androidx.compose.ui.modifier.d) {
                                r4 = r0;
                            } else if (r0 instanceof androidx.compose.ui.node.j) {
                                androidx.compose.ui.p pVar3 = ((androidx.compose.ui.node.j) r0).p;
                                r4 = 0;
                                while (pVar3 != null) {
                                    if (pVar3 instanceof androidx.compose.ui.modifier.d) {
                                        r4 = pVar3;
                                    }
                                    pVar3 = pVar3.f7915f;
                                    r4 = r4;
                                }
                            } else {
                                r4 = 0;
                            }
                            androidx.compose.ui.modifier.d dVar = (androidx.compose.ui.modifier.d) r4;
                            if (dVar != null && dVar.J().t(androidx.compose.ui.layout.k.a())) {
                                return (androidx.compose.foundation.lazy.layout.w) dVar.J().A(androidx.compose.ui.layout.k.a());
                            }
                        }
                    }
                    r0 = r0.f7914e;
                }
            }
            f0VarJ = f0VarJ.v();
            pVar = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
        }
        return null;
    }

    public final FocusStateImpl f1() {
        c1 c1Var;
        if (!this.n) {
            return FocusStateImpl.Inactive;
        }
        z zVarI = ((m) androidx.compose.ui.node.k.k(this).getFocusOwner()).i();
        if (zVarI == null) {
            return FocusStateImpl.Inactive;
        }
        if (this == zVarI) {
            return FocusStateImpl.Active;
        }
        if (zVarI.n) {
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
                            androidx.compose.runtime.collection.c cVar = null;
                            while (pVarC != null) {
                                if (pVarC instanceof z) {
                                    if (this == ((z) pVarC)) {
                                        return FocusStateImpl.ActiveParent;
                                    }
                                } else if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                    int i2 = 0;
                                    for (androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                        if ((pVar2.f7912c & 1024) != 0) {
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
                                pVarC = androidx.compose.ui.node.k.c(cVar);
                            }
                        }
                        pVar = pVar.f7914e;
                    }
                }
                f0VarJ = f0VarJ.v();
                pVar = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
            }
        }
        return FocusStateImpl.Inactive;
    }

    public final void g1() {
        int i2 = y.b[f1().ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3 || i2 == 4) {
                return;
            }
            androidx.work.impl.model.p.j();
            return;
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        androidx.compose.ui.node.c0.g(this, new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusTargetNode$invalidateFocus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ref$ObjectRef.f87429a = this.c1();
                return Unit.f87273a;
            }
        });
        Object obj = ref$ObjectRef.f87429a;
        if (obj == null) {
            Intrinsics.l("focusProperties");
            throw null;
        }
        if (((o) obj).c()) {
            return;
        }
        ((m) androidx.compose.ui.node.k.k(this).getFocusOwner()).c(true);
    }

    public final boolean h1(final int i2) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return c1().f6971a ? a1(i2) : h0.e(this, i2, new Function1<z, Boolean>() { // from class: androidx.compose.ui.focus.FocusTargetNode$requestFocus$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(((z) obj).a1(i2));
                }
            });
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.compose.ui.node.v
    public final void t(androidx.compose.ui.layout.c0 c0Var) {
    }
}
