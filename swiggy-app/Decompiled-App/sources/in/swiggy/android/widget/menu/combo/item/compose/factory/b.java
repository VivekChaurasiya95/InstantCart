package in.swiggy.android.widget.menu.combo.item.compose.factory;

import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.menu.combo.item.compose.kit.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74937a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f74937a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f74937a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                q0 q0Var = dVar.q;
                l lVarG = dVar.g();
                q0Var.getClass();
                q0Var.l(null, lVarG);
                break;
            default:
                Restaurant restaurant = dVar.n;
                if (restaurant != null) {
                    dVar.p = h0.z(restaurant, dVar.f74955m, dVar.f74947e, dVar.f74950h, dVar.f74949g);
                }
                q0 q0Var2 = dVar.q;
                l lVarG2 = dVar.g();
                q0Var2.getClass();
                q0Var2.l(null, lVarG2);
                break;
        }
        return Unit.f87273a;
    }
}
