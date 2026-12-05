package androidx.compose.ui.layout;

import androidx.compose.runtime.w2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class o1 extends androidx.compose.ui.p implements androidx.compose.ui.node.j1, androidx.compose.ui.node.d2 {
    public long o;
    public float p;
    public Function1 q;
    public a0 r;
    public androidx.compose.ui.spatial.d s;
    public kotlinx.coroutines.u1 t;
    public boolean u;
    public boolean v;
    public androidx.compose.ui.spatial.c w;
    public androidx.compose.ui.spatial.c x;
    public final Function1 y = new Function1<androidx.compose.ui.spatial.c, Unit>() { // from class: androidx.compose.ui.layout.OnVisibilityChangedNode$rectChanged$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            androidx.compose.ui.spatial.c cVar = (androidx.compose.ui.spatial.c) obj;
            o1 o1Var = this.b;
            a0 a0Var = o1Var.r;
            androidx.compose.ui.spatial.c cVar2 = a0Var != null ? (androidx.compose.ui.spatial.c) ((w2) a0Var.f7610a).getValue() : null;
            o1Var.x = cVar2;
            o1Var.a1(o1Var.p, cVar, cVar2);
            return Unit.f87273a;
        }
    };

    public o1(long j2, float f2, a0 a0Var, Function1 function1) {
        this.o = j2;
        this.p = f2;
        this.q = function1;
        this.r = a0Var;
    }

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        e1();
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        androidx.compose.ui.spatial.d dVar = this.s;
        if (dVar != null) {
            dVar.b();
        }
        this.s = i0.i(this, this.y);
        e1();
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        androidx.compose.ui.spatial.d dVar = this.s;
        if (dVar != null) {
            dVar.b();
        }
        b1();
    }

    @Override // androidx.compose.ui.p
    public final void U0() {
        b1();
        kotlinx.coroutines.u1 u1Var = this.t;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.t = null;
        this.u = false;
        this.w = null;
        this.x = null;
    }

    public final void a1(float f2, androidx.compose.ui.spatial.c cVar, androidx.compose.ui.spatial.c cVar2) {
        float fA;
        this.w = cVar;
        if (cVar2 != null || this.r == null) {
            if (cVar2 != null) {
                cVar.getClass();
                long j2 = cVar2.f8282a;
                long j3 = cVar2.b;
                fA = cVar.a((int) (j2 >> 32), (int) j2, (int) (j3 >> 32), (int) j3);
            } else {
                long j4 = cVar.f8285e;
                fA = cVar.a(0, 0, (int) (j4 >> 32), (int) j4);
            }
            boolean z = fA > f2 || fA == 1.0f;
            if (z != this.u) {
                this.u = z;
                kotlinx.coroutines.u1 u1Var = this.t;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                this.t = null;
                if (z != this.v) {
                    if (!z || this.o <= 0) {
                        d1();
                    } else {
                        this.t = kotlinx.coroutines.n.w(O0(), null, null, new OnVisibilityChangedNode$checkVisibility$1(this, null), 3);
                    }
                }
            }
        }
    }

    public final void b1() {
        kotlinx.coroutines.u1 u1Var = this.t;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.t = null;
        this.u = false;
        if (this.v) {
            d1();
        }
    }

    public final void c1() {
        b1();
    }

    public final void d1() {
        kotlinx.coroutines.u1 u1Var = this.t;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.t = null;
        this.q.invoke(Boolean.valueOf(this.u));
        this.v = this.u;
    }

    public final void e1() {
        if (this.r != null) {
            androidx.compose.ui.node.c0.g(this, new Function0<Unit>() { // from class: androidx.compose.ui.layout.OnVisibilityChangedNode$updateViewport$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    o1 o1Var = this.b;
                    a0 a0Var = o1Var.r;
                    androidx.compose.ui.spatial.c cVar = a0Var != null ? (androidx.compose.ui.spatial.c) ((w2) a0Var.f7610a).getValue() : null;
                    if (!Intrinsics.e(o1Var.x, cVar)) {
                        o1Var.x = cVar;
                        androidx.compose.ui.spatial.c cVar2 = o1Var.w;
                        if (cVar2 != null) {
                            o1Var.a1(o1Var.p, cVar2, cVar);
                        }
                    }
                    return Unit.f87273a;
                }
            });
            return;
        }
        if (this.x != null) {
            this.x = null;
            androidx.compose.ui.spatial.c cVar = this.w;
            if (cVar != null) {
                a1(this.p, cVar, null);
            }
        }
    }
}
