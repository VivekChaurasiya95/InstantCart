package in.swiggy.address.v5.ui.map;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29167a;
    public final /* synthetic */ f0 b;

    public /* synthetic */ g(f0 f0Var, int i2) {
        this.f29167a = i2;
        this.b = f0Var;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f29167a;
        f0 f0Var = this.b;
        switch (i2) {
            case 0:
                Object objCollect = f0Var.collect(new androidx.navigation3.ui.j(hVar, 9), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            case 1:
                Object objCollect2 = f0Var.collect(new androidx.navigation3.ui.j(hVar, 11), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
            default:
                Object objCollect3 = f0Var.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 2), dVar);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : Unit.f87273a;
        }
    }
}
