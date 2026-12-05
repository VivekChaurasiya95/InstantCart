package in.swiggy.android.widget.restaurant.card.compose.factory;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76845a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f76845a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f76845a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                e eVar = cVar.f76849d;
                d dVar = eVar.f76869k;
                eVar.f76869k = null;
                if (dVar != null) {
                    ((HiddenRestaurantCardComposeViewModel$shareFeedback$1) dVar.b).invoke();
                }
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    q0 q0Var = cVar.f76857l;
                    in.swiggy.android.widget.restaurant.card.compose.m mVarN = in.swiggy.android.widget.restaurant.card.compose.m.n(cVar.i(), false);
                    q0Var.getClass();
                    q0Var.l(null, mVarN);
                }
                break;
        }
        return Unit.f87273a;
    }
}
