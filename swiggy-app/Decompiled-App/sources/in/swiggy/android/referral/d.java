package in.swiggy.android.referral;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public interface d {
    static void l1(a0 a0Var, List list, int i2, EmptyList emptyList) {
        emptyList.getClass();
        a0Var.b.b(list, 0, 0, i2, emptyList, false);
    }

    static /* synthetic */ void p2(d dVar, in.swiggy.android.tejas.feature.referral.model.b bVar, List list, x xVar, x xVar2, boolean z, in.swiggy.android.composer.common.generictextfield.a aVar, int i2) {
        Function0 lVar = xVar;
        if ((i2 & 4) != 0) {
            lVar = new in.swiggy.android.pnrscan_kit.l(5);
        }
        Function0 function0 = lVar;
        Function0 lVar2 = xVar2;
        if ((i2 & 8) != 0) {
            lVar2 = new in.swiggy.android.pnrscan_kit.l(6);
        }
        Function0 function1 = lVar2;
        int i3 = 0;
        boolean z2 = (i2 & 16) != 0 ? false : z;
        Function1 cVar = aVar;
        if ((i2 & 32) != 0) {
            cVar = new c(i3);
        }
        dVar.h0(bVar, list, function0, function1, z2, cVar);
    }

    void h0(in.swiggy.android.tejas.feature.referral.model.b bVar, List list, Function0 function0, Function0 function1, boolean z, Function1 function2);
}
