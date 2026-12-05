package androidx.compose.ui.node;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 extends androidx.compose.ui.layout.t1 implements androidx.compose.ui.layout.y0, b, z0 {
    public boolean C;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j0 f7856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7857g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7861k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7862l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7863m;
    public androidx.compose.ui.unit.b n;
    public Function1 p;
    public androidx.compose.ui.graphics.layer.b q;
    public boolean v;
    public Object y;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7858h = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7859i = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LayoutNode$UsageByParent f7860j = LayoutNode$UsageByParent.NotUsed;
    public long o = 0;
    public LookaheadPassDelegate$PlacedState r = LookaheadPassDelegate$PlacedState.IsNotPlaced;
    public final k0 s = new k0(this);
    public final androidx.compose.runtime.collection.c t = new androidx.compose.runtime.collection.c(new q0[16]);
    public boolean u = true;
    public final Function0 w = new Function0<Unit>() { // from class: androidx.compose.ui.node.LookaheadPassDelegate$layoutChildrenBlock$1

        /* JADX INFO: renamed from: androidx.compose.ui.node.LookaheadPassDelegate$layoutChildrenBlock$1$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/b;", "child", "", "invoke", "(Landroidx/compose/ui/node/b;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        final class AnonymousClass1 extends Lambda implements Function1<b, Unit> {
            public static final AnonymousClass1 b = new AnonymousClass1(1);

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((b) obj).a().f7766d = false;
                return Unit.f87273a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.node.LookaheadPassDelegate$layoutChildrenBlock$1$4, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/b;", "child", "", "invoke", "(Landroidx/compose/ui/node/b;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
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
            q0 q0Var = this.b;
            j0 j0Var = q0Var.f7856f;
            j0Var.f7825h = 0;
            androidx.compose.runtime.collection.c cVarZ = j0Var.f7819a.z();
            Object[] objArr = cVarZ.f6310a;
            int i2 = cVarZ.f6311c;
            for (int i3 = 0; i3 < i2; i3++) {
                q0 q0Var2 = ((f0) objArr[i3]).H.q;
                q0Var2.getClass();
                q0Var2.f7858h = q0Var2.f7859i;
                q0Var2.f7859i = Integer.MAX_VALUE;
                if (q0Var2.f7860j == LayoutNode$UsageByParent.InLayoutBlock) {
                    q0Var2.f7860j = LayoutNode$UsageByParent.NotUsed;
                }
            }
            q0Var.Z(AnonymousClass1.b);
            s sVar = q0Var.D().Y;
            if (sVar != null) {
                boolean z = sVar.f7850k;
                List listN = j0Var.f7819a.n();
                int size = listN.size();
                for (int i4 = 0; i4 < size; i4++) {
                    o0 o0VarF1 = ((g1) ((f0) ((androidx.compose.runtime.collection.b) listN).get(i4)).G.f7781e).f1();
                    if (o0VarF1 != null) {
                        o0VarF1.f7850k = z;
                    }
                }
            }
            s sVar2 = q0Var.D().Y;
            sVar2.getClass();
            sVar2.P0().b();
            if (q0Var.D().Y != null) {
                List listN2 = j0Var.f7819a.n();
                int size2 = listN2.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    o0 o0VarF2 = ((g1) ((f0) ((androidx.compose.runtime.collection.b) listN2).get(i5)).G.f7781e).f1();
                    if (o0VarF2 != null) {
                        o0VarF2.f7850k = false;
                    }
                }
            }
            androidx.compose.runtime.collection.c cVarZ2 = j0Var.f7819a.z();
            Object[] objArr2 = cVarZ2.f6310a;
            int i6 = cVarZ2.f6311c;
            for (int i7 = 0; i7 < i6; i7++) {
                q0 q0Var3 = ((f0) objArr2[i7]).H.q;
                q0Var3.getClass();
                int i8 = q0Var3.f7858h;
                int i9 = q0Var3.f7859i;
                if (i8 != i9 && i9 == Integer.MAX_VALUE) {
                    q0Var3.Q0(true);
                }
            }
            q0Var.Z(AnonymousClass4.b);
            return Unit.f87273a;
        }
    };
    public boolean x = true;
    public long z = androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15);
    public final Function0 A = new Function0<Unit>() { // from class: androidx.compose.ui.node.LookaheadPassDelegate$performMeasureBlock$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            q0 q0Var = this.b;
            o0 o0VarF1 = q0Var.f7856f.a().f1();
            o0VarF1.getClass();
            o0VarF1.R(q0Var.z);
            return Unit.f87273a;
        }
    };
    public final Function0 B = new Function0<Unit>() { // from class: androidx.compose.ui.node.LookaheadPassDelegate$layoutModifierBlock$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            o0 o0VarF1;
            q0 q0Var = this.b;
            j0 j0Var = q0Var.f7856f;
            androidx.compose.ui.layout.s1 placementScope = null;
            if (c0.f(j0Var.f7819a) || j0Var.f7820c) {
                g1 g1Var = j0Var.a().t;
                if (g1Var != null) {
                    placementScope = g1Var.f7851l;
                }
            } else {
                g1 g1Var2 = j0Var.a().t;
                if (g1Var2 != null && (o0VarF1 = g1Var2.f1()) != null) {
                    placementScope = o0VarF1.f7851l;
                }
            }
            if (placementScope == null) {
                placementScope = i0.a(j0Var.f7819a).getPlacementScope();
            }
            o0 o0VarF2 = j0Var.a().f1();
            o0VarF2.getClass();
            androidx.compose.ui.layout.s1.i(placementScope, o0VarF2, q0Var.o);
            return Unit.f87273a;
        }
    };

    public q0(j0 j0Var) {
        this.f7856f = j0Var;
        this.y = j0Var.p.s;
    }

    @Override // androidx.compose.ui.node.b
    public final t D() {
        return (t) this.f7856f.f7819a.G.f7780d;
    }

    public final List G0() {
        j0 j0Var = this.f7856f;
        j0Var.f7819a.n();
        boolean z = this.u;
        androidx.compose.runtime.collection.c cVar = this.t;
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
                q0 q0Var = f0Var2.H.q;
                q0Var.getClass();
                cVar.b(q0Var);
            } else {
                q0 q0Var2 = f0Var2.H.q;
                q0Var2.getClass();
                Object[] objArr2 = cVar.f6310a;
                Object obj = objArr2[i3];
                objArr2[i3] = q0Var2;
            }
        }
        cVar.l(((androidx.compose.runtime.collection.b) f0Var.n()).f6309a.f6311c, cVar.f6311c);
        this.u = false;
        return cVar.f();
    }

    @Override // androidx.compose.ui.layout.y0
    public final int H(int i2) {
        V0();
        o0 o0VarF1 = this.f7856f.a().f1();
        o0VarF1.getClass();
        return o0VarF1.H(i2);
    }

    public final androidx.compose.ui.unit.b I0() {
        return this.n;
    }

    @Override // androidx.compose.ui.node.b
    public final int J() {
        return this.f7859i;
    }

    public final boolean J0() {
        return this.v;
    }

    public final LayoutNode$UsageByParent K0() {
        return this.f7860j;
    }

    public final boolean L0() {
        j0 j0Var = this.f7856f;
        return c0.f(j0Var.f7819a) || j0Var.f7820c;
    }

    public final boolean M0() {
        return this.f7862l;
    }

    public final void N0(boolean z) {
        f0 f0VarV;
        j0 j0Var = this.f7856f;
        f0 f0VarV2 = j0Var.f7819a.v();
        LayoutNode$UsageByParent layoutNode$UsageByParent = j0Var.f7819a.D;
        if (f0VarV2 == null || layoutNode$UsageByParent == LayoutNode$UsageByParent.NotUsed) {
            return;
        }
        while (f0VarV2.D == layoutNode$UsageByParent && (f0VarV = f0VarV2.v()) != null) {
            f0VarV2 = f0VarV;
        }
        int i2 = p0.b[layoutNode$UsageByParent.ordinal()];
        if (i2 == 1) {
            if (f0VarV2.f7809i != null) {
                f0.U(f0VarV2, z, 6);
                return;
            } else {
                f0.W(f0VarV2, z, 6);
                return;
            }
        }
        if (i2 != 2) {
            defpackage.e.f("Intrinsics isn't used by the parent");
        } else if (f0VarV2.f7809i != null) {
            f0VarV2.T(z);
        } else {
            f0VarV2.V(z);
        }
    }

    @Override // androidx.compose.ui.layout.y0
    public final int O(int i2) {
        V0();
        o0 o0VarF1 = this.f7856f.a().f1();
        o0VarF1.getClass();
        return o0VarF1.O(i2);
    }

    public final void O0() {
        this.x = true;
    }

    public final boolean P0() {
        return this.r != LookaheadPassDelegate$PlacedState.IsNotPlaced;
    }

    public final void Q0(boolean z) {
        if (z && L0()) {
            return;
        }
        if (z || L0()) {
            this.r = LookaheadPassDelegate$PlacedState.IsNotPlaced;
            androidx.compose.runtime.collection.c cVarZ = this.f7856f.f7819a.z();
            Object[] objArr = cVarZ.f6310a;
            int i2 = cVarZ.f6311c;
            for (int i3 = 0; i3 < i2; i3++) {
                q0 q0Var = ((f0) objArr[i3]).H.q;
                q0Var.getClass();
                q0Var.Q0(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    @Override // androidx.compose.ui.layout.y0
    public final androidx.compose.ui.layout.t1 R(long j2) {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        j0 j0Var = this.f7856f;
        f0 f0Var = j0Var.f7819a;
        f0 f0Var2 = j0Var.f7819a;
        f0 f0VarV = f0Var.v();
        if ((f0VarV != null ? f0VarV.H.f7821d : null) == LayoutNode$LayoutState.LookaheadMeasuring) {
            j0Var.b = false;
        } else {
            f0 f0VarV2 = f0Var2.v();
            if ((f0VarV2 != null ? f0VarV2.H.f7821d : null) == LayoutNode$LayoutState.LookaheadLayingOut) {
                j0Var.b = false;
            }
        }
        f0 f0VarV3 = f0Var2.v();
        if (f0VarV3 != null) {
            j0 j0Var2 = f0VarV3.H;
            if (this.f7860j != LayoutNode$UsageByParent.NotUsed && !f0Var2.F) {
                androidx.compose.ui.internal.a.c("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int i2 = p0.f7853a[j0Var2.f7821d.ordinal()];
            if (i2 == 1 || i2 == 2) {
                layoutNode$UsageByParent = LayoutNode$UsageByParent.InMeasureBlock;
            } else {
                if (i2 != 3 && i2 != 4) {
                    androidx.core.view.d2.n(j0Var2.f7821d, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                    return null;
                }
                layoutNode$UsageByParent = LayoutNode$UsageByParent.InLayoutBlock;
            }
            this.f7860j = layoutNode$UsageByParent;
        } else {
            this.f7860j = LayoutNode$UsageByParent.NotUsed;
        }
        if (f0Var2.D == LayoutNode$UsageByParent.NotUsed) {
            f0Var2.e();
        }
        a1(j2);
        return this;
    }

    public final void R0() {
        LookaheadPassDelegate$PlacedState lookaheadPassDelegate$PlacedState = this.r;
        j0 j0Var = this.f7856f;
        boolean z = j0Var.f7820c;
        f0 f0Var = j0Var.f7819a;
        if (z) {
            this.r = LookaheadPassDelegate$PlacedState.IsPlacedInApproach;
        } else {
            this.r = LookaheadPassDelegate$PlacedState.IsPlacedInLookahead;
        }
        if (lookaheadPassDelegate$PlacedState != LookaheadPassDelegate$PlacedState.IsPlacedInLookahead && j0Var.f7822e) {
            f0.U(f0Var, true, 6);
        }
        androidx.compose.runtime.collection.c cVarZ = f0Var.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f0 f0Var2 = (f0) objArr[i3];
            q0 q0Var = f0Var2.H.q;
            if (q0Var == null) {
                com.google.gson.internal.c.t("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                return;
            }
            if (q0Var.f7859i != Integer.MAX_VALUE) {
                q0Var.R0();
                f0.X(f0Var2);
            }
        }
    }

    public final void S0() {
        j0 j0Var = this.f7856f;
        if (j0Var.o > 0) {
            androidx.compose.runtime.collection.c cVarZ = j0Var.f7819a.z();
            Object[] objArr = cVarZ.f6310a;
            int i2 = cVarZ.f6311c;
            for (int i3 = 0; i3 < i2; i3++) {
                f0 f0Var = (f0) objArr[i3];
                j0 j0Var2 = f0Var.H;
                if ((j0Var2.f7830m || j0Var2.n) && !j0Var2.f7823f) {
                    f0Var.T(false);
                }
                q0 q0Var = j0Var2.q;
                if (q0Var != null) {
                    q0Var.S0();
                }
            }
        }
    }

    public final void T0() {
        if (this.r == LookaheadPassDelegate$PlacedState.IsNotPlaced) {
            j0 j0Var = this.f7856f;
            if (c0.f(j0Var.f7819a)) {
                return;
            }
            j0Var.f7820c = true;
        }
    }

    public final void U0() {
        this.r = LookaheadPassDelegate$PlacedState.IsPlacedInLookahead;
    }

    public final void V0() {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        j0 j0Var = this.f7856f;
        f0.U(j0Var.f7819a, false, 7);
        f0 f0Var = j0Var.f7819a;
        f0 f0VarV = f0Var.v();
        if (f0VarV == null || f0Var.D != LayoutNode$UsageByParent.NotUsed) {
            return;
        }
        int i2 = p0.f7853a[f0VarV.H.f7821d.ordinal()];
        if (i2 != 2) {
            layoutNode$UsageByParent = i2 != 3 ? f0VarV.D : LayoutNode$UsageByParent.InLayoutBlock;
        } else {
            layoutNode$UsageByParent = LayoutNode$UsageByParent.InMeasureBlock;
        }
        f0Var.D = layoutNode$UsageByParent;
    }

    public final void W0() {
        this.f7859i = Integer.MAX_VALUE;
        this.f7858h = Integer.MAX_VALUE;
        this.r = LookaheadPassDelegate$PlacedState.IsNotPlaced;
    }

    public final void X0() {
        LayoutNode$LayoutState layoutNode$LayoutState;
        this.C = true;
        j0 j0Var = this.f7856f;
        f0 f0VarV = j0Var.f7819a.v();
        LookaheadPassDelegate$PlacedState lookaheadPassDelegate$PlacedState = this.r;
        if ((lookaheadPassDelegate$PlacedState != LookaheadPassDelegate$PlacedState.IsPlacedInLookahead && !j0Var.f7820c) || (lookaheadPassDelegate$PlacedState != LookaheadPassDelegate$PlacedState.IsPlacedInApproach && j0Var.f7820c)) {
            R0();
            if (this.f7857g && f0VarV != null) {
                f0VarV.T(false);
            }
        }
        if (f0VarV != null) {
            j0 j0Var2 = f0VarV.H;
            if (!this.f7857g && ((layoutNode$LayoutState = j0Var2.f7821d) == LayoutNode$LayoutState.LayingOut || layoutNode$LayoutState == LayoutNode$LayoutState.LookaheadLayingOut)) {
                if (this.f7859i != Integer.MAX_VALUE) {
                    androidx.compose.ui.internal.a.c("Place was called on a node which was placed already");
                }
                int i2 = j0Var2.f7825h;
                this.f7859i = i2;
                j0Var2.f7825h = i2 + 1;
            }
        } else {
            this.f7859i = 0;
        }
        t();
    }

    public final void Y0(long j2) {
        LayoutNode$LayoutState layoutNode$LayoutState = LayoutNode$LayoutState.LookaheadMeasuring;
        j0 j0Var = this.f7856f;
        j0Var.f7821d = layoutNode$LayoutState;
        j0Var.f7822e = false;
        this.z = j2;
        f0 f0Var = j0Var.f7819a;
        q1 snapshotObserver = i0.a(f0Var).getSnapshotObserver();
        snapshotObserver.f7864a.d(this.A, f0Var, snapshotObserver.b);
        j0Var.f7823f = true;
        j0Var.f7824g = true;
        boolean zF = c0.f(f0Var);
        v0 v0Var = j0Var.p;
        if (zF) {
            v0Var.w = true;
            v0Var.x = true;
        } else {
            v0Var.v = true;
        }
        j0Var.f7821d = LayoutNode$LayoutState.Idle;
    }

    @Override // androidx.compose.ui.node.b
    public final void Z(Function1 function1) {
        androidx.compose.runtime.collection.c cVarZ = this.f7856f.f7819a.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            q0 q0Var = ((f0) objArr[i3]).H.q;
            q0Var.getClass();
            function1.invoke(q0Var);
        }
    }

    public final void Z0(long j2, androidx.compose.ui.graphics.layer.b bVar, Function1 function1) throws Throwable {
        j0 j0Var = this.f7856f;
        f0 f0Var = j0Var.f7819a;
        f0 f0Var2 = j0Var.f7819a;
        try {
            f0 f0VarV = f0Var.v();
            LayoutNode$LayoutState layoutNode$LayoutState = f0VarV != null ? f0VarV.H.f7821d : null;
            LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.LookaheadLayingOut;
            if (layoutNode$LayoutState == layoutNode$LayoutState2) {
                j0Var.f7820c = false;
            }
            if (f0Var2.R) {
                androidx.compose.ui.internal.a.a("place is called on a deactivated node");
            }
            j0Var.f7821d = layoutNode$LayoutState2;
            this.f7862l = true;
            this.C = false;
            if (!androidx.compose.ui.unit.k.b(j2, this.o)) {
                if (j0Var.n || j0Var.f7830m) {
                    j0Var.f7823f = true;
                }
                S0();
            }
            o1 o1VarA = i0.a(f0Var2);
            this.o = j2;
            if (j0Var.f7823f || !P0()) {
                j0Var.g(false);
                this.s.f7769g = false;
                q1 snapshotObserver = o1VarA.getSnapshotObserver();
                snapshotObserver.f7864a.d(this.B, f0Var2, snapshotObserver.f7869g);
            } else {
                o0 o0VarF1 = j0Var.a().f1();
                o0VarF1.getClass();
                o0VarF1.d1(androidx.compose.ui.unit.k.d(j2, o0VarF1.f7714e));
                X0();
            }
            this.p = function1;
            this.q = bVar;
            j0Var.f7821d = LayoutNode$LayoutState.Idle;
        } catch (Throwable th) {
            f0Var.Z(th);
            throw null;
        }
    }

    @Override // androidx.compose.ui.node.b
    public final a a() {
        return this.s;
    }

    public final boolean a1(long j2) throws Throwable {
        j0 j0Var = this.f7856f;
        f0 f0Var = j0Var.f7819a;
        f0 f0Var2 = j0Var.f7819a;
        try {
            if (f0Var.R) {
                androidx.compose.ui.internal.a.a("measure is called on a deactivated node");
            }
            f0 f0VarV = f0Var2.v();
            f0Var2.F = f0Var2.F || (f0VarV != null && f0VarV.F);
            if (!f0Var2.H.f7822e) {
                androidx.compose.ui.unit.b bVar = this.n;
                if (bVar == null ? false : androidx.compose.ui.unit.b.c(bVar.f8722a, j2)) {
                    o1 o1Var = f0Var2.o;
                    if (o1Var != null) {
                        ((androidx.compose.ui.platform.u) o1Var).k(f0Var2, true);
                    }
                    f0Var2.Y();
                    return false;
                }
            }
            this.n = new androidx.compose.ui.unit.b(j2);
            F0(j2);
            this.s.f7768f = false;
            Z(LookaheadPassDelegate$remeasure$1$2.b);
            long j3 = this.f7863m ? this.f7712c : -9223372034707292160L;
            this.f7863m = true;
            o0 o0VarF1 = j0Var.a().f1();
            if (!(o0VarF1 != null)) {
                androidx.compose.ui.internal.a.c("Lookahead result from lookaheadRemeasure cannot be null");
            }
            q0 q0Var = j0Var.q;
            if (q0Var != null) {
                q0Var.Y0(j2);
            }
            D0((((long) o0VarF1.f7711a) << 32) | (((long) o0VarF1.b) & 4294967295L));
            return (((int) (j3 >> 32)) == o0VarF1.f7711a && ((int) (j3 & 4294967295L)) == o0VarF1.b) ? false : true;
        } catch (Throwable th) {
            f0Var.Z(th);
            throw null;
        }
    }

    @Override // androidx.compose.ui.layout.y0
    public final int b(int i2) {
        V0();
        o0 o0VarF1 = this.f7856f.a().f1();
        o0VarF1.getClass();
        return o0VarF1.b(i2);
    }

    public final void b1() {
        f0 f0VarV;
        try {
            this.f7857g = true;
            if (!this.f7862l) {
                androidx.compose.ui.internal.a.c("replace() called on item that was not placed");
            }
            this.C = false;
            boolean zP0 = P0();
            Z0(this.o, this.q, this.p);
            if (zP0 && !this.C && (f0VarV = this.f7856f.f7819a.v()) != null) {
                f0VarV.T(false);
            }
        } finally {
            this.f7857g = false;
        }
    }

    public final void c1() {
        this.u = true;
    }

    public final void d1(LayoutNode$UsageByParent layoutNode$UsageByParent) {
        this.f7860j = layoutNode$UsageByParent;
    }

    @Override // androidx.compose.ui.node.b
    public final b e() {
        j0 j0Var;
        f0 f0VarV = this.f7856f.f7819a.v();
        if (f0VarV == null || (j0Var = f0VarV.H) == null) {
            return null;
        }
        return j0Var.q;
    }

    public final void e1() {
        this.f7859i = Integer.MAX_VALUE;
    }

    @Override // androidx.compose.ui.node.b
    public final void f0() {
        f0.U(this.f7856f.f7819a, false, 7);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final boolean f1() {
        Object obj = this.y;
        j0 j0Var = this.f7856f;
        if (obj == null) {
            o0 o0VarF1 = j0Var.a().f1();
            o0VarF1.getClass();
            if (o0VarF1.p.m() != null) {
                if (this.x) {
                    this.x = false;
                    o0 o0VarF2 = j0Var.a().f1();
                    o0VarF2.getClass();
                    this.y = o0VarF2.p.m();
                    return true;
                }
            }
        } else if (this.x) {
            this.x = false;
            o0 o0VarF3 = j0Var.a().f1();
            o0VarF3.getClass();
            this.y = o0VarF3.p.m();
            return true;
        }
        return false;
    }

    @Override // androidx.compose.ui.layout.t1
    public final int g0(androidx.compose.ui.layout.a aVar) {
        j0 j0Var = this.f7856f;
        f0 f0VarV = j0Var.f7819a.v();
        LayoutNode$LayoutState layoutNode$LayoutState = f0VarV != null ? f0VarV.H.f7821d : null;
        LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.LookaheadMeasuring;
        k0 k0Var = this.s;
        if (layoutNode$LayoutState == layoutNode$LayoutState2) {
            k0Var.f7765c = true;
        } else {
            f0 f0VarV2 = j0Var.f7819a.v();
            if ((f0VarV2 != null ? f0VarV2.H.f7821d : null) == LayoutNode$LayoutState.LookaheadLayingOut) {
                k0Var.f7766d = true;
            }
        }
        this.f7861k = true;
        o0 o0VarF1 = j0Var.a().f1();
        o0VarF1.getClass();
        int iG0 = o0VarF1.g0(aVar);
        this.f7861k = false;
        return iG0;
    }

    @Override // androidx.compose.ui.layout.t1
    public final int k0() {
        o0 o0VarF1 = this.f7856f.a().f1();
        o0VarF1.getClass();
        return o0VarF1.k0();
    }

    @Override // androidx.compose.ui.layout.t1, androidx.compose.ui.layout.y0
    public final Object m() {
        return this.y;
    }

    @Override // androidx.compose.ui.layout.t1
    public final int m0() {
        o0 o0VarF1 = this.f7856f.a().f1();
        o0VarF1.getClass();
        return o0VarF1.m0();
    }

    @Override // androidx.compose.ui.node.z0
    public final void o(boolean z) {
        o0 o0VarF1;
        j0 j0Var = this.f7856f;
        o0 o0VarF2 = j0Var.a().f1();
        if (Boolean.valueOf(z).equals(o0VarF2 != null ? Boolean.valueOf(o0VarF2.f7848i) : null) || (o0VarF1 = j0Var.a().f1()) == null) {
            return;
        }
        o0VarF1.f7848i = z;
    }

    @Override // androidx.compose.ui.node.b
    public final void requestLayout() {
        f0 f0Var = this.f7856f.f7819a;
        b0 b0Var = f0.S;
        f0Var.T(false);
    }

    @Override // androidx.compose.ui.node.b
    public final void t() {
        this.v = true;
        k0 k0Var = this.s;
        k0Var.i();
        j0 j0Var = this.f7856f;
        boolean z = j0Var.f7823f;
        f0 f0Var = j0Var.f7819a;
        if (z) {
            androidx.compose.runtime.collection.c cVarZ = f0Var.z();
            Object[] objArr = cVarZ.f6310a;
            int i2 = cVarZ.f6311c;
            for (int i3 = 0; i3 < i2; i3++) {
                f0 f0Var2 = (f0) objArr[i3];
                j0 j0Var2 = f0Var2.H;
                if (j0Var2.f7822e && f0Var2.s() == LayoutNode$UsageByParent.InMeasureBlock) {
                    q0 q0Var = j0Var2.q;
                    q0Var.getClass();
                    q0 q0Var2 = j0Var2.q;
                    androidx.compose.ui.unit.b bVarI0 = q0Var2 != null ? q0Var2.I0() : null;
                    bVarI0.getClass();
                    if (q0Var.a1(bVarI0.f8722a)) {
                        f0.U(f0Var, false, 7);
                    }
                }
            }
        }
        s sVar = D().Y;
        sVar.getClass();
        if (j0Var.f7824g || (!this.f7861k && !sVar.f7850k && j0Var.f7823f)) {
            j0Var.f7823f = false;
            LayoutNode$LayoutState layoutNode$LayoutState = j0Var.f7821d;
            j0Var.f7821d = LayoutNode$LayoutState.LookaheadLayingOut;
            j0Var.h(false);
            q1 snapshotObserver = i0.a(f0Var).getSnapshotObserver();
            snapshotObserver.f7864a.d(this.w, f0Var, snapshotObserver.f7870h);
            j0Var.f7821d = layoutNode$LayoutState;
            if (j0Var.f7830m && sVar.f7850k) {
                requestLayout();
            }
            j0Var.f7824g = false;
        }
        if (k0Var.f7766d) {
            k0Var.f7767e = true;
        }
        if (k0Var.b && k0Var.f()) {
            k0Var.h();
        }
        this.v = false;
    }

    @Override // androidx.compose.ui.layout.t1
    public final void w0(long j2, float f2, androidx.compose.ui.graphics.layer.b bVar) throws Throwable {
        Z0(j2, bVar, null);
    }

    @Override // androidx.compose.ui.layout.y0
    public final int y(int i2) {
        V0();
        o0 o0VarF1 = this.f7856f.a().f1();
        o0VarF1.getClass();
        return o0VarF1.y(i2);
    }

    @Override // androidx.compose.ui.layout.t1
    public final void z0(long j2, float f2, Function1 function1) throws Throwable {
        Z0(j2, null, function1);
    }
}
