package in.swiggy.android.widget.grid.dish.first.compose.factory;

import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71979a;
    public final /* synthetic */ j0 b;

    public /* synthetic */ i0(j0 j0Var, int i2) {
        this.f71979a = i2;
        this.b = j0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f71979a;
        j0 j0Var = this.b;
        switch (i2) {
            case 0:
                j0Var.u = true;
                break;
            case 1:
                if (j0Var.u || j0Var.v) {
                    new Handler(Looper.getMainLooper()).postDelayed(new g(j0Var, 4), 500L);
                }
                break;
            case 2:
                q0 q0Var = j0Var.t;
                j0Var.v = ((Number) q0Var.getValue()).intValue() > 0;
                j0Var.u = true;
                int iIntValue = ((Number) q0Var.getValue()).intValue();
                a aVar = j0Var.f71991i;
                if (iIntValue == 0) {
                    aVar.d();
                } else {
                    aVar.h();
                }
                break;
            case 3:
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.y(j0Var, j0Var.f71984a, j0Var.f71986d);
                break;
            default:
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.y(j0Var, j0Var.f71984a, j0Var.f71986d);
                break;
        }
        return Unit.f87273a;
    }
}
