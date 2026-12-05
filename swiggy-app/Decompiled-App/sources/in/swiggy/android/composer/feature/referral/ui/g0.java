package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import in.swiggy.android.composer.feature.referral.data.e1;
import in.swiggy.android.composer.feature.referral.data.z0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38412a = 0;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z0 f38413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f38414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f38415e;

    public /* synthetic */ g0(h1 h1Var, z0 z0Var, Function1 function1, Function2 function2) {
        this.f38413c = z0Var;
        this.f38414d = function2;
        this.f38415e = function1;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f38412a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e1 e1Var = this.f38413c.b;
                    if (e1Var == null) {
                        i0Var.j0(-281309086);
                    } else {
                        i0Var.j0(-281309085);
                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                        int iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var.m();
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                        n1.a(i0Var, n2.g(nVar, 68.0f));
                        Object objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = androidx.compose.runtime.t.h(new n(3, e1Var, this.b));
                            i0Var.t0(objU);
                        }
                        e.u(e1Var, this.f38414d, this.f38415e, "search-referral-landing", true, (List) ((y2) objU).getValue(), i0Var, 27648, 0);
                        i0Var.s(true);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                e.F(this.b, this.f38413c, this.f38414d, this.f38415e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g0(h1 h1Var, z0 z0Var, Function2 function2, Function1 function1, int i2) {
        this.b = h1Var;
        this.f38413c = z0Var;
        this.f38414d = function2;
        this.f38415e = function1;
    }
}
