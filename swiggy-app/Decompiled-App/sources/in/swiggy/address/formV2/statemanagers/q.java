package in.swiggy.address.formV2.statemanagers;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final class q implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28070a;
    public final /* synthetic */ q0 b;

    public /* synthetic */ q(q0 q0Var, int i2) {
        this.f28070a = i2;
        this.b = q0Var;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        int i2 = this.f28070a;
        q0 q0Var = this.b;
        switch (i2) {
            case 0:
                Object objCollect = q0Var.collect(new androidx.navigation3.ui.j(hVar, 6), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            case 1:
                Object objCollect2 = q0Var.collect(new androidx.navigation3.ui.j(hVar, 7), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
            default:
                Object objCollect3 = q0Var.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 9), dVar);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : Unit.f87273a;
        }
    }
}
