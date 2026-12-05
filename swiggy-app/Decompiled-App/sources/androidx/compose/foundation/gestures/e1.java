package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.f2;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.x1;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends y implements androidx.compose.ui.input.key.e, x1 {
    public androidx.compose.foundation.e J;
    public c0 K;
    public final androidx.compose.ui.input.nestedscroll.b L;
    public final j M;
    public final j1 N;
    public final b1 O;
    public final androidx.compose.ui.focus.z P;
    public final i Q;
    public d1 R;
    public Function2 S;
    public r0 T;
    public p1 U;

    public e1(androidx.compose.foundation.e eVar, c cVar, c0 c0Var, Orientation orientation, f1 f1Var, androidx.compose.foundation.interaction.l lVar, boolean z, boolean z2) {
        super(a1.f3339a, z, lVar, orientation);
        this.J = eVar;
        this.K = c0Var;
        androidx.compose.ui.input.nestedscroll.b bVar = new androidx.compose.ui.input.nestedscroll.b();
        this.L = bVar;
        j jVar = new j(new androidx.compose.animation.core.u(new androidx.appcompat.app.v(a1.f3341d)));
        this.M = jVar;
        androidx.compose.foundation.e eVar2 = this.J;
        c0 c0Var2 = this.K;
        j1 j1Var = new j1(f1Var, eVar2, c0Var2 == null ? jVar : c0Var2, orientation, z2, bVar, this, new c1(this, 0));
        this.N = j1Var;
        b1 b1Var = new b1(j1Var, z);
        this.O = b1Var;
        androidx.compose.ui.focus.z zVar = new androidx.compose.ui.focus.z(2, 10, null);
        a1(zVar);
        this.P = zVar;
        i iVar = new i(orientation, j1Var, z2, cVar, new c1(this, 1));
        a1(iVar);
        this.Q = iVar;
        a1(new androidx.compose.ui.input.nestedscroll.e(b1Var, bVar));
        androidx.compose.foundation.relocation.g gVar = new androidx.compose.foundation.relocation.g();
        gVar.o = iVar;
        a1(gVar);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.compose.foundation.gestures.d1] */
    @Override // androidx.compose.ui.node.x1
    public final void I0(androidx.compose.ui.semantics.b0 b0Var) {
        if (this.s && (this.R == null || this.S == null)) {
            this.R = new Function2() { // from class: androidx.compose.foundation.gestures.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    float fFloatValue = ((Float) obj).floatValue();
                    float fFloatValue2 = ((Float) obj2).floatValue();
                    e1 e1Var = this.f3347a;
                    kotlinx.coroutines.n.w(e1Var.O0(), null, null, new ScrollableNode$setScrollSemanticsActions$1$1(e1Var, fFloatValue, fFloatValue2, null), 3);
                    return Boolean.TRUE;
                }
            };
            this.S = new ScrollableNode$setScrollSemanticsActions$2(this, null);
        }
        d1 d1Var = this.R;
        if (d1Var != null) {
            kotlin.reflect.k[] kVarArr = androidx.compose.ui.semantics.y.f8268a;
            b0Var.a(androidx.compose.ui.semantics.m.f8231d, new androidx.compose.ui.semantics.a(null, d1Var));
        }
        Function2 function2 = this.S;
        if (function2 != null) {
            kotlin.reflect.k[] kVarArr2 = androidx.compose.ui.semantics.y.f8268a;
            b0Var.a(androidx.compose.ui.semantics.m.f8232e, function2);
        }
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        if (this.n) {
            androidx.compose.ui.unit.d dVar = androidx.compose.ui.node.k.j(this).z;
            j jVar = this.M;
            jVar.getClass();
            jVar.f3362a = new androidx.compose.animation.core.u(new androidx.appcompat.app.v(dVar));
        }
        r0 r0Var = this.T;
        if (r0Var != null) {
            r0Var.b(androidx.compose.ui.node.k.j(this).z);
        }
        p1 p1Var = this.U;
        if (p1Var != null) {
            p1Var.b(androidx.compose.ui.node.k.j(this).z);
        }
    }

    @Override // androidx.compose.ui.input.key.e
    public final boolean Y(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.ui.node.i, androidx.compose.ui.node.t1
    public final void g() {
        k0();
        if (this.n) {
            androidx.compose.ui.unit.d dVar = androidx.compose.ui.node.k.j(this).z;
            j jVar = this.M;
            jVar.getClass();
            jVar.f3362a = new androidx.compose.animation.core.u(new androidx.appcompat.app.v(dVar));
        }
        r0 r0Var = this.T;
        if (r0Var != null) {
            r0Var.b(androidx.compose.ui.node.k.j(this).z);
        }
        p1 p1Var = this.U;
        if (p1Var != null) {
            p1Var.b(androidx.compose.ui.node.k.j(this).z);
        }
    }

    @Override // androidx.compose.ui.input.key.e
    public final boolean g0(KeyEvent keyEvent) {
        long jFloatToRawIntBits;
        if (this.s) {
            long jM = in.swiggy.android.feature.fingerprint.e.M(keyEvent);
            int i2 = androidx.compose.ui.input.key.a.O;
            if ((androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.T()) || androidx.compose.ui.input.key.a.a(in.swiggy.android.feature.fingerprint.e.M(keyEvent), in.swiggy.android.feature.egregiouscart.d.U())) && in.swiggy.android.widget.list.unserviceable.restaurant.di.b.n(in.swiggy.android.feature.fingerprint.e.Q(keyEvent), 2) && !in.swiggy.android.feature.fingerprint.e.U(keyEvent)) {
                boolean z = this.N.f3376d == Orientation.Vertical;
                i iVar = this.Q;
                if (z) {
                    int iB1 = (int) (iVar.b1() & 4294967295L);
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(androidx.compose.ui.input.key.a.a(in.swiggy.android.feature.fingerprint.e.M(keyEvent), in.swiggy.android.feature.egregiouscart.d.U()) ? iB1 : -iB1)));
                } else {
                    int iB2 = (int) (iVar.b1() >> 32);
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(androidx.compose.ui.input.key.a.a(in.swiggy.android.feature.fingerprint.e.M(keyEvent), in.swiggy.android.feature.egregiouscart.d.U()) ? iB2 : -iB2)) << 32);
                }
                kotlinx.coroutines.n.w(O0(), null, null, new ScrollableNode$onKeyEvent$1(this, jFloatToRawIntBits, null), 3);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.foundation.gestures.y
    public final Object h1(Function2 function2, kotlin.coroutines.d dVar) {
        MutatePriority mutatePriority = MutatePriority.UserInput;
        j1 j1Var = this.N;
        Object objF = j1Var.f(mutatePriority, new ScrollableNode$drag$2$1(j1Var, null, function2), (ContinuationImpl) dVar);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
    }

    @Override // androidx.compose.foundation.gestures.y
    public final void m1(long j2) {
    }

    @Override // androidx.compose.foundation.gestures.y
    public final void n1(t tVar) {
        kotlinx.coroutines.n.w(this.L.c(), null, null, new ScrollableNode$onDragStopped$1(tVar, this, null), 3);
    }

    @Override // androidx.compose.foundation.gestures.y
    public final boolean s1() {
        j1 j1Var = this.N;
        if (j1Var.f3374a.a()) {
            return true;
        }
        androidx.compose.foundation.e eVar = j1Var.b;
        return eVar != null ? eVar.f() : false;
    }

    public final void v1(androidx.compose.foundation.e eVar, c cVar, c0 c0Var, Orientation orientation, f1 f1Var, androidx.compose.foundation.interaction.l lVar, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = true;
        boolean z5 = false;
        if (this.s != z) {
            this.O.b = z;
            z3 = true;
        } else {
            z3 = false;
        }
        c0 c0Var2 = c0Var == null ? this.M : c0Var;
        j1 j1Var = this.N;
        if (!Intrinsics.e(j1Var.f3374a, f1Var)) {
            j1Var.f3374a = f1Var;
            z5 = true;
        }
        j1Var.b = eVar;
        if (j1Var.f3376d != orientation) {
            j1Var.f3376d = orientation;
            z5 = true;
        }
        if (j1Var.f3377e != z2) {
            j1Var.f3377e = z2;
        } else {
            z4 = z5;
        }
        j1Var.f3375c = c0Var2;
        j1Var.f3378f = this.L;
        i iVar = this.Q;
        iVar.o = orientation;
        iVar.q = z2;
        iVar.r = cVar;
        this.J = eVar;
        this.K = c0Var;
        androidx.activity.n0 n0Var = a1.f3339a;
        Orientation orientation2 = j1Var.f3376d;
        Orientation orientation3 = Orientation.Vertical;
        if (orientation2 != orientation3) {
            orientation3 = Orientation.Horizontal;
        }
        u1(n0Var, z, lVar, orientation3, z4);
        if (z3) {
            this.R = null;
            this.S = null;
            androidx.compose.ui.node.c0.e(this);
        }
    }

    @Override // androidx.compose.foundation.gestures.y, androidx.compose.ui.node.t1
    public final void x(androidx.compose.ui.input.pointer.j jVar, PointerEventPass pointerEventPass, long j2) {
        int i2;
        List list = jVar.f7545a;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((Boolean) this.r.invoke(androidx.compose.ui.input.pointer.a0.a(((androidx.compose.ui.input.pointer.q) list.get(i3)).j()))).booleanValue()) {
                super.x(jVar, pointerEventPass, j2);
                break;
            }
        }
        if (this.u == null) {
            androidx.compose.foundation.w0 w0VarD = f2.d(this);
            a1(w0VarD);
            this.u = w0VarD;
        }
        if (this.s) {
            PointerEventPass pointerEventPass2 = PointerEventPass.Initial;
            j1 j1Var = this.N;
            if (pointerEventPass == pointerEventPass2 && jVar.f7549f == 6) {
                if (this.T == null) {
                    this.T = new r0(j1Var, l1.a(this), new ScrollableNode$ensureMouseWheelScrollingLogicInitialized$1(this), androidx.compose.ui.node.k.j(this).z);
                }
                r0 r0Var = this.T;
                if (r0Var != null) {
                    r0Var.i(O0());
                }
            }
            r0 r0Var2 = this.T;
            if (r0Var2 != null) {
                r0Var2.h(jVar, pointerEventPass, j2);
            }
            if (pointerEventPass == pointerEventPass2 && ((i2 = jVar.f7549f) == 10 || i2 == 11 || i2 == 12)) {
                if (this.U == null) {
                    this.U = new p1(j1Var, new ScrollableNode$ensureTrackpadScrollingLogicInitialized$1(this), androidx.compose.ui.node.k.j(this).z);
                }
                p1 p1Var = this.U;
                if (p1Var != null) {
                    p1Var.g(O0());
                }
            }
            p1 p1Var2 = this.U;
            if (p1Var2 != null) {
                p1Var2.f(jVar, pointerEventPass, j2);
            }
        }
    }
}
