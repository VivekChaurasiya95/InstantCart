package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.animation.core.q1;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import com.google.mlkit.common.MlKitException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37074a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f37075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f37076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f37077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q1 f37078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f37079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f37080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function0 f37081i;

    public /* synthetic */ l0(androidx.compose.ui.q qVar, y2 y2Var, h1 h1Var, h1 h1Var2, q1 q1Var, r0 r0Var, Function1 function1, Function0 function0, int i2) {
        this.f37074a = i2;
        this.b = qVar;
        this.f37075c = y2Var;
        this.f37076d = h1Var;
        this.f37077e = h1Var2;
        this.f37078f = q1Var;
        this.f37079g = r0Var;
        this.f37080h = function1;
        this.f37081i = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37074a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(1688807051, new l0(this.b, this.f37075c, this.f37076d, this.f37077e, this.f37078f, this.f37079g, this.f37080h, this.f37081i, 1), i0Var), i0Var, 48, 1);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                    androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(this.b.then(k0Var));
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarB);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(k0Var, "next_query_prediction_tint");
                    y2 y2Var = this.f37075c;
                    boolean zG = i0Var2.g(y2Var);
                    Object objU = i0Var2.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zG || objU == w0Var) {
                        objU = new defpackage.r(y2Var, 5);
                        i0Var2.t0(objU);
                    }
                    androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(androidx.compose.ui.graphics.i0.h(qVarJ, (Function1) objU), in.swiggy.android.dls.compose.theme.a.l0, androidx.compose.ui.graphics.i0.b);
                    Object objU2 = i0Var2.U();
                    if (objU2 == w0Var) {
                        objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
                    }
                    androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
                    h1 h1Var = this.f37076d;
                    boolean zG2 = i0Var2.g(h1Var);
                    h1 h1Var2 = this.f37077e;
                    boolean zG3 = zG2 | i0Var2.g(h1Var2);
                    Object objU3 = i0Var2.U();
                    if (zG3 || objU3 == w0Var) {
                        objU3 = new w(h1Var, h1Var2, 3);
                        i0Var2.t0(objU3);
                    }
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.i(qVarD2, lVar, null, false, null, null, (Function0) objU3, 28), i0Var2, 0);
                    Object objU4 = i0Var2.U();
                    if (objU4 == w0Var) {
                        objU4 = new x(6);
                        i0Var2.t0(objU4);
                    }
                    Function1 function1 = (Function1) objU4;
                    androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.n.b, "next_query_prediction_view_layout");
                    w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, p0.f37108a, 2);
                    Object objU5 = i0Var2.U();
                    if (objU5 == w0Var) {
                        objU5 = new x(3);
                        i0Var2.t0(objU5);
                    }
                    androidx.compose.animation.f0 f0VarP = androidx.compose.animation.c0.p(w1VarI, (Function1) objU5);
                    w1 w1VarI2 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, p0.b, 2);
                    Object objU6 = i0Var2.U();
                    if (objU6 == w0Var) {
                        objU6 = new x(4);
                        i0Var2.t0(objU6);
                    }
                    androidx.compose.animation.o.c(this.f37078f, function1, qVarJ2, f0VarP, androidx.compose.animation.c0.s(w1VarI2, (Function1) objU6), androidx.compose.runtime.internal.g.d(-1146078552, new in.swiggy.android.accounts.components.ui.screen.i(this.f37079g, this.f37080h, this.f37081i), i0Var2), i0Var2, 224304);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
