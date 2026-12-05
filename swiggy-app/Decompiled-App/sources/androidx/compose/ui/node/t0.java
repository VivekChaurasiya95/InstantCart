package androidx.compose.ui.node;

import android.os.Trace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f7877a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7879d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.compose.ui.unit.b f7884i;
    public final m b = new m();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.impl.model.e f7880e = new androidx.work.impl.model.e(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f7881f = new androidx.compose.runtime.collection.c(new f0[16]);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7882g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f7883h = new androidx.compose.runtime.collection.c(new r0[16]);

    public t0(f0 f0Var) {
        this.f7877a = f0Var;
    }

    public static final boolean a(t0 t0Var, f0 f0Var, boolean z) {
        androidx.compose.ui.unit.b bVar;
        androidx.compose.ui.layout.s1 placementScope;
        t tVar;
        f0 f0VarV;
        f0 f0Var2 = t0Var.f7877a;
        boolean z2 = f0Var.R;
        j0 j0Var = f0Var.H;
        boolean zC = false;
        if (!z2 && k(f0Var)) {
            if (f0Var == f0Var2) {
                bVar = t0Var.f7884i;
                bVar.getClass();
            } else {
                bVar = null;
            }
            if (z) {
                zC = j0Var.f7822e ? c(f0Var, bVar) : false;
                if ((zC || j0Var.f7823f) && Intrinsics.e(f0Var.J(), Boolean.TRUE)) {
                    f0Var.K();
                }
            } else {
                boolean zD = f0Var.q() ? d(f0Var, bVar) : false;
                if (f0Var.p() && (f0Var == f0Var2 || ((f0VarV = f0Var.v()) != null && f0VarV.I() && j0Var.p.u))) {
                    if (f0Var == f0Var2) {
                        if (f0Var.D == LayoutNode$UsageByParent.NotUsed) {
                            f0Var.f();
                        }
                        f0 f0VarV2 = f0Var.v();
                        if (f0VarV2 == null || (tVar = (t) f0VarV2.G.f7780d) == null || (placementScope = tVar.f7851l) == null) {
                            placementScope = i0.a(f0Var).getPlacementScope();
                        }
                        androidx.compose.ui.layout.s1.k(placementScope, j0Var.p, 0, 0);
                    } else {
                        f0Var.S();
                    }
                    androidx.work.impl.model.e eVar = t0Var.f7880e;
                    eVar.getClass();
                    if (f0Var.Q > 0) {
                        ((androidx.compose.runtime.collection.c) eVar.b).b(f0Var);
                        f0Var.P = true;
                    }
                }
                zC = zD;
            }
            t0Var.e();
        }
        return zC;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static boolean c(f0 f0Var, androidx.compose.ui.unit.b bVar) throws Throwable {
        boolean zA1;
        f0 f0Var2 = f0Var.f7809i;
        j0 j0Var = f0Var.H;
        if (f0Var2 == null) {
            return false;
        }
        if (bVar == null) {
            q0 q0Var = j0Var.q;
            androidx.compose.ui.unit.b bVarI0 = q0Var != null ? q0Var.I0() : null;
            if (bVarI0 == null || f0Var.f7809i == null) {
                zA1 = false;
            } else {
                q0 q0Var2 = j0Var.q;
                q0Var2.getClass();
                zA1 = q0Var2.a1(bVarI0.f8722a);
            }
        } else if (f0Var2 != null) {
            q0 q0Var3 = j0Var.q;
            q0Var3.getClass();
            zA1 = q0Var3.a1(bVar.f8722a);
        } else {
            zA1 = false;
        }
        f0 f0VarV = f0Var.v();
        if (zA1 && f0VarV != null) {
            if (f0VarV.f7809i == null) {
                f0.W(f0VarV, false, 3);
                return zA1;
            }
            if (f0Var.s() == LayoutNode$UsageByParent.InMeasureBlock) {
                f0.U(f0VarV, false, 3);
                return zA1;
            }
            if (f0Var.s() == LayoutNode$UsageByParent.InLayoutBlock) {
                f0VarV.T(false);
            }
        }
        return zA1;
    }

    public static boolean d(f0 f0Var, androidx.compose.ui.unit.b bVar) throws Throwable {
        boolean zP;
        if (bVar != null) {
            if (f0Var.D == LayoutNode$UsageByParent.NotUsed) {
                f0Var.e();
            }
            zP = f0Var.H.p.O0(bVar.f8722a);
        } else {
            zP = f0.P(f0Var);
        }
        f0 f0VarV = f0Var.v();
        if (zP && f0VarV != null) {
            if (f0Var.r() == LayoutNode$UsageByParent.InMeasureBlock) {
                f0.W(f0VarV, false, 3);
                return zP;
            }
            if (f0Var.r() == LayoutNode$UsageByParent.InLayoutBlock) {
                f0VarV.V(false);
            }
        }
        return zP;
    }

    public static boolean i(f0 f0Var) {
        q0 q0Var;
        a aVarA;
        if (f0Var.H.f7822e) {
            return (f0Var.s() == LayoutNode$UsageByParent.NotUsed && ((q0Var = f0Var.H.q) == null || (aVarA = q0Var.a()) == null || !aVarA.f())) ? false : true;
        }
        return false;
    }

    public static boolean j(f0 f0Var) {
        if (!f0Var.q()) {
            return false;
        }
        do {
            if (f0Var.r() == LayoutNode$UsageByParent.NotUsed && !f0Var.H.p.y.f()) {
                f0 f0VarV = f0Var.v();
                if ((f0VarV != null ? f0VarV.H.f7821d : null) != LayoutNode$LayoutState.Measuring) {
                    return false;
                }
            }
            f0Var = f0Var.v();
            if (f0Var == null) {
                return false;
            }
        } while (!f0Var.I());
        return true;
    }

    public static boolean k(f0 f0Var) {
        q0 q0Var;
        a aVarA;
        j0 j0Var = f0Var.H;
        return f0Var.I() || j0Var.p.u || j(f0Var) || Intrinsics.e(f0Var.J(), Boolean.TRUE) || i(f0Var) || j0Var.p.y.f() || !((q0Var = j0Var.q) == null || (aVarA = q0Var.a()) == null || !aVarA.f());
    }

    public final void b(boolean z) {
        androidx.work.impl.model.e eVar = this.f7880e;
        if (z) {
            androidx.compose.runtime.collection.c cVar = (androidx.compose.runtime.collection.c) eVar.b;
            f0 f0Var = this.f7877a;
            if (f0Var.Q > 0) {
                cVar.g();
                cVar.b(f0Var);
                f0Var.P = true;
            }
        }
        if (((androidx.compose.runtime.collection.c) eVar.b).f6311c != 0) {
            Trace.beginSection("Compose:onPositionedCallbacks");
            try {
                eVar.f();
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void e() {
        androidx.compose.runtime.collection.c cVar = this.f7883h;
        int i2 = cVar.f6311c;
        if (i2 != 0) {
            Object[] objArr = cVar.f6310a;
            for (int i3 = 0; i3 < i2; i3++) {
                r0 r0Var = (r0) objArr[i3];
                if (r0Var.f7873a.H()) {
                    boolean z = r0Var.b;
                    f0 f0Var = r0Var.f7873a;
                    boolean z2 = r0Var.f7874c;
                    if (z) {
                        f0.U(f0Var, z2, 2);
                    } else {
                        f0.W(f0Var, z2, 2);
                    }
                }
            }
            cVar.g();
        }
    }

    public final void f(f0 f0Var) {
        androidx.compose.runtime.collection.c cVarZ = f0Var.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f0 f0Var2 = (f0) objArr[i3];
            if (Intrinsics.e(f0Var2.J(), Boolean.TRUE) && !f0Var2.R) {
                if (this.b.b(f0Var2)) {
                    f0Var2.K();
                }
                f(f0Var2);
            }
        }
    }

    public final void g(f0 f0Var, boolean z) {
        if (!this.f7878c) {
            androidx.compose.ui.internal.a.c("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? f0Var.H.f7822e : f0Var.q()) {
            androidx.compose.ui.internal.a.a("node not yet measured");
        }
        h(f0Var, z);
    }

    public final void h(f0 f0Var, boolean z) throws Throwable {
        q0 q0Var;
        a aVarA;
        androidx.compose.runtime.collection.c cVarZ = f0Var.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f0 f0Var2 = (f0) objArr[i3];
            if ((!z && (f0Var2.r() == LayoutNode$UsageByParent.InMeasureBlock || f0Var2.H.p.y.f())) || (z && (f0Var2.s() == LayoutNode$UsageByParent.InMeasureBlock || ((q0Var = f0Var2.H.q) != null && (aVarA = q0Var.a()) != null && aVarA.f())))) {
                boolean zF = c0.f(f0Var2);
                j0 j0Var = f0Var2.H;
                if (zF && !z) {
                    if (j0Var.f7822e && this.b.b(f0Var2)) {
                        o(f0Var2, true);
                    } else {
                        g(f0Var2, true);
                    }
                }
                if (z ? j0Var.f7822e : f0Var2.q()) {
                    o(f0Var2, z);
                }
                if (!(z ? j0Var.f7822e : f0Var2.q())) {
                    h(f0Var2, z);
                }
            }
        }
        if (z ? f0Var.H.f7822e : f0Var.q()) {
            o(f0Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v4 */
    public final boolean l(Function0 function0) {
        boolean z;
        androidx.compose.ui.p pVar;
        ?? C;
        boolean z2;
        f0 f0Var;
        boolean z3;
        boolean zO;
        m mVar = this.b;
        f0 f0Var2 = this.f7877a;
        if (!f0Var2.H()) {
            androidx.compose.ui.internal.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!f0Var2.I()) {
            androidx.compose.ui.internal.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f7878c) {
            androidx.compose.ui.internal.a.a("performMeasureAndLayout called during measure layout");
        }
        int i2 = 0;
        if (this.f7884i != null) {
            this.f7878c = true;
            this.f7879d = true;
            try {
                boolean zC = mVar.c();
                androidx.appcompat.app.v vVar = mVar.f7838a;
                if (zC) {
                    z = false;
                    while (true) {
                        androidx.appcompat.app.v vVar2 = mVar.f7839c;
                        androidx.appcompat.app.v vVar3 = mVar.b;
                        if (!((SortedSet) vVar.b).isEmpty()) {
                            f0Var = (f0) ((SortedSet) vVar.b).first();
                            vVar.u(f0Var);
                            z3 = f0Var.f7809i != null;
                            z2 = false;
                        } else if (!((SortedSet) vVar3.b).isEmpty()) {
                            f0Var = (f0) ((SortedSet) vVar3.b).first();
                            vVar3.u(f0Var);
                            z3 = f0Var.f7809i != null;
                            z2 = true;
                        } else {
                            if (((SortedSet) vVar2.b).isEmpty()) {
                                break;
                            }
                            f0 f0Var3 = (f0) ((SortedSet) vVar2.b).first();
                            vVar2.u(f0Var3);
                            z2 = true;
                            f0Var = f0Var3;
                            z3 = false;
                        }
                        if (z2) {
                            zO = a(this, f0Var, z3);
                        } else {
                            zO = o(f0Var, z3);
                            if (f0Var.H.f7823f) {
                                mVar.a(f0Var, Invalidation.LookaheadPlacement);
                            }
                            if (f0Var.p()) {
                                mVar.a(f0Var, Invalidation.Placement);
                            }
                        }
                        if (f0Var == f0Var2 && zO) {
                            z = true;
                        }
                    }
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    z = false;
                }
                this.f7878c = false;
                this.f7879d = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.f7878c = false;
                    this.f7879d = false;
                    throw th2;
                }
            }
        } else {
            z = false;
        }
        androidx.compose.runtime.collection.c cVar = this.f7881f;
        Object[] objArr = cVar.f6310a;
        int i3 = cVar.f6311c;
        int i4 = 0;
        while (i4 < i3) {
            c1 c1Var = ((f0) objArr[i4]).G;
            t tVar = (t) c1Var.f7780d;
            boolean zG = h1.g(4194304);
            if (zG) {
                pVar = tVar.X;
            } else {
                pVar = tVar.X.f7914e;
                if (pVar == null) {
                }
                i4++;
                i2 = 0;
            }
            Function1 function1 = g1.Q;
            androidx.compose.ui.p pVarJ1 = tVar.j1(zG);
            while (pVarJ1 != null && (pVarJ1.f7913d & 4194304) != 0) {
                if ((pVarJ1.f7912c & 4194304) != 0) {
                    ?? r12 = pVarJ1;
                    ?? cVar2 = 0;
                    while (r12 != 0) {
                        if (r12 instanceof v) {
                            ((v) r12).t((t) c1Var.f7780d);
                        } else {
                            if ((r12.f7912c & 4194304) != 0 && (r12 instanceof j)) {
                                androidx.compose.ui.p pVar2 = ((j) r12).p;
                                int i5 = i2;
                                C = r12;
                                cVar2 = cVar2;
                                while (pVar2 != null) {
                                    if ((pVar2.f7912c & 4194304) != 0) {
                                        i5++;
                                        cVar2 = cVar2;
                                        if (i5 == 1) {
                                            C = pVar2;
                                        } else {
                                            if (cVar2 == 0) {
                                                cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                            }
                                            if (C != 0) {
                                                cVar2.b(C);
                                                C = 0;
                                            }
                                            cVar2.b(pVar2);
                                        }
                                    }
                                    pVar2 = pVar2.f7915f;
                                    C = C;
                                    cVar2 = cVar2;
                                }
                                if (i5 == 1) {
                                }
                            }
                            i2 = 0;
                            r12 = C;
                            cVar2 = cVar2;
                        }
                        C = k.c(cVar2);
                        i2 = 0;
                        r12 = C;
                        cVar2 = cVar2;
                    }
                }
                if (pVarJ1 == pVar) {
                    break;
                }
                pVarJ1 = pVarJ1.f7915f;
                i2 = 0;
            }
            i4++;
            i2 = 0;
        }
        cVar.g();
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v6 */
    public final void m(f0 f0Var, long j2) {
        androidx.compose.ui.p pVar;
        boolean z = f0Var.R;
        j0 j0Var = f0Var.H;
        if (z) {
            return;
        }
        f0 f0Var2 = this.f7877a;
        if (f0Var == f0Var2) {
            androidx.compose.ui.internal.a.a("measureAndLayout called on root");
        }
        if (!f0Var2.H()) {
            androidx.compose.ui.internal.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!f0Var2.I()) {
            androidx.compose.ui.internal.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f7878c) {
            androidx.compose.ui.internal.a.a("performMeasureAndLayout called during measure layout");
        }
        if (this.f7884i != null) {
            this.f7878c = true;
            this.f7879d = false;
            try {
                m mVar = this.b;
                mVar.f7838a.u(f0Var);
                mVar.b.u(f0Var);
                mVar.f7839c.u(f0Var);
                if (c(f0Var, new androidx.compose.ui.unit.b(j2)) || j0Var.f7823f) {
                    if (Intrinsics.e(f0Var.J(), Boolean.TRUE)) {
                        f0Var.K();
                    }
                }
                f(f0Var);
                if (f0Var.D == LayoutNode$UsageByParent.NotUsed) {
                    f0Var.e();
                }
                boolean zO0 = j0Var.p.O0(j2);
                f0 f0VarV = f0Var.v();
                if (zO0 && f0VarV != null) {
                    if (f0Var.r() == LayoutNode$UsageByParent.InMeasureBlock) {
                        f0.W(f0VarV, false, 3);
                    } else if (f0Var.r() == LayoutNode$UsageByParent.InLayoutBlock) {
                        f0VarV.V(false);
                    }
                }
                if (f0Var.p() && f0Var.I()) {
                    f0Var.S();
                    androidx.work.impl.model.e eVar = this.f7880e;
                    eVar.getClass();
                    if (f0Var.Q > 0) {
                        ((androidx.compose.runtime.collection.c) eVar.b).b(f0Var);
                        f0Var.P = true;
                    }
                }
                e();
                this.f7878c = false;
                this.f7879d = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.f7878c = false;
                    this.f7879d = false;
                    throw th2;
                }
            }
        }
        androidx.compose.runtime.collection.c cVar = this.f7881f;
        Object[] objArr = cVar.f6310a;
        int i2 = cVar.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            c1 c1Var = ((f0) objArr[i3]).G;
            t tVar = (t) c1Var.f7780d;
            boolean zG = h1.g(4194304);
            if (zG) {
                pVar = tVar.X;
            } else {
                pVar = tVar.X.f7914e;
                if (pVar == null) {
                }
            }
            Function1 function1 = g1.Q;
            for (androidx.compose.ui.p pVarJ1 = tVar.j1(zG); pVarJ1 != null && (pVarJ1.f7913d & 4194304) != 0; pVarJ1 = pVarJ1.f7915f) {
                if ((pVarJ1.f7912c & 4194304) != 0) {
                    ?? C = pVarJ1;
                    ?? cVar2 = 0;
                    while (C != 0) {
                        if (C instanceof v) {
                            ((v) C).t((t) c1Var.f7780d);
                        } else if ((C.f7912c & 4194304) != 0 && (C instanceof j)) {
                            androidx.compose.ui.p pVar2 = ((j) C).p;
                            int i4 = 0;
                            C = C;
                            cVar2 = cVar2;
                            while (pVar2 != null) {
                                if ((pVar2.f7912c & 4194304) != 0) {
                                    i4++;
                                    cVar2 = cVar2;
                                    if (i4 == 1) {
                                        C = pVar2;
                                    } else {
                                        if (cVar2 == 0) {
                                            cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                        }
                                        if (C != 0) {
                                            cVar2.b(C);
                                            C = 0;
                                        }
                                        cVar2.b(pVar2);
                                    }
                                }
                                pVar2 = pVar2.f7915f;
                                C = C;
                                cVar2 = cVar2;
                            }
                            if (i4 == 1) {
                            }
                        }
                        C = k.c(cVar2);
                    }
                }
                if (pVarJ1 == pVar) {
                    break;
                }
            }
        }
        cVar.g();
    }

    public final void n() {
        m mVar = this.b;
        if (mVar.c()) {
            f0 f0Var = this.f7877a;
            if (!f0Var.H()) {
                androidx.compose.ui.internal.a.a("performMeasureAndLayout called with unattached root");
            }
            if (!f0Var.I()) {
                androidx.compose.ui.internal.a.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.f7878c) {
                androidx.compose.ui.internal.a.a("performMeasureAndLayout called during measure layout");
            }
            if (this.f7884i != null) {
                this.f7878c = true;
                this.f7879d = false;
                try {
                    if ((((SortedSet) mVar.f7839c.b).isEmpty() || ((SortedSet) mVar.f7838a.b).isEmpty()) ? false : true) {
                        if (f0Var.f7809i != null) {
                            q(f0Var, true);
                        } else {
                            p(f0Var);
                        }
                    }
                    q(f0Var, false);
                    this.f7878c = false;
                    this.f7879d = false;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        this.f7878c = false;
                        this.f7879d = false;
                        throw th2;
                    }
                }
            }
        }
    }

    public final boolean o(f0 f0Var, boolean z) throws Throwable {
        androidx.compose.ui.unit.b bVar;
        boolean zD = false;
        if (!f0Var.R && k(f0Var)) {
            if (f0Var == this.f7877a) {
                bVar = this.f7884i;
                bVar.getClass();
            } else {
                bVar = null;
            }
            if (z) {
                if (f0Var.H.f7822e) {
                    zD = c(f0Var, bVar);
                }
            } else if (f0Var.q()) {
                zD = d(f0Var, bVar);
            }
            e();
        }
        return zD;
    }

    public final void p(f0 f0Var) throws Throwable {
        androidx.compose.runtime.collection.c cVarZ = f0Var.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f0 f0Var2 = (f0) objArr[i3];
            if (f0Var2.r() == LayoutNode$UsageByParent.InMeasureBlock || f0Var2.H.p.y.f()) {
                if (c0.f(f0Var2)) {
                    q(f0Var2, true);
                } else {
                    p(f0Var2);
                }
            }
        }
    }

    public final void q(f0 f0Var, boolean z) throws Throwable {
        androidx.compose.ui.unit.b bVar;
        if (f0Var.R) {
            return;
        }
        if (f0Var == this.f7877a) {
            bVar = this.f7884i;
            bVar.getClass();
        } else {
            bVar = null;
        }
        if (z) {
            c(f0Var, bVar);
        } else {
            d(f0Var, bVar);
        }
    }

    public final boolean r(f0 f0Var, boolean z) {
        int i2 = s0.f7875a[f0Var.H.f7821d.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3 || i2 == 4) {
                this.f7883h.b(new r0(f0Var, false, z));
            } else {
                if (i2 != 5) {
                    androidx.work.impl.model.p.j();
                    return false;
                }
                if (!f0Var.q() || z) {
                    f0Var.H.p.v = true;
                    if (!f0Var.R && (f0Var.I() || j(f0Var))) {
                        f0 f0VarV = f0Var.v();
                        if (f0VarV == null || !f0VarV.q()) {
                            this.b.a(f0Var, Invalidation.Measurement);
                        }
                        if (!this.f7879d) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void s(long j2) {
        androidx.compose.ui.unit.b bVar = this.f7884i;
        if (bVar == null ? false : androidx.compose.ui.unit.b.c(bVar.f8722a, j2)) {
            return;
        }
        if (this.f7878c) {
            androidx.compose.ui.internal.a.a("updateRootConstraints called while measuring");
        }
        this.f7884i = new androidx.compose.ui.unit.b(j2);
        f0 f0Var = this.f7877a;
        f0 f0Var2 = f0Var.f7809i;
        j0 j0Var = f0Var.H;
        if (f0Var2 != null) {
            j0Var.f7822e = true;
        }
        j0Var.p.v = true;
        this.b.a(f0Var, f0Var2 != null ? Invalidation.LookaheadMeasurement : Invalidation.Measurement);
    }
}
