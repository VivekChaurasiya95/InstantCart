package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class n1 {
    public static final void a(androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        q qVar2 = q.f3619c;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        int iHashCode = Long.hashCode(i0Var.T);
        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(mVar, qVar);
        androidx.compose.runtime.internal.k kVarM = i0Var.m();
        androidx.compose.ui.node.g.N0.getClass();
        Function0 function0 = androidx.compose.ui.node.f.b;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.n0();
        if (i0Var2.S) {
            i0Var2.l(function0);
        } else {
            i0Var2.w0();
        }
        androidx.compose.runtime.j.r(mVar, qVar2, androidx.compose.ui.node.f.f7797g);
        androidx.compose.runtime.j.r(mVar, kVarM, androidx.compose.ui.node.f.f7796f);
        androidx.compose.runtime.j.q(mVar, androidx.compose.ui.node.f.f7801k);
        androidx.compose.runtime.j.r(mVar, qVarD, androidx.compose.ui.node.f.f7794d);
        androidx.compose.runtime.j.r(mVar, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
        i0Var2.s(true);
    }

    public static final androidx.compose.ui.q b() {
        return new u1(16.0f, 2.0f, false, new androidx.activity.m0(20));
    }

    public static final f2 c(androidx.compose.ui.layout.y0 y0Var) {
        Object objM = y0Var.m();
        if (objM instanceof f2) {
            return (f2) objM;
        }
        return null;
    }

    public static final float d(f2 f2Var) {
        return f2Var != null ? f2Var.f3567a : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public static final androidx.compose.ui.q e(androidx.compose.ui.q qVar, IntrinsicSize intrinsicSize) {
        return qVar.then(new l1(intrinsicSize, androidx.compose.ui.platform.t1.a()));
    }

    public static final androidx.compose.ui.q f(androidx.compose.ui.q qVar, Function1 function1) {
        return qVar.then(new w1(function1, new androidx.compose.animation.core.d1(2, function1)));
    }

    public static final androidx.compose.ui.q g(androidx.compose.ui.q qVar, float f2, float f3) {
        return qVar.then(new u1(f2, f3, true, new androidx.activity.n0(24)));
    }

    public static androidx.compose.ui.q h(float f2, float f3, int i2, androidx.compose.ui.q qVar) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        return g(qVar, f2, f3);
    }

    public static final androidx.compose.ui.q i(androidx.compose.ui.q qVar, IntrinsicSize intrinsicSize) {
        return qVar.then(new p1(intrinsicSize, androidx.compose.ui.platform.t1.a()));
    }
}
