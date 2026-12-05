package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class oe implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f35349a;
    public final /* synthetic */ Function1 b;

    public oe(List list, Function1 function1) {
        this.f35349a = list;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i2 = (((androidx.compose.runtime.i0) mVar).g(dVar) ? 4 : 2) | iIntValue2;
        } else {
            i2 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i2 |= ((androidx.compose.runtime.i0) mVar).e(iIntValue) ? 32 : 16;
        }
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            we weVar = (we) this.f35349a.get(iIntValue);
            i0Var.j0(-1450709868);
            boolean z = weVar instanceof re;
            Function1 function1 = this.b;
            if (z) {
                i0Var.j0(-462437965);
                s0.o((re) weVar, function1, i0Var, 0);
                i0Var.s(false);
            } else if (weVar instanceof se) {
                i0Var.j0(-462432685);
                s0.p((se) weVar, function1, i0Var, 0);
                i0Var.s(false);
            } else if (weVar instanceof te) {
                i0Var.j0(-462427405);
                s0.q((te) weVar, function1, i0Var, 0);
                i0Var.s(false);
            } else if (weVar instanceof ue) {
                i0Var.j0(-462422125);
                s0.r((ue) weVar, function1, i0Var, 0);
                i0Var.s(false);
            } else {
                if (!(weVar instanceof ve)) {
                    throw defpackage.w.y(-462439089, i0Var, false);
                }
                i0Var.j0(-462416845);
                s0.s((ve) weVar, function1, i0Var, 0);
                i0Var.s(false);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
