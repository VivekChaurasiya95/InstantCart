package in.swiggy.android.composer.feature.referral.ui.toing;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import in.swiggy.android.composer.feature.referral.data.n0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38743a = 2;
    public final /* synthetic */ n0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f38744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f38745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f38746e;

    public /* synthetic */ y(float f2, n0 n0Var, Function0 function0, Function0 function1) {
        this.f38744c = f2;
        this.b = n0Var;
        this.f38745d = function0;
        this.f38746e = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38743a;
        n0 n0Var = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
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
                    androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                    long j2 = n0Var.f38255c;
                    i0Var.j0(1043118094);
                    d0 d0Var = (d0) i0Var.k(e0.f44707a);
                    i0Var.s(false);
                    d0Var.getClass();
                    kotlin.jvm.internal.u.b(qVarE, null, j2, 0L, null, 16.0f, androidx.compose.runtime.internal.g.d(-1777710708, new y(this.f38744c, n0Var, this.f38745d, this.f38746e), i0Var), i0Var, 1572870, 26);
                    androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), 1.0f);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    n1.a(i0Var, androidx.compose.foundation.p.d(qVarG, wVar.K(), androidx.compose.ui.graphics.i0.b));
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                a.d(this.b, this.f38744c, this.f38745d, this.f38746e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    String str = n0Var.f38254a;
                    Object objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.composer.feature.referral.ui.pop.a(3);
                        i0Var2.t0(objU);
                    }
                    b.f(null, this.f38744c, 24.0f, str, this.f38745d, this.f38746e, (Function0) objU, null, i0Var2, 100663296);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ y(n0 n0Var, float f2, Function0 function0, Function0 function1) {
        this.b = n0Var;
        this.f38744c = f2;
        this.f38745d = function0;
        this.f38746e = function1;
    }

    public /* synthetic */ y(n0 n0Var, float f2, Function0 function0, Function0 function1, int i2) {
        this.b = n0Var;
        this.f38744c = f2;
        this.f38745d = function0;
        this.f38746e = function1;
    }
}
