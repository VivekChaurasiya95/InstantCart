package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.compose.RememberLifecycleOwnerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class oh implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35352a;
    public final /* synthetic */ ph b;

    public /* synthetic */ oh(ph phVar, int i2) {
        this.f35352a = i2;
        this.b = phVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35352a;
        ph phVar = this.b;
        int i3 = 1;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    LifecycleOwner lifecycleOwnerRememberLifecycleOwner = RememberLifecycleOwnerKt.rememberLifecycleOwner(Lifecycle.State.STARTED, null, i0Var, 6, 2);
                    androidx.compose.foundation.layout.k0 k0Var = androidx.compose.foundation.layout.n2.f3607c;
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.a(LocalLifecycleOwnerKt.getLocalLifecycleOwner().a(lifecycleOwnerRememberLifecycleOwner), androidx.compose.runtime.internal.g.d(94006758, new oh(phVar, i3), i0Var), i0Var, 56);
                    phVar.f35400a.a(i0Var, 0);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    for (androidx.navigation3.runtime.g gVar : phVar.b) {
                        i0Var2.g0(452367869, gVar.b);
                        gVar.a(i0Var2, 0);
                        i0Var2.s(false);
                    }
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
