package in.swiggy.android.composer.feature.shoppingList.ui;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.ui.input.pointer.b0;
import androidx.compose.ui.q;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f38949a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f38950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f38951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f38952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f38953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.composer.feature.shoppingList.data.a f38954g;

    public k(List list, List list2, h1 h1Var, Function2 function2, Function1 function1, Function1 function3, in.swiggy.android.composer.feature.shoppingList.data.a aVar) {
        this.f38949a = list;
        this.b = list2;
        this.f38950c = h1Var;
        this.f38951d = function2;
        this.f38952e = function1;
        this.f38953f = function3;
        this.f38954g = aVar;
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
            Pair pair = (Pair) this.f38949a.get(iIntValue);
            i0Var.j0(-1823137080);
            String str = (String) pair.f87263a;
            boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
            q qVarA = androidx.compose.foundation.lazy.d.a(dVar, null, null, 7);
            boolean z = iIntValue == this.b.size() - 1;
            Object objU = i0Var.U();
            if (objU == l.f6605a) {
                objU = new b0(this.f38950c, 3);
                i0Var.t0(objU);
            }
            b.d(qVarA, iIntValue, z, str, zBooleanValue, this.f38950c, this.f38951d, this.f38952e, (Function1) objU, this.f38953f, this.f38954g, i0Var, (i2 & 112) | 100859904);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
