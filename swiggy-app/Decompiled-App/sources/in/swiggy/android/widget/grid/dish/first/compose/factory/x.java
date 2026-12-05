package in.swiggy.android.widget.grid.dish.first.compose.factory;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class x implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72053a;
    public final /* synthetic */ a0 b;

    public /* synthetic */ x(a0 a0Var, int i2) {
        this.f72053a = i2;
        this.b = a0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f72053a;
        a0 a0Var = this.b;
        switch (i2) {
            case 0:
                n nVar = a0Var.s;
                nVar.getClass();
                nVar.b = GridDishFirstCartTransitionTracker$PendingTransition.REMOVED;
                a0Var.f71916f.e();
                break;
            case 1:
                q0 q0Var = a0Var.t;
                in.swiggy.android.widget.grid.dish.first.compose.kit.x xVarG = a0Var.g();
                q0Var.getClass();
                q0Var.l(null, xVarG);
                break;
            default:
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.z(a0Var, a0Var.f71912a, a0Var.f71914d, a0Var.f71922l, a0Var.f71923m);
                break;
        }
        return Unit.f87273a;
    }
}
