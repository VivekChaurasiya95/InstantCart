package in.swiggy.android.widget.stacked.widget.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import in.swiggy.android.widget.compose.kit.d0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f78542a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f78543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f78544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f78545e;

    public r(List list, String str, Function1 function1, Function1 function2, boolean z) {
        this.f78542a = list;
        this.b = str;
        this.f78543c = function1;
        this.f78544d = function2;
        this.f78545e = z;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i2 = (((i0) mVar).g(dVar) ? 4 : 2) | iIntValue2;
        } else {
            i2 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
        }
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            in.swiggy.android.widget.stacked.widget.compose.kit.g gVar = (in.swiggy.android.widget.stacked.widget.compose.kit.g) this.f78542a.get(iIntValue);
            i0Var.j0(283255153);
            boolean zE = Intrinsics.e(gVar.f78464a, this.b);
            String str = gVar.f78464a;
            Function1 function1 = this.f78543c;
            boolean zG = i0Var.g(function1) | i0Var.g(gVar);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new q(function1, gVar, 0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarC = d0.c(androidx.compose.ui.n.b, str, null, (Function0) objU, 6);
            Function1 function2 = this.f78544d;
            boolean zG2 = i0Var.g(function2) | i0Var.g(gVar);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new q(function2, gVar, 1);
                i0Var.t0(objU2);
            }
            v.e(gVar, zE, (Function0) objU2, qVarC, this.f78545e, i0Var, 0);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
