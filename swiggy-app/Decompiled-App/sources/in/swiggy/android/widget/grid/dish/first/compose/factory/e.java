package in.swiggy.android.widget.grid.dish.first.compose.factory;

import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71945a;
    public final /* synthetic */ h b;

    public /* synthetic */ e(h hVar, int i2) {
        this.f71945a = i2;
        this.b = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f71945a;
        Object[] objArr = 0;
        h hVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.y(hVar, hVar.f71951a, hVar.f71953d);
                break;
            case 1:
                if (hVar.t || hVar.u) {
                    new Handler(Looper.getMainLooper()).postDelayed(new g(hVar, objArr == true ? 1 : 0), 500L);
                }
                break;
            case 2:
                q0 q0Var = hVar.r;
                hVar.u = ((Number) q0Var.getValue()).intValue() > 0;
                hVar.t = true;
                int iIntValue = ((Number) q0Var.getValue()).intValue();
                a aVar = hVar.f71956g;
                if (iIntValue == 0) {
                    aVar.d();
                } else {
                    aVar.h();
                }
                break;
            case 3:
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.y(hVar, hVar.f71951a, hVar.f71953d);
                break;
            default:
                hVar.t = true;
                break;
        }
        return Unit.f87273a;
    }
}
