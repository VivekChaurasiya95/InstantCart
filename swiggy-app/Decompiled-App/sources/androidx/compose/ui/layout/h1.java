package androidx.compose.ui.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h1 extends androidx.compose.ui.p implements androidx.compose.ui.node.j1 {
    public Function0 o;
    public androidx.compose.ui.spatial.d p;
    public kotlinx.coroutines.u1 q;
    public boolean r;
    public androidx.compose.ui.spatial.c s;
    public androidx.compose.ui.spatial.c t;
    public final Function1 u = new Function1<androidx.compose.ui.spatial.c, Unit>() { // from class: androidx.compose.ui.layout.OnFirstVisibleNode$rectChanged$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            h1 h1Var = this.b;
            h1Var.a1(1.0f, (androidx.compose.ui.spatial.c) obj, h1Var.t);
            return Unit.f87273a;
        }
    };

    public h1(Function0 function0) {
        this.o = function0;
    }

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        b1();
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        androidx.compose.ui.spatial.d dVar = this.p;
        if (dVar != null) {
            dVar.b();
        }
        b1();
        this.p = i0.i(this, this.u);
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        androidx.compose.ui.spatial.d dVar = this.p;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // androidx.compose.ui.p
    public final void U0() {
        kotlinx.coroutines.u1 u1Var = this.q;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.q = null;
        this.r = false;
        this.s = null;
        if (Intrinsics.e(this.t, null)) {
            return;
        }
        this.t = null;
        androidx.compose.ui.spatial.c cVar = this.s;
        if (cVar != null) {
            a1(1.0f, cVar, null);
        }
    }

    public final void a1(float f2, androidx.compose.ui.spatial.c cVar, androidx.compose.ui.spatial.c cVar2) {
        float fA;
        kotlinx.coroutines.u1 u1Var;
        this.s = cVar;
        if (cVar2 != null) {
            cVar.getClass();
            long j2 = cVar2.f8282a;
            long j3 = cVar2.b;
            fA = cVar.a((int) (j2 >> 32), (int) j2, (int) (j3 >> 32), (int) j3);
        } else {
            long j4 = cVar.f8285e;
            fA = cVar.a(0, 0, (int) (j4 >> 32), (int) j4);
        }
        boolean z = fA > 1.0f || fA == 1.0f;
        if (z && !this.r) {
            androidx.compose.ui.spatial.d dVar = this.p;
            if (dVar != null) {
                dVar.b();
            }
            kotlinx.coroutines.u1 u1Var2 = this.q;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            this.o.invoke();
        } else if (!z && this.r && (u1Var = this.q) != null) {
            u1Var.e(null);
        }
        this.r = z;
    }

    public final void b1() {
        if (Intrinsics.e(this.t, null)) {
            return;
        }
        this.t = null;
        androidx.compose.ui.spatial.c cVar = this.s;
        if (cVar != null) {
            a1(1.0f, cVar, null);
        }
    }
}
