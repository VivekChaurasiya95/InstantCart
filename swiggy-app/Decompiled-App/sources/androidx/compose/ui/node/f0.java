package androidx.compose.ui.node;

import androidx.compose.runtime.w2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.unit.LayoutDirection;
import com.newrelic.agent.android.logging.MessageValidator;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements androidx.compose.runtime.k, p1, g {
    public static final Function0 T = null;
    public LayoutDirection A;
    public r2 B;
    public androidx.compose.runtime.w C;
    public LayoutNode$UsageByParent D;
    public LayoutNode$UsageByParent E;
    public boolean F;
    public final c1 G;
    public final j0 H;
    public androidx.compose.ui.layout.t0 I;
    public g1 J;
    public boolean K;
    public androidx.compose.ui.q L;
    public androidx.compose.ui.q M;
    public Function1 N;
    public Function1 O;
    public boolean P;
    public int Q;
    public boolean R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7802a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f0 f7809i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7810j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.work.impl.model.c f7811k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.compose.runtime.collection.c f7812l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7813m;
    public f0 n;
    public o1 o;
    public androidx.compose.ui.viewinterop.c p;
    public int q;
    public boolean r;
    public boolean s;
    public androidx.compose.ui.semantics.n t;
    public boolean u;
    public final androidx.compose.runtime.collection.c v;
    public boolean w;
    public androidx.compose.ui.layout.z0 x;
    public androidx.compose.foundation.text.input.internal.n y;
    public androidx.compose.ui.unit.d z;
    public static final b0 S = new b0("Undefined intrinsics block and it is required");
    public static final a0 U = new a0();
    public static final androidx.compose.runtime.j0 V = new androidx.compose.runtime.j0(1);

    public f0(boolean z, int i2) {
        this.f7802a = z;
        this.b = i2;
        this.f7804d = 9223372034707292159L;
        this.f7805e = true;
        this.f7806f = true;
        this.f7811k = new androidx.work.impl.model.c(new androidx.compose.runtime.collection.c(new f0[16]), new LayoutNode$_foldedChildren$1(this));
        this.v = new androidx.compose.runtime.collection.c(new f0[16]);
        this.w = true;
        this.x = S;
        this.z = i0.f7816a;
        this.A = LayoutDirection.Ltr;
        this.B = U;
        androidx.compose.runtime.w.M0.getClass();
        this.C = androidx.compose.runtime.v.b;
        LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.NotUsed;
        this.D = layoutNode$UsageByParent;
        this.E = layoutNode$UsageByParent;
        this.G = new c1(this);
        this.H = new j0(this);
        this.K = true;
        this.L = androidx.compose.ui.n.b;
    }

    public static boolean P(f0 f0Var) {
        v0 v0Var = f0Var.H.p;
        androidx.compose.ui.unit.b bVar = v0Var.f7898j ? new androidx.compose.ui.unit.b(v0Var.f7713d) : null;
        if (bVar == null) {
            f0Var.getClass();
            return false;
        }
        if (f0Var.D == LayoutNode$UsageByParent.NotUsed) {
            f0Var.e();
        }
        return f0Var.H.p.O0(bVar.f8722a);
    }

    public static void U(f0 f0Var, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        boolean z2 = (i2 & 2) != 0;
        boolean z3 = (i2 & 4) != 0;
        if (f0Var.f7809i == null) {
            androidx.compose.ui.internal.a.c("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        o1 o1Var = f0Var.o;
        if (o1Var == null || f0Var.r || f0Var.f7802a) {
            return;
        }
        ((androidx.compose.ui.platform.u) o1Var).z(f0Var, true, z, z2);
        if (z3) {
            q0 q0Var = f0Var.H.q;
            q0Var.getClass();
            q0Var.N0(z);
        }
    }

    public static void W(f0 f0Var, boolean z, int i2) {
        o1 o1Var;
        f0 f0VarV;
        if ((i2 & 1) != 0) {
            z = false;
        }
        boolean z2 = (i2 & 2) != 0;
        boolean z3 = (i2 & 4) != 0;
        if (f0Var.r || f0Var.f7802a || (o1Var = f0Var.o) == null) {
            return;
        }
        ((androidx.compose.ui.platform.u) o1Var).z(f0Var, false, z, z2);
        if (z3) {
            j0 j0Var = f0Var.H.p.f7894f;
            f0 f0VarV2 = j0Var.f7819a.v();
            LayoutNode$UsageByParent layoutNode$UsageByParent = j0Var.f7819a.D;
            if (f0VarV2 == null || layoutNode$UsageByParent == LayoutNode$UsageByParent.NotUsed) {
                return;
            }
            while (f0VarV2.D == layoutNode$UsageByParent && (f0VarV = f0VarV2.v()) != null) {
                f0VarV2 = f0VarV;
            }
            int i3 = u0.b[layoutNode$UsageByParent.ordinal()];
            if (i3 == 1) {
                W(f0VarV2, z, 6);
            } else if (i3 == 2) {
                f0VarV2.V(z);
            } else {
                defpackage.e.f("Intrinsics isn't used by the parent");
            }
        }
    }

    public static void X(f0 f0Var) {
        j0 j0Var = f0Var.H;
        if (e0.f7791a[j0Var.f7821d.ordinal()] != 1) {
            androidx.core.view.d2.n(j0Var.f7821d, "Unexpected state ");
            return;
        }
        if (j0Var.f7822e) {
            U(f0Var, true, 6);
            return;
        }
        if (j0Var.f7823f) {
            f0Var.T(true);
        }
        if (f0Var.q()) {
            W(f0Var, true, 6);
        } else if (f0Var.p()) {
            f0Var.V(true);
        }
    }

    private final String j(f0 f0Var) {
        StringBuilder sb = new StringBuilder("Cannot insert ");
        sb.append(f0Var);
        sb.append(" because it already has a parent or an owner. This tree: ");
        sb.append(g(0));
        sb.append(" Other tree: ");
        f0 f0Var2 = f0Var.n;
        sb.append(f0Var2 != null ? f0Var2.g(0) : null);
        return sb.toString();
    }

    public final void A(long j2, r rVar, int i2, boolean z) {
        c1 c1Var = this.G;
        g1 g1Var = (g1) c1Var.f7781e;
        Function1 function1 = g1.Q;
        ((g1) c1Var.f7781e).m1(g1.V, g1Var.e1(j2, true), rVar, i2, z);
    }

    public final void B(int i2, f0 f0Var) {
        if (f0Var.n != null && f0Var.o != null) {
            androidx.compose.ui.internal.a.c(j(f0Var));
        }
        f0Var.n = this;
        androidx.work.impl.model.c cVar = this.f7811k;
        ((androidx.compose.runtime.collection.c) cVar.f12620a).a(i2, f0Var);
        ((LayoutNode$_foldedChildren$1) ((Function0) cVar.b)).invoke();
        O();
        if (f0Var.f7802a) {
            this.f7810j++;
        }
        G();
        o1 o1Var = this.o;
        if (o1Var != null) {
            f0Var.d(o1Var);
        }
        if (f0Var.H.f7829l > 0) {
            j0 j0Var = this.H;
            j0Var.c(j0Var.f7829l + 1);
        }
        if (f0Var.Q > 0) {
            d0(this.Q + 1);
        }
    }

    public final void C() {
        if (this.K) {
            c1 c1Var = this.G;
            g1 g1Var = (t) c1Var.f7780d;
            g1 g1Var2 = ((g1) c1Var.f7781e).t;
            this.J = null;
            while (!Intrinsics.e(g1Var, g1Var2)) {
                if ((g1Var != null ? g1Var.O : null) != null) {
                    this.J = g1Var;
                    break;
                }
                g1Var = g1Var != null ? g1Var.t : null;
            }
            this.K = false;
        }
        g1 g1Var3 = this.J;
        if (g1Var3 != null && g1Var3.O == null) {
            throw androidx.camera.camera2.internal.l.A("layer was not set. This error is usually caused by operating off of the UI thread. Did you call invalidate() instead of postInvalidate()?");
        }
        if (g1Var3 != null) {
            g1Var3.o1();
            return;
        }
        f0 f0VarV = v();
        if (f0VarV != null) {
            f0VarV.C();
            return;
        }
        o1 o1Var = this.o;
        if (o1Var != null) {
            ((androidx.compose.ui.platform.u) o1Var).invalidate();
        }
    }

    public final void D() {
        c1 c1Var = this.G;
        g1 g1Var = (g1) c1Var.f7781e;
        t tVar = (t) c1Var.f7780d;
        while (g1Var != tVar) {
            g1Var.getClass();
            z zVar = (z) g1Var;
            n1 n1Var = zVar.O;
            if (n1Var != null) {
                ((androidx.compose.ui.platform.o1) n1Var).c();
            }
            g1Var = zVar.s;
        }
        n1 n1Var2 = ((t) c1Var.f7780d).O;
        if (n1Var2 != null) {
            ((androidx.compose.ui.platform.o1) n1Var2).c();
        }
    }

    public final void E() {
        if (this.f7802a) {
            f0 f0VarV = v();
            if (f0VarV != null) {
                f0VarV.E();
                return;
            }
            return;
        }
        if (this.f7809i != null) {
            U(this, false, 7);
        } else {
            W(this, false, 7);
        }
    }

    public final void F() {
        if (this.u) {
            return;
        }
        if (((b1) this.G.f7779c).f7915f != null || this.M != null) {
            this.s = true;
            return;
        }
        androidx.compose.ui.semantics.n nVar = this.t;
        this.u = true;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = new androidx.compose.ui.semantics.n();
        q1 snapshotObserver = i0.a(this).getSnapshotObserver();
        snapshotObserver.f7864a.d(new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNode$calculateSemanticsConfiguration$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0 */
            /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.p] */
            /* JADX WARN: Type inference failed for: r2v10 */
            /* JADX WARN: Type inference failed for: r2v11 */
            /* JADX WARN: Type inference failed for: r2v3 */
            /* JADX WARN: Type inference failed for: r2v4, types: [androidx.compose.ui.p] */
            /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v6 */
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
            /* JADX WARN: Type inference failed for: r4v11 */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                c1 c1Var = this.b.G;
                if ((((androidx.compose.ui.p) c1Var.f7783g).f7913d & 8) != 0) {
                    for (androidx.compose.ui.p pVar = (y1) c1Var.f7782f; pVar != null; pVar = pVar.f7914e) {
                        if ((pVar.f7912c & 8) != 0) {
                            ?? C = pVar;
                            ?? cVar = 0;
                            while (C != 0) {
                                if (C instanceof x1) {
                                    x1 x1Var = (x1) C;
                                    boolean zY = x1Var.y();
                                    Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                                    if (zY) {
                                        androidx.compose.ui.semantics.n nVar2 = new androidx.compose.ui.semantics.n();
                                        ref$ObjectRef2.f87429a = nVar2;
                                        nVar2.f8243d = true;
                                    }
                                    if (x1Var.L0()) {
                                        ((androidx.compose.ui.semantics.n) ref$ObjectRef2.f87429a).f8242c = true;
                                    }
                                    x1Var.I0((androidx.compose.ui.semantics.b0) ref$ObjectRef2.f87429a);
                                } else if ((C.f7912c & 8) != 0 && (C instanceof j)) {
                                    androidx.compose.ui.p pVar2 = ((j) C).p;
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
                                C = k.c(cVar);
                            }
                        }
                    }
                }
                return Unit.f87273a;
            }
        }, this, snapshotObserver.f7866d);
        this.u = false;
        this.t = (androidx.compose.ui.semantics.n) ref$ObjectRef.f87429a;
        this.s = false;
        o1 o1VarA = i0.a(this);
        o1VarA.getSemanticsOwner().b(this, nVar);
        ((androidx.compose.ui.platform.u) o1VarA).B();
    }

    public final void G() {
        f0 f0Var;
        if (this.f7810j > 0) {
            this.f7813m = true;
        }
        if (!this.f7802a || (f0Var = this.n) == null) {
            return;
        }
        f0Var.G();
    }

    public final boolean H() {
        return this.o != null;
    }

    public final boolean I() {
        return this.H.p.t;
    }

    public final Boolean J() {
        q0 q0Var = this.H.q;
        if (q0Var != null) {
            return Boolean.valueOf(q0Var.P0());
        }
        return null;
    }

    public final void K() {
        if (this.D == LayoutNode$UsageByParent.NotUsed) {
            f();
        }
        q0 q0Var = this.H.q;
        q0Var.getClass();
        q0Var.b1();
    }

    public final void L(int i2, int i3, int i4) {
        if (i2 == i3) {
            return;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = i2 > i3 ? i2 + i5 : i2;
            int i7 = i2 > i3 ? i3 + i5 : (i3 + i4) - 2;
            androidx.work.impl.model.c cVar = this.f7811k;
            androidx.compose.runtime.collection.c cVar2 = (androidx.compose.runtime.collection.c) cVar.f12620a;
            Function0 function0 = (Function0) cVar.b;
            Object objK = cVar2.k(i6);
            ((LayoutNode$_foldedChildren$1) function0).invoke();
            ((androidx.compose.runtime.collection.c) cVar.f12620a).a(i7, (f0) objK);
            ((LayoutNode$_foldedChildren$1) function0).invoke();
        }
        O();
        G();
        E();
    }

    public final void M(f0 f0Var) {
        if (f0Var.H.f7829l > 0) {
            j0 j0Var = this.H;
            j0Var.c(j0Var.f7829l - 1);
        }
        if (this.o != null) {
            f0Var.h();
        }
        f0Var.n = null;
        if (f0Var.Q > 0) {
            d0(this.Q - 1);
        }
        ((g1) f0Var.G.f7781e).t = null;
        if (f0Var.f7802a) {
            this.f7810j--;
            androidx.compose.runtime.collection.c cVar = (androidx.compose.runtime.collection.c) f0Var.f7811k.f12620a;
            Object[] objArr = cVar.f6310a;
            int i2 = cVar.f6311c;
            for (int i3 = 0; i3 < i2; i3++) {
                ((g1) ((f0) objArr[i3]).G.f7781e).t = null;
            }
        }
        G();
        O();
    }

    public final void N(g1 g1Var) {
        o1 o1Var = this.o;
        androidx.compose.ui.spatial.b rectManager = o1Var != null ? o1Var.getRectManager() : null;
        j0 j0Var = this.H;
        boolean z = j0Var.f7821d != LayoutNode$LayoutState.Idle || q() || p();
        if (this.f7807g && rectManager != null) {
            if (g1Var == ((g1) this.G.f7781e)) {
                this.f7806f = true;
                if (!z) {
                    rectManager.f(this);
                }
            } else {
                this.f7805e = true;
                androidx.compose.runtime.collection.c cVarZ = z();
                Object[] objArr = cVarZ.f6310a;
                int i2 = cVarZ.f6311c;
                for (int i3 = 0; i3 < i2; i3++) {
                    f0 f0Var = (f0) objArr[i3];
                    f0Var.f7806f = true;
                    if (!z) {
                        rectManager.f(f0Var);
                    }
                }
                if (this.f7807g) {
                    rectManager.f8275e = true;
                    androidx.compose.runtime.snapshots.x xVar = rectManager.b;
                    int i4 = this.b & 33554431;
                    long[] jArr = (long[]) xVar.b;
                    int i5 = xVar.f6788a;
                    for (int i6 = 0; i6 < jArr.length - 2 && i6 < i5; i6 += 3) {
                        int i7 = i6 + 2;
                        long j2 = jArr[i7];
                        if ((((int) j2) & 33554431) == i4) {
                            jArr[i7] = (((j2 >> 63) & 1) << 60) | j2;
                            break;
                        }
                    }
                }
                rectManager.i();
            }
        }
        j0Var.p.P0();
    }

    public final void O() {
        if (!this.f7802a) {
            this.w = true;
            return;
        }
        f0 f0VarV = v();
        if (f0VarV != null) {
            f0VarV.O();
        }
    }

    public final void Q() {
        androidx.work.impl.model.c cVar = this.f7811k;
        int i2 = ((androidx.compose.runtime.collection.c) cVar.f12620a).f6311c;
        while (true) {
            i2--;
            androidx.compose.runtime.collection.c cVar2 = (androidx.compose.runtime.collection.c) cVar.f12620a;
            if (-1 >= i2) {
                cVar2.g();
                ((LayoutNode$_foldedChildren$1) ((Function0) cVar.b)).invoke();
                return;
            }
            M((f0) cVar2.f6310a[i2]);
        }
    }

    public final void R(int i2, int i3) {
        if (i3 < 0) {
            androidx.compose.ui.internal.a.a("count (" + i3 + ") must be greater than 0");
        }
        int i4 = (i3 + i2) - 1;
        if (i2 > i4) {
            return;
        }
        while (true) {
            androidx.work.impl.model.c cVar = this.f7811k;
            M((f0) ((androidx.compose.runtime.collection.c) cVar.f12620a).f6310a[i4]);
            Object objK = ((androidx.compose.runtime.collection.c) cVar.f12620a).k(i4);
            ((LayoutNode$_foldedChildren$1) ((Function0) cVar.b)).invoke();
            if (i4 == i2) {
                return;
            } else {
                i4--;
            }
        }
    }

    public final void S() {
        f0 f0VarV;
        if (this.D == LayoutNode$UsageByParent.NotUsed) {
            f();
        }
        v0 v0Var = this.H.p;
        j0 j0Var = v0Var.f7894f;
        try {
            v0Var.f7895g = true;
            if (!v0Var.f7899k) {
                androidx.compose.ui.internal.a.c("replace called on unplaced item");
            }
            boolean z = v0Var.t;
            v0Var.M0(v0Var.n, v0Var.q, v0Var.o, v0Var.p);
            if (z && !v0Var.G && (f0VarV = j0Var.f7819a.v()) != null) {
                f0VarV.V(false);
            }
            v0Var.f7895g = false;
        } catch (Throwable th) {
            try {
                j0Var.f7819a.Z(th);
                throw null;
            } catch (Throwable th2) {
                v0Var.f7895g = false;
                throw th2;
            }
        }
    }

    public final void T(boolean z) {
        o1 o1Var;
        if (this.f7802a || (o1Var = this.o) == null) {
            return;
        }
        ((androidx.compose.ui.platform.u) o1Var).A(this, true, z);
    }

    public final void V(boolean z) {
        o1 o1Var;
        if (this.f7802a || (o1Var = this.o) == null) {
            return;
        }
        ((androidx.compose.ui.platform.u) o1Var).A(this, false, z);
    }

    public final void Y() {
        androidx.compose.runtime.collection.c cVarZ = z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f0 f0Var = (f0) objArr[i3];
            LayoutNode$UsageByParent layoutNode$UsageByParent = f0Var.E;
            f0Var.D = layoutNode$UsageByParent;
            if (layoutNode$UsageByParent != LayoutNode$UsageByParent.NotUsed) {
                f0Var.Y();
            }
        }
    }

    public final void Z(Throwable th) throws Throwable {
        androidx.compose.runtime.w wVar = this.C;
        z2 z2VarA = androidx.compose.runtime.tooling.f.a();
        androidx.compose.runtime.internal.k kVar = (androidx.compose.runtime.internal.k) wVar;
        kVar.getClass();
        androidx.compose.runtime.tooling.d dVar = (androidx.compose.runtime.tooling.d) androidx.compose.runtime.t.u(kVar, z2VarA);
        if (dVar == null) {
            throw th;
        }
        in.swiggy.android.instamart_widgets.di.b.g0(th, new androidx.activity.compose.g(10, (androidx.compose.runtime.tooling.e) dVar, this));
        throw th;
    }

    @Override // androidx.compose.runtime.k
    public final void a() {
        androidx.compose.ui.autofill.c cVar;
        androidx.compose.ui.viewinterop.c cVar2 = this.p;
        if (cVar2 != null) {
            cVar2.a();
        }
        androidx.compose.ui.layout.t0 t0Var = this.I;
        if (t0Var != null) {
            t0Var.a();
        }
        this.R = true;
        androidx.compose.ui.p pVar = (y1) this.G.f7782f;
        for (androidx.compose.ui.p pVar2 = pVar; pVar2 != null; pVar2 = pVar2.f7914e) {
            if (pVar2.n) {
                pVar2.V0();
            }
        }
        for (androidx.compose.ui.p pVar3 = pVar; pVar3 != null; pVar3 = pVar3.f7914e) {
            if (pVar3.n) {
                pVar3.X0();
            }
        }
        while (pVar != null) {
            if (pVar.n) {
                pVar.R0();
            }
            pVar = pVar.f7914e;
        }
        if (H()) {
            this.t = null;
            this.s = false;
        }
        o1 o1Var = this.o;
        if (o1Var != null) {
            androidx.compose.ui.platform.u uVar = (androidx.compose.ui.platform.u) o1Var;
            if (androidx.compose.ui.platform.u.f() && (cVar = uVar.N) != null && cVar.f6867h.g(this.b)) {
                cVar.f6861a.h(cVar.f6862c, this.b, false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final void a0(androidx.compose.runtime.w wVar) {
        this.C = wVar;
        z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
        androidx.compose.runtime.internal.k kVar = (androidx.compose.runtime.internal.k) wVar;
        kVar.getClass();
        c0((androidx.compose.ui.unit.d) androidx.compose.runtime.t.u(kVar, z2Var));
        androidx.compose.runtime.internal.k kVar2 = (androidx.compose.runtime.internal.k) wVar;
        LayoutDirection layoutDirection = (LayoutDirection) androidx.compose.runtime.t.u(kVar2, androidx.compose.ui.platform.i1.n);
        LayoutDirection layoutDirection2 = this.A;
        c1 c1Var = this.G;
        if (layoutDirection2 != layoutDirection) {
            this.A = layoutDirection;
            E();
            f0 f0VarV = v();
            if (f0VarV != null) {
                f0VarV.C();
            } else {
                o1 o1Var = this.o;
                if (o1Var != null) {
                    ((androidx.compose.ui.platform.u) o1Var).invalidate();
                }
            }
            D();
            for (androidx.compose.ui.p pVar = (androidx.compose.ui.p) c1Var.f7783g; pVar != null; pVar = pVar.f7915f) {
                pVar.H();
            }
        }
        h0((r2) androidx.compose.runtime.t.u(kVar2, androidx.compose.ui.platform.i1.t));
        androidx.compose.ui.p pVar2 = (androidx.compose.ui.p) c1Var.f7783g;
        if ((pVar2.f7913d & MessageValidator.MAX_MESSAGE_LEN) != 0) {
            while (pVar2 != null) {
                if ((pVar2.f7912c & MessageValidator.MAX_MESSAGE_LEN) != 0) {
                    ?? C = pVar2;
                    ?? cVar = 0;
                    while (C != 0) {
                        if (C instanceof h) {
                            androidx.compose.ui.p pVar3 = ((androidx.compose.ui.p) ((h) C)).f7911a;
                            if (pVar3.n) {
                                h1.c(pVar3);
                            } else {
                                pVar3.f7919j = true;
                            }
                        } else if ((C.f7912c & MessageValidator.MAX_MESSAGE_LEN) != 0 && (C instanceof j)) {
                            androidx.compose.ui.p pVar4 = ((j) C).p;
                            int i2 = 0;
                            C = C;
                            cVar = cVar;
                            while (pVar4 != null) {
                                if ((pVar4.f7912c & MessageValidator.MAX_MESSAGE_LEN) != 0) {
                                    i2++;
                                    cVar = cVar;
                                    if (i2 == 1) {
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
                            if (i2 == 1) {
                            }
                        }
                        C = k.c(cVar);
                    }
                }
                if ((pVar2.f7913d & MessageValidator.MAX_MESSAGE_LEN) == 0) {
                    return;
                } else {
                    pVar2 = pVar2.f7915f;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.k
    public final void b() {
        androidx.compose.ui.spatial.b rectManager;
        androidx.compose.ui.autofill.c cVar;
        androidx.compose.ui.spatial.b rectManager2;
        if (!H()) {
            androidx.compose.ui.internal.a.a("onReuse is only expected on attached node");
        }
        androidx.compose.ui.viewinterop.c cVar2 = this.p;
        if (cVar2 != null) {
            cVar2.b();
        }
        androidx.compose.ui.layout.t0 t0Var = this.I;
        if (t0Var != null) {
            t0Var.b();
        }
        this.u = false;
        boolean z = this.R;
        c1 c1Var = this.G;
        if (z) {
            this.R = false;
        } else {
            androidx.compose.ui.p pVar = (y1) c1Var.f7782f;
            for (androidx.compose.ui.p pVar2 = pVar; pVar2 != null; pVar2 = pVar2.f7914e) {
                if (pVar2.n) {
                    pVar2.V0();
                }
            }
            for (androidx.compose.ui.p pVar3 = pVar; pVar3 != null; pVar3 = pVar3.f7914e) {
                if (pVar3.n) {
                    pVar3.X0();
                }
            }
            while (pVar != null) {
                if (pVar.n) {
                    pVar.R0();
                }
                pVar = pVar.f7914e;
            }
        }
        int i2 = this.b;
        o1 o1Var = this.o;
        if (o1Var != null && (rectManager2 = o1Var.getRectManager()) != null) {
            rectManager2.g(this);
        }
        this.b = androidx.compose.ui.semantics.r.f8245a.addAndGet(1);
        o1 o1Var2 = this.o;
        if (o1Var2 != null) {
            androidx.compose.ui.platform.u uVar = (androidx.compose.ui.platform.u) o1Var2;
            uVar.m13getLayoutNodes().g(i2);
            uVar.m13getLayoutNodes().i(this.b, this);
        }
        for (androidx.compose.ui.p pVar4 = (androidx.compose.ui.p) c1Var.f7783g; pVar4 != null; pVar4 = pVar4.f7915f) {
            pVar4.Q0();
        }
        c1Var.c0();
        if (c1Var.X(8)) {
            F();
        }
        X(this);
        o1 o1Var3 = this.o;
        if (o1Var3 != null) {
            androidx.compose.ui.platform.u uVar2 = (androidx.compose.ui.platform.u) o1Var3;
            if (androidx.compose.ui.platform.u.f() && (cVar = uVar2.N) != null) {
                androidx.compose.ui.platform.u uVar3 = cVar.f6862c;
                androidx.compose.ui.autofill.t tVar = cVar.f6861a;
                androidx.collection.c0 c0Var = cVar.f6867h;
                if (c0Var.g(i2)) {
                    tVar.h(uVar3, i2, false);
                }
                androidx.compose.ui.semantics.n nVarX = x();
                if (nVarX != null && nVarX.f8241a.b(androidx.compose.ui.semantics.w.r)) {
                    c0Var.a(this.b);
                    tVar.h(uVar3, this.b, true);
                }
            }
        }
        o1 o1Var4 = this.o;
        if (o1Var4 == null || (rectManager = o1Var4.getRectManager()) == null) {
            return;
        }
        rectManager.f(this);
    }

    @Override // androidx.compose.ui.node.p1
    public final boolean b0() {
        return H();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 5561. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void c(androidx.compose.ui.q r20) {
        /*
            Method dump skipped, instruction units count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.f0.c(androidx.compose.ui.q):void");
    }

    public final void c0(androidx.compose.ui.unit.d dVar) {
        if (Intrinsics.e(this.z, dVar)) {
            return;
        }
        this.z = dVar;
        E();
        f0 f0VarV = v();
        if (f0VarV != null) {
            f0VarV.C();
        } else {
            o1 o1Var = this.o;
            if (o1Var != null) {
                ((androidx.compose.ui.platform.u) o1Var).invalidate();
            }
        }
        D();
        for (androidx.compose.ui.p pVar = (androidx.compose.ui.p) this.G.f7783g; pVar != null; pVar = pVar.f7915f) {
            pVar.g();
        }
    }

    public final void d(o1 o1Var) {
        f0 f0Var;
        androidx.compose.ui.autofill.c cVar;
        androidx.compose.ui.semantics.n nVarX;
        if (this.o != null) {
            androidx.compose.ui.internal.a.c("Cannot attach " + this + " as it already is attached.  Tree: " + g(0));
        }
        f0 f0Var2 = this.n;
        if (f0Var2 != null && !Intrinsics.e(f0Var2.o, o1Var)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(o1Var);
            sb.append(") than the parent's owner(");
            f0 f0VarV = v();
            sb.append(f0VarV != null ? f0VarV.o : null);
            sb.append("). This tree: ");
            sb.append(g(0));
            sb.append(" Parent tree: ");
            f0 f0Var3 = this.n;
            sb.append(f0Var3 != null ? f0Var3.g(0) : null);
            androidx.compose.ui.internal.a.c(sb.toString());
        }
        f0 f0VarV2 = v();
        j0 j0Var = this.H;
        if (f0VarV2 == null) {
            j0Var.p.t = true;
            o1Var.getRectManager().f(this);
            q0 q0Var = j0Var.q;
            if (q0Var != null) {
                q0Var.U0();
            }
        }
        c1 c1Var = this.G;
        ((g1) c1Var.f7781e).t = f0VarV2 != null ? (t) f0VarV2.G.f7780d : null;
        this.o = o1Var;
        this.q = (f0VarV2 != null ? f0VarV2.q : -1) + 1;
        androidx.compose.ui.q qVar = this.M;
        if (qVar != null) {
            c(qVar);
        }
        this.M = null;
        ((androidx.compose.ui.platform.u) o1Var).m13getLayoutNodes().i(this.b, this);
        if (this.f7808h) {
            e0(this);
        } else {
            f0 f0Var4 = this.n;
            if (f0Var4 == null || (f0Var = f0Var4.f7809i) == null) {
                f0Var = this.f7809i;
            }
            e0(f0Var);
            if (this.f7809i == null && c1Var.X(512)) {
                e0(this);
            }
        }
        if (!this.R) {
            for (androidx.compose.ui.p pVar = (androidx.compose.ui.p) c1Var.f7783g; pVar != null; pVar = pVar.f7915f) {
                pVar.Q0();
            }
        }
        androidx.compose.runtime.collection.c cVar2 = (androidx.compose.runtime.collection.c) this.f7811k.f12620a;
        Object[] objArr = cVar2.f6310a;
        int i2 = cVar2.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            ((f0) objArr[i3]).d(o1Var);
        }
        if (!this.R) {
            c1Var.c0();
        }
        E();
        if (f0VarV2 != null) {
            f0VarV2.E();
        }
        Function1 function1 = this.N;
        if (function1 != null) {
            function1.invoke(o1Var);
        }
        j0Var.i();
        if (!this.R && c1Var.X(8)) {
            F();
        }
        androidx.compose.ui.platform.u uVar = (androidx.compose.ui.platform.u) o1Var;
        if (!androidx.compose.ui.platform.u.f() || (cVar = uVar.N) == null || (nVarX = x()) == null || !nVarX.f8241a.b(androidx.compose.ui.semantics.w.r)) {
            return;
        }
        cVar.f6867h.a(this.b);
        cVar.f6861a.h(cVar.f6862c, this.b, true);
    }

    public final void d0(int i2) {
        f0 f0VarV;
        f0 f0VarV2;
        int i3 = this.Q;
        if (i3 != i2) {
            if (i2 > 0 && i3 == 0 && (f0VarV2 = v()) != null) {
                f0VarV2.d0(f0VarV2.Q + 1);
            }
            if (i2 == 0 && this.Q > 0 && (f0VarV = v()) != null) {
                f0VarV.d0(f0VarV.Q - 1);
            }
            this.Q = i2;
        }
    }

    public final void e() {
        this.E = this.D;
        this.D = LayoutNode$UsageByParent.NotUsed;
        androidx.compose.runtime.collection.c cVarZ = z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f0 f0Var = (f0) objArr[i3];
            if (f0Var.D != LayoutNode$UsageByParent.NotUsed) {
                f0Var.e();
            }
        }
    }

    public final void e0(f0 f0Var) {
        if (Intrinsics.e(f0Var, this.f7809i)) {
            return;
        }
        this.f7809i = f0Var;
        j0 j0Var = this.H;
        if (f0Var != null) {
            if (j0Var.q == null) {
                j0Var.q = new q0(j0Var);
            }
            c1 c1Var = this.G;
            g1 g1Var = ((t) c1Var.f7780d).s;
            for (g1 g1Var2 = (g1) c1Var.f7781e; !Intrinsics.e(g1Var2, g1Var) && g1Var2 != null; g1Var2 = g1Var2.s) {
                g1Var2.c1();
            }
        } else {
            j0Var.q = null;
            j0Var.f7823f = false;
            j0Var.f7822e = false;
        }
        E();
    }

    public final void f() {
        this.E = this.D;
        this.D = LayoutNode$UsageByParent.NotUsed;
        androidx.compose.runtime.collection.c cVarZ = z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f0 f0Var = (f0) objArr[i3];
            if (f0Var.D == LayoutNode$UsageByParent.InLayoutBlock) {
                f0Var.f();
            }
        }
    }

    public final void f0(androidx.compose.ui.layout.z0 z0Var) {
        if (Intrinsics.e(this.x, z0Var)) {
            return;
        }
        this.x = z0Var;
        androidx.compose.foundation.text.input.internal.n nVar = this.y;
        if (nVar != null) {
            ((w2) ((androidx.compose.runtime.h1) nVar.f4810c)).setValue(z0Var);
        }
        E();
    }

    public final String g(int i2) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        androidx.compose.runtime.collection.c cVarZ = z();
        Object[] objArr = cVarZ.f6310a;
        int i4 = cVarZ.f6311c;
        for (int i5 = 0; i5 < i4; i5++) {
            sb.append(((f0) objArr[i5]).g(i2 + 1));
        }
        String string = sb.toString();
        return i2 == 0 ? defpackage.w.f(1, 0, string) : string;
    }

    public final void g0(androidx.compose.ui.q qVar) {
        if (this.f7802a && this.L != androidx.compose.ui.n.b) {
            androidx.compose.ui.internal.a.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.R) {
            androidx.compose.ui.internal.a.a("modifier is updated when deactivated");
        }
        if (!H()) {
            this.M = qVar;
            return;
        }
        c(qVar);
        if (this.s) {
            F();
        }
    }

    public final void h() {
        androidx.compose.ui.autofill.c cVar;
        a aVarA;
        o1 o1Var = this.o;
        if (o1Var == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            f0 f0VarV = v();
            sb.append(f0VarV != null ? f0VarV.g(0) : null);
            androidx.compose.ui.internal.a.d(sb.toString());
            androidx.work.impl.model.p.e();
            return;
        }
        f0 f0VarV2 = v();
        j0 j0Var = this.H;
        if (f0VarV2 != null) {
            f0VarV2.C();
            f0VarV2.E();
            v0 v0Var = j0Var.p;
            LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.NotUsed;
            v0Var.f7900l = layoutNode$UsageByParent;
            q0 q0Var = j0Var.q;
            if (q0Var != null) {
                q0Var.d1(layoutNode$UsageByParent);
            }
        }
        g0 g0Var = j0Var.p.y;
        g0Var.b = true;
        g0Var.f7765c = false;
        g0Var.f7767e = false;
        g0Var.f7766d = false;
        g0Var.f7768f = false;
        g0Var.f7769g = false;
        g0Var.f7770h = null;
        q0 q0Var2 = j0Var.q;
        if (q0Var2 != null && (aVarA = q0Var2.a()) != null) {
            aVarA.b = true;
            aVarA.f7765c = false;
            aVarA.f7767e = false;
            aVarA.f7766d = false;
            aVarA.f7768f = false;
            aVarA.f7769g = false;
            aVarA.f7770h = null;
        }
        c1 c1Var = this.G;
        androidx.compose.ui.p pVar = (y1) c1Var.f7782f;
        g1 g1Var = ((t) c1Var.f7780d).s;
        for (g1 g1Var2 = (g1) c1Var.f7781e; !Intrinsics.e(g1Var2, g1Var) && g1Var2 != null; g1Var2 = g1Var2.s) {
            g1Var2.z1();
            if (g1Var2.p.I()) {
                g1Var2.u1();
            }
        }
        Function1 function1 = this.O;
        if (function1 != null) {
            function1.invoke(o1Var);
        }
        for (androidx.compose.ui.p pVar2 = pVar; pVar2 != null; pVar2 = pVar2.f7914e) {
            if (pVar2.n) {
                pVar2.X0();
            }
        }
        this.r = true;
        androidx.compose.runtime.collection.c cVar2 = (androidx.compose.runtime.collection.c) this.f7811k.f12620a;
        Object[] objArr = cVar2.f6310a;
        int i2 = cVar2.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            ((f0) objArr[i3]).h();
        }
        this.r = false;
        while (pVar != null) {
            if (pVar.n) {
                pVar.R0();
            }
            pVar = pVar.f7914e;
        }
        androidx.compose.ui.platform.u uVar = (androidx.compose.ui.platform.u) o1Var;
        uVar.m13getLayoutNodes().g(this.b);
        t0 t0Var = uVar.W;
        m mVar = t0Var.b;
        mVar.f7838a.u(this);
        mVar.b.u(this);
        mVar.f7839c.u(this);
        ((androidx.compose.runtime.collection.c) t0Var.f7880e.b).j(this);
        uVar.O = true;
        if (androidx.compose.ui.platform.u.f() && (cVar = uVar.N) != null && cVar.f6867h.g(this.b)) {
            cVar.f6861a.h(cVar.f6862c, this.b, false);
        }
        o1Var.getRectManager().g(this);
        this.o = null;
        e0(null);
        this.q = 0;
        v0 v0Var2 = j0Var.p;
        v0Var2.f7897i = Integer.MAX_VALUE;
        v0Var2.f7896h = Integer.MAX_VALUE;
        v0Var2.t = false;
        q0 q0Var3 = j0Var.q;
        if (q0Var3 != null) {
            q0Var3.W0();
        }
        if (c1Var.X(8)) {
            androidx.compose.ui.semantics.n nVar = this.t;
            this.t = null;
            this.s = false;
            o1Var.getSemanticsOwner().b(this, nVar);
            uVar.B();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final void h0(r2 r2Var) {
        if (Intrinsics.e(this.B, r2Var)) {
            return;
        }
        this.B = r2Var;
        androidx.compose.ui.p pVar = (androidx.compose.ui.p) this.G.f7783g;
        if ((pVar.f7913d & 16) != 0) {
            while (pVar != null) {
                if ((pVar.f7912c & 16) != 0) {
                    ?? C = pVar;
                    ?? cVar = 0;
                    while (C != 0) {
                        if (C instanceof t1) {
                            ((t1) C).K0();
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
                if ((pVar.f7913d & 16) == 0) {
                    return;
                } else {
                    pVar = pVar.f7915f;
                }
            }
        }
    }

    public final void i(androidx.compose.ui.graphics.y yVar, androidx.compose.ui.graphics.layer.b bVar) throws Throwable {
        try {
            ((g1) this.G.f7781e).a1(yVar, bVar);
        } catch (Throwable th) {
            Z(th);
            throw null;
        }
    }

    public final void i0() {
        if (this.f7810j <= 0 || !this.f7813m) {
            return;
        }
        this.f7813m = false;
        androidx.compose.runtime.collection.c cVar = this.f7812l;
        if (cVar == null) {
            cVar = new androidx.compose.runtime.collection.c(new f0[16]);
            this.f7812l = cVar;
        }
        cVar.g();
        androidx.compose.runtime.collection.c cVar2 = (androidx.compose.runtime.collection.c) this.f7811k.f12620a;
        Object[] objArr = cVar2.f6310a;
        int i2 = cVar2.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f0 f0Var = (f0) objArr[i3];
            if (f0Var.f7802a) {
                cVar.c(cVar.f6311c, f0Var.z());
            } else {
                cVar.b(f0Var);
            }
        }
        j0 j0Var = this.H;
        j0Var.p.A = true;
        q0 q0Var = j0Var.q;
        if (q0Var != null) {
            q0Var.c1();
        }
    }

    public final void k() {
        if (this.f7809i != null) {
            U(this, false, 5);
        } else {
            W(this, false, 5);
        }
        v0 v0Var = this.H.p;
        androidx.compose.ui.unit.b bVar = v0Var.f7898j ? new androidx.compose.ui.unit.b(v0Var.f7713d) : null;
        o1 o1Var = this.o;
        if (bVar != null) {
            if (o1Var != null) {
                ((androidx.compose.ui.platform.u) o1Var).v(this, bVar.f8722a);
            }
        } else if (o1Var != null) {
            ((androidx.compose.ui.platform.u) o1Var).u(true);
        }
    }

    public final List l() {
        q0 q0Var = this.H.q;
        q0Var.getClass();
        return q0Var.G0();
    }

    public final List m() {
        return this.H.p.G0();
    }

    public final List n() {
        return z().f();
    }

    public final List o() {
        return ((androidx.compose.runtime.collection.c) this.f7811k.f12620a).f();
    }

    @Override // androidx.compose.runtime.k
    public final void onRelease() {
        androidx.compose.ui.viewinterop.c cVar = this.p;
        if (cVar != null) {
            cVar.onRelease();
        }
        androidx.compose.ui.layout.t0 t0Var = this.I;
        if (t0Var != null) {
            t0Var.onRelease();
        }
        c1 c1Var = this.G;
        g1 g1Var = ((t) c1Var.f7780d).s;
        for (g1 g1Var2 = (g1) c1Var.f7781e; !Intrinsics.e(g1Var2, g1Var) && g1Var2 != null; g1Var2 = g1Var2.s) {
            g1Var2.t1();
        }
    }

    public final boolean p() {
        return this.H.p.w;
    }

    public final boolean q() {
        return this.H.p.v;
    }

    public final LayoutNode$UsageByParent r() {
        return this.H.p.f7900l;
    }

    public final LayoutNode$UsageByParent s() {
        LayoutNode$UsageByParent layoutNode$UsageByParentK0;
        q0 q0Var = this.H.q;
        return (q0Var == null || (layoutNode$UsageByParentK0 = q0Var.K0()) == null) ? LayoutNode$UsageByParent.NotUsed : layoutNode$UsageByParentK0;
    }

    public final List t() {
        c1 c1Var = this.G;
        androidx.compose.runtime.collection.c cVar = (androidx.compose.runtime.collection.c) c1Var.f7784h;
        if (cVar == null) {
            return EmptyList.f87280a;
        }
        androidx.compose.runtime.collection.c cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.layout.d1[cVar.f6311c]);
        androidx.compose.ui.p pVar = (androidx.compose.ui.p) c1Var.f7783g;
        int i2 = 0;
        while (pVar != null) {
            y1 y1Var = (y1) c1Var.f7782f;
            if (pVar == y1Var) {
                break;
            }
            g1 g1Var = pVar.f7917h;
            n1 n1Var = null;
            if (g1Var == null) {
                com.google.gson.internal.c.t("getModifierInfo called on node with no coordinator");
                return null;
            }
            n1 n1Var2 = g1Var.O;
            n1 n1Var3 = ((t) c1Var.f7780d).O;
            androidx.compose.ui.p pVar2 = pVar.f7915f;
            if (pVar2 == y1Var && g1Var != pVar2.f7917h) {
                n1Var = n1Var3;
            }
            if (n1Var2 == null) {
                n1Var2 = n1Var;
            }
            cVar2.b(new androidx.compose.ui.layout.d1((androidx.compose.ui.q) cVar.f6310a[i2], g1Var, n1Var2));
            pVar = pVar.f7915f;
            i2++;
        }
        return cVar2.f();
    }

    public final String toString() {
        return h2.f(this) + " children: " + ((androidx.compose.runtime.collection.b) n()).f6309a.f6311c + " measurePolicy: " + this.x + " deactivated: " + this.R;
    }

    public final androidx.compose.foundation.text.input.internal.n u() {
        androidx.compose.foundation.text.input.internal.n nVar = this.y;
        if (nVar != null) {
            return nVar;
        }
        androidx.compose.foundation.text.input.internal.n nVar2 = new androidx.compose.foundation.text.input.internal.n(this, this.x);
        this.y = nVar2;
        return nVar2;
    }

    public final f0 v() {
        f0 f0Var = this.n;
        while (f0Var != null && f0Var.f7802a) {
            f0Var = f0Var.n;
        }
        return f0Var;
    }

    public final int w() {
        return this.H.p.f7897i;
    }

    public final androidx.compose.ui.semantics.n x() {
        if (H() && !this.R && this.G.X(8)) {
            return this.t;
        }
        return null;
    }

    public final androidx.compose.runtime.collection.c y() {
        boolean z = this.w;
        androidx.compose.runtime.collection.c cVar = this.v;
        if (z) {
            cVar.g();
            cVar.c(cVar.f6311c, z());
            Arrays.sort(cVar.f6310a, 0, cVar.f6311c, V);
            this.w = false;
        }
        return cVar;
    }

    public final androidx.compose.runtime.collection.c z() {
        i0();
        if (this.f7810j == 0) {
            return (androidx.compose.runtime.collection.c) this.f7811k.f12620a;
        }
        androidx.compose.runtime.collection.c cVar = this.f7812l;
        cVar.getClass();
        return cVar;
    }

    public f0(int i2) {
        this((i2 & 1) == 0, androidx.compose.ui.semantics.r.f8245a.addAndGet(1));
    }
}
