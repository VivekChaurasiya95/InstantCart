package in.swiggy.android.widget.menu.horizontal.carousel.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f75680a;
    public final /* synthetic */ Function1 b;

    public f(ArrayList arrayList, Function1 function1) {
        this.f75680a = arrayList;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        m mVar = (m) obj3;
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
            in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.b bVar = (in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.b) this.f75680a.get(iIntValue);
            i0Var.j0(-154850759);
            Function1 function1 = this.b;
            boolean zG = i0Var.g(function1) | i0Var.g(bVar);
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = new d(function1, bVar);
                i0Var.t0(objU);
            }
            g.b(bVar, (Function0) objU, i0Var, 0);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
