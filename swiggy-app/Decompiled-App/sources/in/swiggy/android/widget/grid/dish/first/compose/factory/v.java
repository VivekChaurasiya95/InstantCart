package in.swiggy.android.widget.grid.dish.first.compose.factory;

import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class v implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72040a;
    public final /* synthetic */ w b;

    public /* synthetic */ v(w wVar, int i2) {
        this.f72040a = i2;
        this.b = wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f72040a;
        w wVar = this.b;
        switch (i2) {
            case 0:
                if (wVar.t || wVar.u) {
                    new Handler(Looper.getMainLooper()).postDelayed(new g(wVar, 3), 500L);
                }
                break;
            case 1:
                wVar.t = true;
                break;
            case 2:
                q0 q0Var = wVar.p;
                wVar.u = ((Number) q0Var.getValue()).intValue() > 0;
                wVar.t = true;
                int iIntValue = ((Number) q0Var.getValue()).intValue();
                a aVar = wVar.f72047h;
                if (iIntValue == 0) {
                    aVar.d();
                } else {
                    aVar.h();
                }
                break;
            default:
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.y(wVar, wVar.f72041a, wVar.f72044e);
                break;
        }
        return Unit.f87273a;
    }
}
