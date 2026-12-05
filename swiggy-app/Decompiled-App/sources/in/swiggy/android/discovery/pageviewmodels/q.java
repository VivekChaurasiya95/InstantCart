package in.swiggy.android.discovery.pageviewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42275a;
    public final /* synthetic */ in.swiggy.android.mvvm.home.viewmodel.w b;

    public /* synthetic */ q(in.swiggy.android.mvvm.home.viewmodel.w wVar, int i2) {
        this.f42275a = i2;
        this.b = wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42275a;
        in.swiggy.android.mvvm.home.viewmodel.w wVar = this.b;
        switch (i2) {
            case 0:
                wVar.i5().h();
                break;
            case 1:
                wVar.d6();
                break;
            case 2:
                wVar.y3.f(!wVar.u3.b);
                wVar.x3.f(false);
                wVar.y5();
                r.b(wVar);
                break;
            default:
                in.swiggy.android.mvvm.viewmodels.a0 a0VarI5 = wVar.i5();
                a0VarI5.t.f(null);
                q0 q0Var = a0VarI5.v;
                in.swiggy.dls.componentkit.basecrouton.ui.a aVar = new in.swiggy.dls.componentkit.basecrouton.ui.a(a0VarI5.q);
                q0Var.getClass();
                q0Var.l(null, aVar);
                a0VarI5.q = false;
                break;
        }
        return Unit.f87273a;
    }
}
