package in.swiggy.android.instamart.discovery.landing.compose.screen;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f53859a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f53860c;

    public q(ArrayList arrayList, int i2, Function1 function1) {
        this.f53859a = arrayList;
        this.b = i2;
        this.f53860c = function1;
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
        boolean z = true;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            e eVar = (e) this.f53859a.get(iIntValue);
            i0Var.j0(-615771878);
            boolean z2 = iIntValue == this.b;
            boolean z3 = iIntValue == 0;
            Function1 function1 = this.f53860c;
            boolean zG = i0Var.g(function1);
            if ((((i2 & 112) ^ 48) <= 32 || !i0Var.e(iIntValue)) && (i2 & 48) != 32) {
                z = false;
            }
            boolean z4 = zG | z;
            Object objU = i0Var.U();
            if (z4 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new p(iIntValue, function1);
                i0Var.t0(objU);
            }
            r.a(eVar, z2, z3, (Function0) objU, i0Var, 0);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
