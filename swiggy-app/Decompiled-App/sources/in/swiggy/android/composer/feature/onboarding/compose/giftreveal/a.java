package in.swiggy.android.composer.feature.onboarding.compose.giftreveal;

import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.m;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38024a;
    public final /* synthetic */ in.swiggy.android.composer.feature.onboarding.data.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f38025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f38026d;

    public /* synthetic */ a(in.swiggy.android.composer.feature.onboarding.data.c cVar, Function2 function2, Function0 function0) {
        this.f38024a = 0;
        this.b = cVar;
        this.f38025c = function2;
        this.f38026d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38024a;
        Function0 function0 = this.f38026d;
        Function2 function2 = this.f38025c;
        in.swiggy.android.composer.feature.onboarding.data.c cVar = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k0 k0Var = n2.f3607c;
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    k kVarM = i0Var.m();
                    q qVarD = j.d(i0Var, k0Var);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    if (cVar == null) {
                        i0Var.j0(-1899194624);
                    } else {
                        i0Var.j0(-1899194623);
                        g.e(cVar, function2, function0, i0Var, 0);
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                num.getClass();
                g.b(cVar, function2, function0, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                num.getClass();
                g.e(cVar, function2, function0, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(in.swiggy.android.composer.feature.onboarding.data.c cVar, Function2 function2, Function0 function0, int i2, int i3) {
        this.f38024a = i3;
        this.b = cVar;
        this.f38025c = function2;
        this.f38026d = function0;
    }
}
