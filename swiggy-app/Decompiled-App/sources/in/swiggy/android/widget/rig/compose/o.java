package in.swiggy.android.widget.rig.compose;

import in.swiggy.android.widget.rig.compose.kit.l1;
import in.swiggy.android.widget.rig.compose.kit.v1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77877a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.k0 f77878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f77879d;

    public /* synthetic */ o(List list, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, int i2) {
        this.f77877a = i2;
        this.b = list;
        this.f77878c = k0Var;
        this.f77879d = function0;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.f77877a;
        Function0 function0 = this.f77879d;
        in.swiggy.android.widget.compose.kit.k0 k0Var = this.f77878c;
        List list = this.b;
        switch (i6) {
            case 0:
                androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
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
                    in.swiggy.android.widget.rig.compose.kit.g gVar = (in.swiggy.android.widget.rig.compose.kit.g) list.get(iIntValue);
                    i0Var.j0(-778252828);
                    q.c(gVar, k0Var, function0, i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                androidx.compose.foundation.lazy.d dVar2 = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i3 = iIntValue4 | (((androidx.compose.runtime.i0) mVar2).g(dVar2) ? 4 : 2);
                } else {
                    i3 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i3 |= ((androidx.compose.runtime.i0) mVar2).e(iIntValue3) ? 32 : 16;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
                    l1 l1Var = (l1) list.get(iIntValue3);
                    i0Var2.j0(732571797);
                    c0.f(l1Var, k0Var, function0, i0Var2, 0);
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                androidx.compose.foundation.lazy.d dVar3 = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i4 = iIntValue6 | (((androidx.compose.runtime.i0) mVar3).g(dVar3) ? 4 : 2);
                } else {
                    i4 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i4 |= ((androidx.compose.runtime.i0) mVar3).e(iIntValue5) ? 32 : 16;
                }
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(i4 & 1, (i4 & 147) != 146)) {
                    l1 l1Var2 = (l1) list.get(iIntValue5);
                    i0Var3.j0(-466639583);
                    y0.h(l1Var2, k0Var, function0, i0Var3, 0);
                    i0Var3.s(false);
                } else {
                    i0Var3.c0();
                }
                break;
            default:
                androidx.compose.foundation.lazy.d dVar4 = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                if ((iIntValue8 & 6) == 0) {
                    i5 = iIntValue8 | (((androidx.compose.runtime.i0) mVar4).g(dVar4) ? 4 : 2);
                } else {
                    i5 = iIntValue8;
                }
                if ((iIntValue8 & 48) == 0) {
                    i5 |= ((androidx.compose.runtime.i0) mVar4).e(iIntValue7) ? 32 : 16;
                }
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(i5 & 1, (i5 & 147) != 146)) {
                    v1 v1Var = (v1) list.get(iIntValue7);
                    i0Var4.j0(1320563636);
                    i1.e(v1Var, k0Var, function0, i0Var4, 0);
                    i0Var4.s(false);
                } else {
                    i0Var4.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
