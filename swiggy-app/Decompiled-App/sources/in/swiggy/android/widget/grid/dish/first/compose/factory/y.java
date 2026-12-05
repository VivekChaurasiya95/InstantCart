package in.swiggy.android.widget.grid.dish.first.compose.factory;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class y implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72054a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.o f72055c;

    public /* synthetic */ y(a0 a0Var, boolean z) {
        this.f72055c = a0Var;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f72054a;
        in.swiggy.android.widget.compose.kit.o oVar = this.f72055c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                a0 a0Var = (a0) oVar;
                n nVar = a0Var.s;
                nVar.getClass();
                nVar.b = GridDishFirstCartTransitionTracker$PendingTransition.ADDED;
                a aVar = a0Var.f71916f;
                if (z) {
                    aVar.h();
                } else {
                    aVar.d();
                }
                break;
            default:
                a aVar2 = ((d0) oVar).f71936e;
                if (z) {
                    aVar2.h();
                } else {
                    aVar2.d();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ y(boolean z, d0 d0Var) {
        this.b = z;
        this.f72055c = d0Var;
    }
}
