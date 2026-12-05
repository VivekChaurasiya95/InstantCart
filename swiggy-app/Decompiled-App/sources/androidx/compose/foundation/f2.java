package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f2 {
    public static final void a(androidx.compose.ui.q qVar, float[] fArr, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(217541314);
        int i3 = i2 | 128 | (i0Var.i(fArr != null ? new androidx.compose.ui.graphics.n0(fArr) : null) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 16384 : 8192);
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            int i5 = i3 & (-897);
            i0Var.t();
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU);
            }
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new g(d0Var);
                i0Var.t0(objU2);
            }
            g gVar = (g) objU2;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new androidx.activity.m0(5);
                i0Var.t0(objU3);
            }
            Function1 function2 = (Function1) objU3;
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = new androidx.activity.m0(6);
                i0Var.t0(objU4);
            }
            Function1 function3 = (Function1) objU4;
            boolean zF = i0Var.f(0L) | i0Var.i(gVar) | ((i5 & 57344) == 16384) | i0Var.i(fArr != null ? new androidx.compose.ui.graphics.n0(fArr) : null);
            Object objU5 = i0Var.U();
            if (zF || objU5 == w0Var) {
                objU5 = new i(i4, gVar, function1, fArr);
                i0Var.t0(objU5);
            }
            androidx.compose.ui.viewinterop.g.b(function2, qVar, function3, null, (Function1) objU5, i0Var, 438, 8);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j(qVar, fArr, function1, i2, 0);
        }
    }

    public static final void b(androidx.compose.ui.q qVar, boolean z, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(640888974);
        int i4 = i2 | 27824 | (i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        int i5 = 0;
        if (i0Var.Z(i4 & 1, (74899 & i4) != 74898)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                i3 = i4 & (-897);
                z = true;
            } else {
                i0Var.c0();
                i3 = i4 & (-897);
            }
            i0Var.t();
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU);
            }
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU;
            Object objU2 = i0Var.U();
            Object obj = objU2;
            if (objU2 == w0Var) {
                h hVar = new h(d0Var);
                hVar.f3486f = -1;
                hVar.f3487g = -1;
                i0Var.t0(hVar);
                obj = hVar;
            }
            h hVar2 = (h) obj;
            boolean zI = i0Var.i(hVar2) | ((i3 & 458752) == 131072);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new androidx.activity.compose.i(2, function1, hVar2);
                i0Var.t0(objU3);
            }
            Function1 function2 = (Function1) objU3;
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = new androidx.activity.m0(7);
                i0Var.t0(objU4);
            }
            Function1 function3 = (Function1) objU4;
            boolean zF = i0Var.f(0L);
            Object objU5 = i0Var.U();
            if (zF || objU5 == w0Var) {
                objU5 = new k(z, i5);
                i0Var.t0(objU5);
            }
            androidx.compose.ui.viewinterop.g.b(function2, qVar, function3, null, (Function1) objU5, i0Var, 432, 8);
        } else {
            i0Var.c0();
        }
        boolean z2 = z;
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new l(qVar, z2, function1, i2, 0);
        }
    }

    public static final void c(androidx.compose.ui.q qVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-932836462);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.ui.draw.h.a(qVar, function1));
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(qVar, function1, i2, i4);
        }
    }

    public static final w0 d(u0 u0Var) {
        return new w0(u0Var);
    }

    public static final u0 e(androidx.compose.ui.node.j jVar) {
        androidx.compose.ui.node.b2 b2VarE = androidx.compose.ui.node.k.e(jVar, w0.p);
        w0 w0Var = b2VarE instanceof w0 ? (w0) b2VarE : null;
        if (w0Var != null) {
            return w0Var.o;
        }
        return null;
    }

    public static final l2 f(androidx.compose.runtime.m mVar) {
        Object[] objArr = new Object[0];
        boolean zE = ((androidx.compose.runtime.i0) mVar).e(0);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        if (zE || objU == androidx.compose.runtime.l.f6605a) {
            objU = new androidx.activity.compose.b(6);
            i0Var.t0(objU);
        }
        return (l2) androidx.compose.runtime.saveable.k.b(objArr, l2.f3528j, (Function0) objU, i0Var, 0);
    }

    public static androidx.compose.ui.q g(androidx.compose.ui.q qVar, l2 l2Var, boolean z) {
        Orientation orientation = z ? Orientation.Vertical : Orientation.Horizontal;
        androidx.compose.foundation.interaction.l lVar = l2Var.f3531d;
        Orientation orientation2 = Orientation.Vertical;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        return qVar.then(orientation == orientation2 ? androidx.compose.ui.draw.n.a(nVar, z0.f5334c) : androidx.compose.ui.draw.n.a(nVar, z0.b)).then(new m2(null, null, null, orientation, l2Var, lVar, true, true)).then(new o2(l2Var, z));
    }

    public static final void h(c cVar, Function1 function1) {
        androidx.compose.ui.node.k.l(cVar, w0.p, new androidx.compose.animation.core.d1(1, function1));
    }
}
