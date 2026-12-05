package in.swiggy.android.instamart.discovery.landing.compose.screen;

import androidx.activity.result.ActivityResult;
import androidx.lifecycle.ViewModelKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c2 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53645a;
    public final /* synthetic */ g2 b;

    public /* synthetic */ c2(g2 g2Var, int i2) {
        this.f53645a = i2;
        this.b = g2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f53645a;
        g2 g2Var = this.b;
        switch (i2) {
            case 0:
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(g2Var), null, null, new InstamartDiscoveryLandingViewModel$observeAuthChanges$1$1(g2Var, null), 3);
                break;
            default:
                ActivityResult activityResult = (ActivityResult) obj;
                activityResult.getClass();
                int i3 = activityResult.f189a;
                in.swiggy.koordinates.core.e eVar = g2Var.J;
                if (eVar != null) {
                    g2Var.J = null;
                    if (i3 == -1 && !Intrinsics.e(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) g2Var.r).f85010f.getValue()).f84864a, eVar)) {
                        in.swiggy.android.imCart.utils.b bVar = g2Var.t;
                        bVar.b.a();
                        bVar.f52481c.f54063a = null;
                        g2Var.K = false;
                        g2Var.e4();
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
