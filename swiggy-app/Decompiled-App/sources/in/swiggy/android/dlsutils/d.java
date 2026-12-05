package in.swiggy.android.dlsutils;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45337a;
    public final /* synthetic */ c0 b;

    public /* synthetic */ d(c0 c0Var, int i2) {
        this.f45337a = i2;
        this.b = c0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f45337a;
        c0 c0Var = this.b;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.g((in.swiggy.android.dlsutils.state.a) t.d(c0Var, i0Var, 0).getValue(), i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o.k((in.swiggy.android.dlsutils.state.a) t.d(c0Var, i0Var2, 0).getValue(), i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                i0 i0Var3 = (i0) mVar;
                if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o.k((in.swiggy.android.dlsutils.state.a) t.d(c0Var, i0Var3, 0).getValue(), i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
