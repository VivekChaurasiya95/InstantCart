package in.swiggy.android.compose.screen.host;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class c4 implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34715a = 1;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.k0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f34716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f34718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f34719f;

    public c4(ArrayList arrayList, in.swiggy.android.widget.compose.kit.y yVar, in.swiggy.android.widget.rdg.compose.kit.j jVar, Function0 function0, in.swiggy.android.widget.compose.kit.k0 k0Var) {
        this.f34716c = arrayList;
        this.f34717d = yVar;
        this.f34718e = jVar;
        this.f34719f = function0;
        this.b = k0Var;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        int i3;
        int i4 = this.f34715a;
        Object obj5 = this.f34719f;
        Object obj6 = this.f34718e;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        androidx.compose.runtime.g1 g1Var = null;
        androidx.compose.ui.q qVarH = androidx.compose.ui.n.b;
        List list = this.f34716c;
        Object obj7 = this.f34717d;
        switch (i4) {
            case 0:
                androidx.compose.foundation.lazy.grid.j jVar = (androidx.compose.foundation.lazy.grid.j) obj;
                int iIntValue = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i2 = iIntValue2 | (((androidx.compose.runtime.i0) mVar).g(jVar) ? 4 : 2);
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= ((androidx.compose.runtime.i0) mVar).e(iIntValue) ? 32 : 16;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
                    in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) ((kotlinx.collections.immutable.b) list).get(iIntValue);
                    i0Var.j0(1325408410);
                    Map map = (Map) obj6;
                    String str = (String) ((Map) obj7).get(Integer.valueOf(iIntValue));
                    if (str != null) {
                        Object objP = map.get(str);
                        if (objP == null) {
                            objP = androidx.compose.runtime.j.p(0);
                            map.put(str, objP);
                        }
                        g1Var = (androidx.compose.runtime.g1) objP;
                    }
                    in.swiggy.android.widget.compose.factory.a aVar = (in.swiggy.android.widget.compose.factory.a) obj5;
                    if (g1Var != null) {
                        i0Var.j0(1325741876);
                        boolean zG = i0Var.g(g1Var);
                        Object objU = i0Var.U();
                        if (zG || objU == w0Var) {
                            objU = new a4(g1Var, 0);
                            i0Var.t0(objU);
                        }
                        qVarH = androidx.compose.ui.layout.f0.h(qVarH, (Function1) objU);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1325933363);
                        i0Var.s(false);
                    }
                    g4.b(h0Var, aVar, this.b, true, qVarH, i0Var, 3136);
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                in.swiggy.android.widget.compose.kit.y yVar = (in.swiggy.android.widget.compose.kit.y) obj7;
                if ((iIntValue4 & 6) == 0) {
                    i3 = iIntValue4 | (((androidx.compose.runtime.i0) mVar2).g(dVar) ? 4 : 2);
                } else {
                    i3 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i3 |= ((androidx.compose.runtime.i0) mVar2).e(iIntValue3) ? 32 : 16;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
                    in.swiggy.android.widget.rdg.compose.kit.h hVar = (in.swiggy.android.widget.rdg.compose.kit.h) list.get(iIntValue3);
                    i0Var2.j0(17928367);
                    String strK = hVar.k();
                    in.swiggy.android.widget.compose.kit.v vVar = new in.swiggy.android.widget.compose.kit.v(0.3f, null, 5);
                    boolean zG2 = i0Var2.g(yVar) | i0Var2.g(hVar);
                    Object objU2 = i0Var2.U();
                    if (zG2 || objU2 == w0Var) {
                        objU2 = new in.swiggy.address.requestAddress.ui.g(8, yVar, hVar);
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.d0.c(qVarH, strK, vVar, (Function0) objU2, 4);
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarC);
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
                    in.swiggy.android.widget.rdg.compose.kit.j jVar2 = (in.swiggy.android.widget.rdg.compose.kit.j) obj6;
                    in.swiggy.android.widget.rdg.compose.f.c(hVar, jVar2.f76661h, jVar2.f76662i, (Function0) obj5, this.b, (in.swiggy.android.widget.compose.kit.y) obj7, i0Var2, 0);
                    i0Var2.s(true);
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public c4(kotlinx.collections.immutable.b bVar, Map map, in.swiggy.android.widget.compose.factory.a aVar, in.swiggy.android.widget.compose.kit.k0 k0Var, Map map2) {
        this.f34716c = bVar;
        this.f34717d = map;
        this.f34719f = aVar;
        this.b = k0Var;
        this.f34718e = map2;
    }
}
