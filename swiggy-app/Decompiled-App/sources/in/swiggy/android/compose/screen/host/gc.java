package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class gc implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34979a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34981d;

    public /* synthetic */ gc(List list, Object obj, Object obj2, int i2) {
        this.f34979a = i2;
        this.b = list;
        this.f34980c = obj;
        this.f34981d = obj2;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        int i3;
        int i4 = this.f34979a;
        List list = this.b;
        Object obj5 = this.f34980c;
        Object obj6 = this.f34981d;
        switch (i4) {
            case 0:
                androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                Function1 function1 = (Function1) obj6;
                if ((iIntValue2 & 6) == 0) {
                    i2 = iIntValue2 | (((androidx.compose.runtime.i0) mVar).g(dVar) ? 4 : 2);
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= ((androidx.compose.runtime.i0) mVar).e(iIntValue) ? 32 : 16;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
                    vb vbVar = (vb) list.get(iIntValue);
                    i0Var.j0(880645986);
                    boolean zEquals = vbVar.f35801a.equals(((wb) obj5).f35842d);
                    boolean zG = i0Var.g(function1) | i0Var.g(vbVar);
                    Object objU = i0Var.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new ec(function1, vbVar);
                        i0Var.t0(objU);
                    }
                    hc.d(vbVar, zEquals, (Function0) objU, i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                in.swiggy.android.widget.compose.factory.a aVar = (in.swiggy.android.widget.compose.factory.a) obj5;
                androidx.compose.foundation.lazy.grid.j jVar = (androidx.compose.foundation.lazy.grid.j) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i3 = (((androidx.compose.runtime.i0) mVar2).g(jVar) ? 4 : 2) | iIntValue4;
                } else {
                    i3 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i3 |= ((androidx.compose.runtime.i0) mVar2).e(iIntValue3) ? 32 : 16;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
                    in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) list.get(iIntValue3);
                    i0Var2.j0(-1047594966);
                    androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                    in.swiggy.android.widget.compose.kit.y yVarT = kc.t(h0Var, i0Var2);
                    in.swiggy.android.widget.compose.kit.c2 c2Var = (in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue();
                    in.swiggy.android.widget.menu.cross.sell.compose.kit.r rVar = c2Var instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.r ? (in.swiggy.android.widget.menu.cross.sell.compose.kit.r) c2Var : null;
                    androidx.compose.animation.core.w1 w1VarI = rVar == null ? androidx.compose.animation.core.c.i(150, 0, null, 6) : null;
                    androidx.compose.animation.core.w1 w1VarI2 = rVar == null ? androidx.compose.animation.core.c.i(150, 0, null, 6) : null;
                    jVar.getClass();
                    androidx.compose.ui.q qVarThen = androidx.compose.foundation.lazy.grid.j.a(androidx.compose.ui.n.b, w1VarI, null, w1VarI2).then(in.swiggy.android.widget.compose.kit.d0.a(h0Var, null, null, 7));
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarThen);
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
                    if (rVar != null) {
                        i0Var2.j0(1582073245);
                        androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(rVar.f75150h, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                        i0Var2.g0(328140357, rVar.f75145c);
                        kc.e(((Boolean) y2VarCollectAsStateWithLifecycle2.getValue()).booleanValue(), androidx.compose.runtime.internal.g.d(-338428723, new tf(aVar, rVar, (in.swiggy.android.widget.compose.kit.k0) obj6, yVarT), i0Var2), i0Var2, 48);
                        i0Var2.s(false);
                        i0Var2.s(false);
                    } else {
                        i0Var2.j0(1582713674);
                        aVar.a((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue(), (in.swiggy.android.widget.compose.kit.k0) obj6, yVarT, i0Var2, 4144);
                        i0Var2 = i0Var2;
                        i0Var2.s(false);
                    }
                    i0Var2.s(true);
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
