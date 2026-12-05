package in.swiggy.android.widget.grid.dish.first.compose.factory;

import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72013a;
    public final /* synthetic */ r b;

    public /* synthetic */ q(r rVar, int i2) {
        this.f72013a = i2;
        this.b = rVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f72013a;
        r rVar = this.b;
        switch (i2) {
            case 0:
                rVar.f72025m = true;
                break;
            case 1:
                if (rVar.f72025m || rVar.n) {
                    new Handler(Looper.getMainLooper()).postDelayed(new g(rVar, 2), 500L);
                }
                break;
            case 2:
                q0 q0Var = rVar.f72023k;
                rVar.n = ((Number) q0Var.getValue()).intValue() > 0;
                rVar.f72025m = true;
                int iIntValue = ((Number) q0Var.getValue()).intValue();
                a aVar = rVar.b;
                if (iIntValue == 0) {
                    aVar.d();
                } else {
                    aVar.h();
                }
                break;
            default:
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.y(rVar, rVar.f72014a, rVar.f72015c);
                break;
        }
        return Unit.f87273a;
    }
}
