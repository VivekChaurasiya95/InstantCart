package in.swiggy.android.widget.grid.dish.first.compose.factory;

import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72000a;
    public final /* synthetic */ p b;

    public /* synthetic */ o(p pVar, int i2) {
        this.f72000a = i2;
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f72000a;
        int i3 = 1;
        p pVar = this.b;
        switch (i2) {
            case 0:
                pVar.f72010k = true;
                break;
            case 1:
                if (pVar.f72010k || pVar.f72011l) {
                    new Handler(Looper.getMainLooper()).postDelayed(new g(pVar, i3), 500L);
                }
                break;
            case 2:
                q0 q0Var = pVar.f72008i;
                pVar.f72011l = ((Number) q0Var.getValue()).intValue() > 0;
                pVar.f72010k = true;
                int iIntValue = ((Number) q0Var.getValue()).intValue();
                a aVar = pVar.f72004e;
                if (iIntValue == 0) {
                    aVar.d();
                } else {
                    aVar.h();
                }
                break;
            default:
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.y(pVar, pVar.f72001a, pVar.b);
                break;
        }
        return Unit.f87273a;
    }
}
