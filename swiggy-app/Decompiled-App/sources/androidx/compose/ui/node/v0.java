package androidx.compose.ui.node;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends androidx.compose.ui.layout.t1 implements androidx.compose.ui.layout.y0, b, z0 {
    public boolean B;
    public float F;
    public boolean G;
    public Function1 H;
    public androidx.compose.ui.graphics.layer.b I;
    public float K;
    public boolean M;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j0 f7894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7895g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7898j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7899k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7901m;
    public Function1 o;
    public androidx.compose.ui.graphics.layer.b p;
    public float q;
    public Object s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7896h = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7897i = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LayoutNode$UsageByParent f7900l = LayoutNode$UsageByParent.NotUsed;
    public long n = 0;
    public boolean r = true;
    public final g0 y = new g0(this);
    public final androidx.compose.runtime.collection.c z = new androidx.compose.runtime.collection.c(new v0[16]);
    public boolean A = true;
    public long C = androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15);
    public final Function0 D = new Function0<Unit>() { // from class: androidx.compose.ui.node.MeasurePassDelegate$performMeasureBlock$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            v0 v0Var = this.b;
            v0Var.f7894f.a().R(v0Var.C);
            return Unit.f87273a;
        }
    };
    public final Function0 E = new Function0<Unit>() { // from class: androidx.compose.ui.node.MeasurePassDelegate$layoutChildrenBlock$1

        /* JADX INFO: renamed from: androidx.compose.ui.node.MeasurePassDelegate$layoutChildrenBlock$1$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/b;", "it", "", "invoke", "(Landroidx/compose/ui/node/b;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        final class AnonymousClass1 extends Lambda implements Function1<b, Unit> {
            public static final AnonymousClass1 b = new AnonymousClass1(1);

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((b) obj).a().f7766d = false;
                return Unit.f87273a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.node.MeasurePassDelegate$layoutChildrenBlock$1$4, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/b;", "it", "", "invoke", "(Landroidx/compose/ui/node/b;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        final class AnonymousClass4 extends Lambda implements Function1<b, Unit> {
            public static final AnonymousClass4 b = new AnonymousClass4(1);

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                b bVar = (b) obj;
                bVar.a().f7767e = bVar.a().f7766d;
                return Unit.f87273a;
            }
        }

        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            v0 v0Var = this.b;
            j0 j0Var = v0Var.f7894f;
            j0Var.f7826i = 0;
            androidx.compose.runtime.collection.c cVarZ = j0Var.f7819a.z();
            Object[] objArr = cVarZ.f6310a;
            int i2 = cVarZ.f6311c;
            for (int i3 = 0; i3 < i2; i3++) {
                v0 v0Var2 = ((f0) objArr[i3]).H.p;
                v0Var2.f7896h = v0Var2.f7897i;
                v0Var2.f7897i = Integer.MAX_VALUE;
                v0Var2.u = false;
                if (v0Var2.f7900l == LayoutNode$UsageByParent.InLayoutBlock) {
                    v0Var2.f7900l = LayoutNode$UsageByParent.NotUsed;
                }
            }
            v0Var.Z(AnonymousClass1.b);
            if (v0Var.D().f7850k) {
                List listN = j0Var.f7819a.n();
                int size = listN.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((g1) ((f0) ((androidx.compose.runtime.collection.b) listN).get(i4)).G.f7781e).f7850k = true;
                }
            }
            v0Var.D().P0().b();
            if (v0Var.D().f7850k) {
                List listN2 = j0Var.f7819a.n();
                int size2 = listN2.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    ((g1) ((f0) ((androidx.compose.runtime.collection.b) listN2).get(i5)).G.f7781e).f7850k = false;
                }
            }
            f0 f0Var = j0Var.f7819a;
            androidx.compose.runtime.collection.c cVarZ2 = f0Var.z();
            Object[] objArr2 = cVarZ2.f6310a;
            int i6 = cVarZ2.f6311c;
            for (int i7 = 0; i7 < i6; i7++) {
                f0 f0Var2 = (f0) objArr2[i7];
                j0 j0Var2 = f0Var2.H;
                if (j0Var2.p.f7896h != f0Var2.w()) {
                    f0Var.O();
                    f0Var.C();
                    if (f0Var2.w() == Integer.MAX_VALUE) {
                        if (j0Var2.f7820c || c0.f(f0Var2)) {
                            q0 q0Var = j0Var2.q;
                            q0Var.getClass();
                            q0Var.Q0(false);
                        }
                        j0Var2.p.J0();
                    }
                }
            }
            v0Var.Z(AnonymousClass4.b);
            return Unit.f87273a;
        }
    };
    public long J = 0;
    public final Function0 L = new Function0<Unit>() { // from class: androidx.compose.ui.node.MeasurePassDelegate$placeOuterCoordinatorBlock$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            androidx.compose.ui.layout.s1 placementScope;
            v0 v0Var = this.b;
            j0 j0Var = v0Var.f7894f;
            g1 g1Var = j0Var.a().t;
            if (g1Var == null || (placementScope = g1Var.f7851l) == null) {
                placementScope = i0.a(j0Var.f7819a).getPlacementScope();
            }
            Function1 function1 = v0Var.H;
            androidx.compose.ui.graphics.layer.b bVar = v0Var.I;
            if (bVar != null) {
                g1 g1VarA = j0Var.a();
                long j2 = v0Var.J;
                float f2 = v0Var.K;
                placementScope.getClass();
                androidx.compose.ui.layout.s1.a(placementScope, g1VarA);
                g1VarA.w0(androidx.compose.ui.unit.k.d(j2, g1VarA.f7714e), f2, bVar);
            } else if (function1 == null) {
                g1 g1VarA2 = j0Var.a();
                long j3 = v0Var.J;
                float f3 = v0Var.K;
                placementScope.getClass();
                androidx.compose.ui.layout.s1.a(placementScope, g1VarA2);
                g1VarA2.z0(androidx.compose.ui.unit.k.d(j3, g1VarA2.f7714e), f3, null);
            } else {
                g1 g1VarA3 = j0Var.a();
                long j4 = v0Var.J;
                float f4 = v0Var.K;
                placementScope.getClass();
                androidx.compose.ui.layout.s1.a(placementScope, g1VarA3);
                g1VarA3.z0(androidx.compose.ui.unit.k.d(j4, g1VarA3.f7714e), f4, function1);
            }
            return Unit.f87273a;
        }
    };

    public v0(j0 j0Var) {
        this.f7894f = j0Var;
    }

    @Override // androidx.compose.ui.node.b
    public final t D() {
        return (t) this.f7894f.f7819a.G.f7780d;
    }

    public final List G0() {
        j0 j0Var = this.f7894f;
        j0Var.f7819a.i0();
        boolean z = this.A;
        androidx.compose.runtime.collection.c cVar = this.z;
        if (!z) {
            return cVar.f();
        }
        f0 f0Var = j0Var.f7819a;
        androidx.compose.runtime.collection.c cVarZ = f0Var.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f0 f0Var2 = (f0) objArr[i3];
            if (cVar.f6311c <= i3) {
                cVar.b(f0Var2.H.p);
            } else {
                v0 v0Var = f0Var2.H.p;
                Object[] objArr2 = cVar.f6310a;
                Object obj = objArr2[i3];
                objArr2[i3] = v0Var;
            }
        }
        cVar.l(((androidx.compose.runtime.collection.b) f0Var.n()).f6309a.f6311c, cVar.f6311c);
        this.A = false;
        return cVar.f();
    }

    @Override // androidx.compose.ui.layout.y0
    public final int H(int i2) {
        j0 j0Var = this.f7894f;
        if (!c0.f(j0Var.f7819a)) {
            K0();
            return j0Var.a().H(i2);
        }
        q0 q0Var = j0Var.q;
        q0Var.getClass();
        return q0Var.H(i2);
    }

    public final void I0() {
        boolean z = this.t;
        this.t = true;
        j0 j0Var = this.f7894f;
        f0 f0Var = j0Var.f7819a;
        c1 c1Var = f0Var.G;
        if (!z) {
            ((t) c1Var.f7780d).s1();
            i0.a(f0Var).getRectManager().f(j0Var.f7819a);
            if (f0Var.q()) {
                f0.W(f0Var, true, 6);
            } else if (f0Var.H.f7822e) {
                f0.U(f0Var, true, 6);
            }
        }
        g1 g1Var = ((t) c1Var.f7780d).s;
        for (g1 g1Var2 = (g1) c1Var.f7781e; !Intrinsics.e(g1Var2, g1Var) && g1Var2 != null; g1Var2 = g1Var2.s) {
            if (g1Var2.N) {
                g1Var2.o1();
            }
        }
        androidx.compose.runtime.collection.c cVarZ = f0Var.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f0 f0Var2 = (f0) objArr[i3];
            if (f0Var2.w() != Integer.MAX_VALUE) {
                f0Var2.H.p.I0();
                f0.X(f0Var2);
            }
        }
    }

    @Override // androidx.compose.ui.node.b
    public final int J() {
        return this.f7897i;
    }

    public final void J0() {
        if (this.t) {
            this.t = false;
            j0 j0Var = this.f7894f;
            f0 f0Var = j0Var.f7819a;
            f0 f0Var2 = j0Var.f7819a;
            i0.a(f0Var).getRectManager().g(f0Var2);
            c1 c1Var = f0Var2.G;
            g1 g1Var = ((t) c1Var.f7780d).s;
            for (g1 g1Var2 = (g1) c1Var.f7781e; !Intrinsics.e(g1Var2, g1Var) && g1Var2 != null; g1Var2 = g1Var2.s) {
                g1Var2.u1();
                g1Var2.z1();
            }
            androidx.compose.runtime.collection.c cVarZ = f0Var2.z();
            Object[] objArr = cVarZ.f6310a;
            int i2 = cVarZ.f6311c;
            for (int i3 = 0; i3 < i2; i3++) {
                ((f0) objArr[i3]).H.p.J0();
            }
        }
    }

    public final void K0() {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        j0 j0Var = this.f7894f;
        f0.W(j0Var.f7819a, false, 7);
        f0 f0Var = j0Var.f7819a;
        f0 f0VarV = f0Var.v();
        if (f0VarV == null || f0Var.D != LayoutNode$UsageByParent.NotUsed) {
            return;
        }
        int i2 = u0.f7893a[f0VarV.H.f7821d.ordinal()];
        if (i2 != 1) {
            layoutNode$UsageByParent = i2 != 2 ? f0VarV.D : LayoutNode$UsageByParent.InLayoutBlock;
        } else {
            layoutNode$UsageByParent = LayoutNode$UsageByParent.InMeasureBlock;
        }
        f0Var.D = layoutNode$UsageByParent;
    }

    public final void L0() {
        this.G = true;
        j0 j0Var = this.f7894f;
        f0 f0VarV = j0Var.f7819a.v();
        float f2 = D().D;
        f0 f0Var = j0Var.f7819a;
        c1 c1Var = f0Var.G;
        g1 g1Var = (g1) c1Var.f7781e;
        t tVar = (t) c1Var.f7780d;
        while (g1Var != tVar) {
            g1Var.getClass();
            z zVar = (z) g1Var;
            f2 += zVar.D;
            g1Var = zVar.s;
        }
        if (f2 != this.F) {
            this.F = f2;
            if (f0VarV != null) {
                f0VarV.O();
            }
            if (f0VarV != null) {
                f0VarV.C();
            }
        }
        if (!D().f7850k) {
            boolean z = this.t;
            if (!z || this.y.e()) {
                I0();
            }
            if (z) {
                ((t) f0Var.G.f7780d).s1();
            } else {
                if (f0VarV != null) {
                    f0VarV.C();
                }
                if (this.f7895g && f0VarV != null) {
                    f0VarV.V(false);
                }
            }
        }
        if (f0VarV != null) {
            j0 j0Var2 = f0VarV.H;
            if (!this.f7895g && j0Var2.f7821d == LayoutNode$LayoutState.LayingOut) {
                if (this.f7897i != Integer.MAX_VALUE) {
                    androidx.compose.ui.internal.a.c("Place was called on a node which was placed already");
                }
                int i2 = j0Var2.f7826i;
                this.f7897i = i2;
                j0Var2.f7826i = i2 + 1;
            }
        } else {
            this.f7897i = 0;
        }
        t();
    }

    public final void M0(long j2, float f2, Function1 function1, androidx.compose.ui.graphics.layer.b bVar) {
        j0 j0Var = this.f7894f;
        f0 f0Var = j0Var.f7819a;
        f0 f0Var2 = j0Var.f7819a;
        if (f0Var.R) {
            androidx.compose.ui.internal.a.a("place is called on a deactivated node");
        }
        j0Var.f7821d = LayoutNode$LayoutState.LayingOut;
        this.n = j2;
        this.q = f2;
        this.o = function1;
        this.p = bVar;
        this.G = false;
        o1 o1VarA = i0.a(f0Var2);
        if (this.w || !this.t) {
            this.y.f7769g = false;
            j0Var.e(false);
            this.H = function1;
            this.J = j2;
            this.K = f2;
            this.I = bVar;
            q1 snapshotObserver = o1VarA.getSnapshotObserver();
            snapshotObserver.f7864a.d(this.L, f0Var2, snapshotObserver.f7868f);
        } else {
            g1 g1VarA = j0Var.a();
            g1VarA.x1(androidx.compose.ui.unit.k.d(j2, g1VarA.f7714e), f2, function1, bVar);
            L0();
        }
        j0Var.f7821d = LayoutNode$LayoutState.Idle;
        if (j0Var.a().f7850k && (j0Var.f7828k || j0Var.f7827j)) {
            requestLayout();
        }
        this.f7899k = true;
    }

    public final void N0(long j2, float f2, Function1 function1, androidx.compose.ui.graphics.layer.b bVar) throws Throwable {
        androidx.compose.ui.layout.s1 placementScope;
        j0 j0Var = this.f7894f;
        f0 f0Var = j0Var.f7819a;
        f0 f0Var2 = j0Var.f7819a;
        try {
            this.u = true;
            if (!androidx.compose.ui.unit.k.b(j2, this.n) || function1 != this.o || this.M) {
                if (j0Var.f7828k || j0Var.f7827j || this.M) {
                    this.w = true;
                    this.M = false;
                }
            }
            q0 q0Var = j0Var.q;
            if (q0Var != null) {
                q0Var.T0();
            }
            q0 q0Var2 = j0Var.q;
            if (q0Var2 != null && q0Var2.L0()) {
                g1 g1Var = j0Var.a().t;
                if (g1Var == null || (placementScope = g1Var.f7851l) == null) {
                    placementScope = i0.a(f0Var2).getPlacementScope();
                }
                q0 q0Var3 = j0Var.q;
                q0Var3.getClass();
                f0 f0VarV = f0Var2.v();
                if (f0VarV != null) {
                    f0VarV.H.f7825h = 0;
                }
                q0Var3.e1();
                placementScope.f(q0Var3, (int) (j2 >> 32), (int) (4294967295L & j2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            q0 q0Var4 = j0Var.q;
            if (q0Var4 != null && !q0Var4.M0()) {
                androidx.compose.ui.internal.a.c("Error: Placement happened before lookahead.");
            }
            M0(j2, f2, function1, bVar);
        } catch (Throwable th) {
            f0Var.Z(th);
            throw null;
        }
    }

    @Override // androidx.compose.ui.layout.y0
    public final int O(int i2) {
        j0 j0Var = this.f7894f;
        if (!c0.f(j0Var.f7819a)) {
            K0();
            return j0Var.a().O(i2);
        }
        q0 q0Var = j0Var.q;
        q0Var.getClass();
        return q0Var.O(i2);
    }

    public final boolean O0(long j2) throws Throwable {
        j0 j0Var = this.f7894f;
        f0 f0Var = j0Var.f7819a;
        f0 f0Var2 = j0Var.f7819a;
        try {
            if (f0Var.R) {
                androidx.compose.ui.internal.a.a("measure is called on a deactivated node");
            }
            o1 o1VarA = i0.a(f0Var2);
            f0 f0VarV = f0Var2.v();
            boolean z = true;
            f0Var2.F = f0Var2.F || (f0VarV != null && f0VarV.F);
            if (!f0Var2.q() && androidx.compose.ui.unit.b.c(this.f7713d, j2)) {
                ((androidx.compose.ui.platform.u) o1VarA).k(f0Var2, false);
                f0Var2.Y();
                return false;
            }
            this.y.f7768f = false;
            Z(MeasurePassDelegate$remeasure$1$2.b);
            this.f7898j = true;
            long j3 = j0Var.a().f7712c;
            F0(j2);
            LayoutNode$LayoutState layoutNode$LayoutState = j0Var.f7821d;
            LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.Idle;
            if (layoutNode$LayoutState != layoutNode$LayoutState2) {
                androidx.compose.ui.internal.a.c("layout state is not idle before measure starts");
            }
            this.C = j2;
            LayoutNode$LayoutState layoutNode$LayoutState3 = LayoutNode$LayoutState.Measuring;
            j0Var.f7821d = layoutNode$LayoutState3;
            this.v = false;
            q1 snapshotObserver = i0.a(f0Var2).getSnapshotObserver();
            snapshotObserver.f7864a.d(this.D, f0Var2, snapshotObserver.f7865c);
            if (j0Var.f7821d == layoutNode$LayoutState3) {
                this.w = true;
                this.x = true;
                j0Var.f7821d = layoutNode$LayoutState2;
            }
            if (androidx.compose.ui.unit.m.b(j0Var.a().f7712c, j3) && j0Var.a().f7711a == this.f7711a && j0Var.a().b == this.b) {
                z = false;
            }
            D0((((long) j0Var.a().b) & 4294967295L) | (((long) j0Var.a().f7711a) << 32));
            return z;
        } catch (Throwable th) {
            f0Var.Z(th);
            throw null;
        }
    }

    public final void P0() {
        j0 j0Var = this.f7894f;
        f0 f0Var = j0Var.f7819a;
        f0 f0Var2 = j0Var.f7819a;
        if (!f0Var.I() || j0Var.f7829l <= 0) {
            return;
        }
        j0 j0Var2 = f0Var2.H;
        if ((j0Var2.f7827j || j0Var2.f7828k) && !j0Var2.p.w) {
            f0Var2.V(false);
        }
        androidx.compose.runtime.collection.c cVarZ = f0Var2.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            ((f0) objArr[i3]).H.p.P0();
        }
    }

    @Override // androidx.compose.ui.layout.y0
    public final androidx.compose.ui.layout.t1 R(long j2) throws Throwable {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        j0 j0Var = this.f7894f;
        f0 f0Var = j0Var.f7819a;
        f0 f0Var2 = j0Var.f7819a;
        LayoutNode$UsageByParent layoutNode$UsageByParent2 = f0Var.D;
        LayoutNode$UsageByParent layoutNode$UsageByParent3 = LayoutNode$UsageByParent.NotUsed;
        if (layoutNode$UsageByParent2 == layoutNode$UsageByParent3) {
            f0Var.e();
        }
        if (c0.f(f0Var2)) {
            q0 q0Var = j0Var.q;
            q0Var.getClass();
            q0Var.d1(layoutNode$UsageByParent3);
            q0Var.R(j2);
        }
        f0 f0VarV = f0Var2.v();
        if (f0VarV != null) {
            j0 j0Var2 = f0VarV.H;
            if (this.f7900l != layoutNode$UsageByParent3 && !f0Var2.F) {
                androidx.compose.ui.internal.a.c("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int i2 = u0.f7893a[j0Var2.f7821d.ordinal()];
            if (i2 == 1) {
                layoutNode$UsageByParent = LayoutNode$UsageByParent.InMeasureBlock;
            } else {
                if (i2 != 2) {
                    androidx.core.view.d2.n(j0Var2.f7821d, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                    return null;
                }
                layoutNode$UsageByParent = LayoutNode$UsageByParent.InLayoutBlock;
            }
            this.f7900l = layoutNode$UsageByParent;
        } else {
            this.f7900l = layoutNode$UsageByParent3;
        }
        O0(j2);
        return this;
    }

    @Override // androidx.compose.ui.node.b
    public final void Z(Function1 function1) {
        androidx.compose.runtime.collection.c cVarZ = this.f7894f.f7819a.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            function1.invoke(((f0) objArr[i3]).H.p);
        }
    }

    @Override // androidx.compose.ui.node.b
    public final a a() {
        return this.y;
    }

    @Override // androidx.compose.ui.layout.y0
    public final int b(int i2) {
        j0 j0Var = this.f7894f;
        if (!c0.f(j0Var.f7819a)) {
            K0();
            return j0Var.a().b(i2);
        }
        q0 q0Var = j0Var.q;
        q0Var.getClass();
        return q0Var.b(i2);
    }

    @Override // androidx.compose.ui.node.b
    public final b e() {
        j0 j0Var;
        f0 f0VarV = this.f7894f.f7819a.v();
        if (f0VarV == null || (j0Var = f0VarV.H) == null) {
            return null;
        }
        return j0Var.p;
    }

    @Override // androidx.compose.ui.node.b
    public final void f0() {
        f0.W(this.f7894f.f7819a, false, 7);
    }

    @Override // androidx.compose.ui.layout.t1
    public final int g0(androidx.compose.ui.layout.a aVar) {
        j0 j0Var = this.f7894f;
        f0 f0VarV = j0Var.f7819a.v();
        LayoutNode$LayoutState layoutNode$LayoutState = f0VarV != null ? f0VarV.H.f7821d : null;
        LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.Measuring;
        g0 g0Var = this.y;
        if (layoutNode$LayoutState == layoutNode$LayoutState2) {
            g0Var.f7765c = true;
        } else {
            f0 f0VarV2 = j0Var.f7819a.v();
            if ((f0VarV2 != null ? f0VarV2.H.f7821d : null) == LayoutNode$LayoutState.LayingOut) {
                g0Var.f7766d = true;
            }
        }
        this.f7901m = true;
        int iG0 = j0Var.a().g0(aVar);
        this.f7901m = false;
        return iG0;
    }

    @Override // androidx.compose.ui.layout.t1
    public final int k0() {
        return this.f7894f.a().k0();
    }

    @Override // androidx.compose.ui.layout.t1, androidx.compose.ui.layout.y0
    public final Object m() {
        return this.s;
    }

    @Override // androidx.compose.ui.layout.t1
    public final int m0() {
        return this.f7894f.a().m0();
    }

    @Override // androidx.compose.ui.node.z0
    public final void o(boolean z) {
        j0 j0Var = this.f7894f;
        if (z != j0Var.a().f7848i) {
            j0Var.a().f7848i = z;
            this.M = true;
        }
    }

    @Override // androidx.compose.ui.node.b
    public final void requestLayout() {
        f0 f0Var = this.f7894f.f7819a;
        b0 b0Var = f0.S;
        f0Var.V(false);
    }

    @Override // androidx.compose.ui.node.b
    public final void t() {
        boolean zO0;
        this.B = true;
        g0 g0Var = this.y;
        g0Var.i();
        boolean z = this.w;
        j0 j0Var = this.f7894f;
        if (z) {
            androidx.compose.runtime.collection.c cVarZ = j0Var.f7819a.z();
            Object[] objArr = cVarZ.f6310a;
            int i2 = cVarZ.f6311c;
            for (int i3 = 0; i3 < i2; i3++) {
                f0 f0Var = (f0) objArr[i3];
                boolean zQ = f0Var.q();
                j0 j0Var2 = f0Var.H;
                if (zQ && f0Var.r() == LayoutNode$UsageByParent.InMeasureBlock) {
                    v0 v0Var = j0Var2.p;
                    androidx.compose.ui.unit.b bVar = v0Var.f7898j ? new androidx.compose.ui.unit.b(v0Var.f7713d) : null;
                    if (bVar != null) {
                        if (f0Var.D == LayoutNode$UsageByParent.NotUsed) {
                            f0Var.e();
                        }
                        zO0 = j0Var2.p.O0(bVar.f8722a);
                    } else {
                        zO0 = false;
                    }
                    if (zO0) {
                        f0.W(j0Var.f7819a, false, 7);
                    }
                }
            }
        }
        if (this.x || (!this.f7901m && !D().f7850k && this.w)) {
            this.w = false;
            LayoutNode$LayoutState layoutNode$LayoutState = j0Var.f7821d;
            j0Var.f7821d = LayoutNode$LayoutState.LayingOut;
            j0Var.f(false);
            f0 f0Var2 = j0Var.f7819a;
            q1 snapshotObserver = i0.a(f0Var2).getSnapshotObserver();
            snapshotObserver.f7864a.d(this.E, f0Var2, snapshotObserver.f7867e);
            j0Var.f7821d = layoutNode$LayoutState;
            this.x = false;
        }
        if (g0Var.f7766d) {
            g0Var.f7767e = true;
        }
        if (g0Var.b && g0Var.f()) {
            g0Var.h();
        }
        this.B = false;
    }

    @Override // androidx.compose.ui.layout.t1
    public final void w0(long j2, float f2, androidx.compose.ui.graphics.layer.b bVar) throws Throwable {
        N0(j2, f2, null, bVar);
    }

    @Override // androidx.compose.ui.layout.y0
    public final int y(int i2) {
        j0 j0Var = this.f7894f;
        if (!c0.f(j0Var.f7819a)) {
            K0();
            return j0Var.a().y(i2);
        }
        q0 q0Var = j0Var.q;
        q0Var.getClass();
        return q0Var.y(i2);
    }

    @Override // androidx.compose.ui.layout.t1
    public final void z0(long j2, float f2, Function1 function1) throws Throwable {
        N0(j2, f2, function1, null);
    }
}
