package androidx.compose.ui.semantics;

import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.x1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.p f8246a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0 f8247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f8248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t f8249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8250f;

    public t(androidx.compose.ui.p pVar, boolean z, f0 f0Var, n nVar) {
        this.f8246a = pVar;
        this.b = z;
        this.f8247c = f0Var;
        this.f8248d = nVar;
        this.f8250f = f0Var.b;
    }

    public static /* synthetic */ List j(int i2, t tVar) {
        return tVar.i((i2 & 1) != 0 ? !tVar.b : false, (i2 & 2) == 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final androidx.compose.ui.geometry.c a(g1 g1Var) {
        ?? C;
        t tVarL = l();
        if (tVarL == null) {
            return androidx.compose.ui.geometry.c.f6992e;
        }
        androidx.compose.ui.p pVar = (androidx.compose.ui.p) tVarL.f8247c.G.f7783g;
        if ((pVar.f7913d & 8) == 0) {
            C = 0;
            break;
        }
        loop0: while (true) {
            if (pVar != null) {
                if ((pVar.f7912c & 8) != 0) {
                    C = pVar;
                    ?? cVar = 0;
                    while (C != 0) {
                        if (C instanceof x1) {
                            if (((x1) C).k()) {
                                break loop0;
                            }
                        } else if ((C.f7912c & 8) != 0 && (C instanceof androidx.compose.ui.node.j)) {
                            androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) C).p;
                            int i2 = 0;
                            C = C;
                            cVar = cVar;
                            while (pVar2 != null) {
                                if ((pVar2.f7912c & 8) != 0) {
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
                        C = androidx.compose.ui.node.k.c(cVar);
                    }
                }
                if ((pVar.f7913d & 8) != 0) {
                    pVar = pVar.f7915f;
                }
            }
            C = 0;
            break;
        }
        x1 x1Var = (x1) C;
        g1 g1VarG = x1Var != null ? androidx.compose.ui.node.k.g(x1Var, 8) : null;
        return g1VarG == null ? tVarL.a(g1Var) : g1VarG.G(g1Var, true);
    }

    public final t b(k kVar, Function1 function1) {
        n nVar = new n();
        nVar.f8242c = false;
        nVar.f8243d = false;
        function1.invoke(nVar);
        t tVar = new t(new s(function1), false, new f0(true, this.f8250f + (kVar != null ? 1000000000 : 2000000000)), nVar);
        tVar.f8249e = this;
        return tVar;
    }

    public final void c(f0 f0Var, ArrayList arrayList) {
        androidx.compose.runtime.collection.c cVarY = f0Var.y();
        Object[] objArr = cVarY.f6310a;
        int i2 = cVarY.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f0 f0Var2 = (f0) objArr[i3];
            if (f0Var2.H() && !f0Var2.R) {
                if (f0Var2.G.X(8)) {
                    arrayList.add(com.bumptech.glide.e.c(f0Var2, this.b));
                } else {
                    c(f0Var2, arrayList);
                }
            }
        }
    }

    public final g1 d() {
        if (!o()) {
            x1 x1VarF = f();
            return x1VarF != null ? androidx.compose.ui.node.k.g(x1VarF, 8) : (androidx.compose.ui.node.t) this.f8247c.G.f7780d;
        }
        t tVarL = l();
        if (tVarL != null) {
            return tVarL.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        s(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            t tVar = (t) arrayList.get(size2);
            if (tVar.p()) {
                arrayList2.add(tVar);
            } else if (!tVar.f8248d.f8243d) {
                tVar.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final x1 f() {
        ?? C;
        boolean z;
        boolean z2 = this.f8248d.f8242c;
        f0 f0Var = this.f8247c;
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        if (!z2) {
            androidx.compose.ui.p pVar = (androidx.compose.ui.p) f0Var.G.f7783g;
            if ((pVar.f7913d & 8) != 0) {
                loop3: while (pVar != null) {
                    if ((pVar.f7912c & 8) != 0) {
                        C = pVar;
                        ?? cVar = 0;
                        while (true) {
                            if (C != 0) {
                                if (C instanceof x1) {
                                    if (((x1) C).k()) {
                                        r4 = C;
                                    }
                                } else if ((C.f7912c & 8) != 0 && (C instanceof androidx.compose.ui.node.j)) {
                                    androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) C).p;
                                    int i2 = 0;
                                    C = C;
                                    cVar = cVar;
                                    while (pVar2 != null) {
                                        if ((pVar2.f7912c & 8) != 0) {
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
                                C = androidx.compose.ui.node.k.c(cVar);
                            }
                        }
                    }
                    if ((pVar.f7913d & 8) == 0) {
                        break;
                    }
                    pVar = pVar.f7915f;
                }
            }
        } else {
            androidx.compose.ui.p pVar3 = (androidx.compose.ui.p) f0Var.G.f7783g;
            if ((pVar3.f7913d & 8) != 0) {
                C = 0;
                while (pVar3 != null) {
                    if ((pVar3.f7912c & 8) != 0) {
                        androidx.compose.ui.p pVarC = pVar3;
                        androidx.compose.runtime.collection.c cVar2 = null;
                        while (pVarC != null) {
                            if (pVarC instanceof x1) {
                                x1 x1Var = (x1) pVarC;
                                ?? r0 = C;
                                if (x1Var.k()) {
                                    r0 = C;
                                    if (x1Var.L0()) {
                                        return x1Var;
                                    }
                                    if (C == 0) {
                                        r0 = x1Var;
                                    }
                                }
                                z = false;
                                C = r0;
                            } else {
                                z = true;
                                C = C;
                            }
                            if (z && (pVarC.f7912c & 8) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                int i3 = 0;
                                for (androidx.compose.ui.p pVar4 = ((androidx.compose.ui.node.j) pVarC).p; pVar4 != null; pVar4 = pVar4.f7915f) {
                                    if ((pVar4.f7912c & 8) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            pVarC = pVar4;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                            }
                                            if (pVarC != null) {
                                                cVar2.b(pVarC);
                                                pVarC = null;
                                            }
                                            cVar2.b(pVar4);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            pVarC = androidx.compose.ui.node.k.c(cVar2);
                        }
                    }
                    if ((pVar3.f7913d & 8) == 0) {
                        break;
                    }
                    pVar3 = pVar3.f7915f;
                    C = C;
                }
                r4 = C;
            }
        }
        return (x1) r4;
    }

    public final androidx.compose.ui.geometry.c g() {
        g1 g1VarD = d();
        if (g1VarD != null) {
            if (!g1VarD.h1().n) {
                g1VarD = null;
            }
            if (g1VarD != null) {
                return com.facebook.internal.x.O(g1VarD).G(g1VarD, true);
            }
        }
        return androidx.compose.ui.geometry.c.f6992e;
    }

    public final androidx.compose.ui.geometry.c h() {
        g1 g1VarD = d();
        if (g1VarD != null) {
            if (!g1VarD.h1().n) {
                g1VarD = null;
            }
            if (g1VarD != null) {
                return com.facebook.internal.x.q(g1VarD, true);
            }
        }
        return androidx.compose.ui.geometry.c.f6992e;
    }

    public final List i(boolean z, boolean z2) {
        if (!z && this.f8248d.f8243d) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        if (!p()) {
            return s(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final n k() {
        boolean zP = p();
        n nVar = this.f8248d;
        if (!zP) {
            return nVar;
        }
        n nVarB = nVar.b();
        r(new ArrayList(), nVarB);
        return nVarB;
    }

    public final t l() {
        f0 f0VarV;
        t tVar = this.f8249e;
        if (tVar != null) {
            return tVar;
        }
        boolean z = this.b;
        if (!z) {
            f0VarV = null;
            break;
        }
        f0VarV = this.f8247c.v();
        while (true) {
            if (f0VarV == null) {
                f0VarV = null;
                break;
            }
            n nVarX = f0VarV.x();
            if (nVarX != null && nVarX.f8242c) {
                break;
            }
            f0VarV = f0VarV.v();
        }
        if (f0VarV == null) {
            for (f0 f0VarV2 = this.f8247c.v(); f0VarV2 != null; f0VarV2 = f0VarV2.v()) {
                if (f0VarV2.G.X(8)) {
                    f0VarV = f0VarV2;
                }
            }
            f0VarV = null;
        }
        if (f0VarV == null) {
            return null;
        }
        return com.bumptech.glide.e.c(f0VarV, z);
    }

    public final long m() {
        g1 g1VarD = d();
        if (g1VarD == null) {
            return 0L;
        }
        if (!g1VarD.h1().n) {
            g1VarD = null;
        }
        if (g1VarD != null) {
            return g1VarD.e0(0L);
        }
        return 0L;
    }

    public final androidx.compose.ui.geometry.c n() {
        androidx.compose.ui.node.i iVarF = f();
        if (iVarF == null) {
            return ((androidx.compose.ui.node.t) this.f8247c.G.f7780d).D1();
        }
        return androidx.compose.ui.node.c0.b(((androidx.compose.ui.p) iVarF).f7911a, o.e(this.f8248d, m.b) != null, true);
    }

    public final boolean o() {
        return this.f8249e != null;
    }

    public final boolean p() {
        return this.b && this.f8248d.f8242c;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public final boolean q() {
        if (o() || !j(4, this).isEmpty()) {
            return false;
        }
        f0 f0VarV = this.f8247c.v();
        while (f0VarV != null) {
            n nVarX = f0VarV.x();
            if (nVarX != null && nVarX.f8242c) {
                if (f0VarV == null) {
                    return true;
                }
                return false;
            }
            f0VarV = f0VarV.v();
        }
        f0VarV = null;
        if (f0VarV == null) {
            return true;
        }
        return false;
    }

    public final void r(ArrayList arrayList, n nVar) {
        if (this.f8248d.f8243d) {
            return;
        }
        s(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            t tVar = (t) arrayList.get(size2);
            if (!tVar.p()) {
                nVar.d(tVar.f8248d);
                tVar.r(arrayList, nVar);
            }
        }
    }

    public final List s(ArrayList arrayList, boolean z) {
        if (o()) {
            return EmptyList.f87280a;
        }
        c(this.f8247c, arrayList);
        if (z) {
            a0 a0Var = w.z;
            n nVar = this.f8248d;
            final k kVar = (k) o.e(nVar, a0Var);
            if (kVar != null && nVar.f8242c && !arrayList.isEmpty()) {
                arrayList.add(b(kVar, new Function1<b0, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        y.l((b0) obj, kVar.f8227a);
                        return Unit.f87273a;
                    }
                }));
            }
            a0 a0Var2 = w.f8255a;
            if (nVar.f8241a.c(a0Var2) && !arrayList.isEmpty() && nVar.f8242c) {
                List list = (List) o.e(nVar, a0Var2);
                final String str = list != null ? (String) CollectionsKt.firstOrNull(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new Function1<b0, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            y.h((b0) obj, str);
                            return Unit.f87273a;
                        }
                    }));
                }
            }
        }
        return arrayList;
    }
}
