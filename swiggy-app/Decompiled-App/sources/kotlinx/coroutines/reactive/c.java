package kotlinx.coroutines.reactive;

import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.food.pageviewmodels.y;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.m;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88195a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f88195a = i2;
        this.b = obj;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f88195a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                e eVar = (e) obj2;
                eVar.f88200e.onNext(obj);
                if (e.f88197f.decrementAndGet(eVar) > 0) {
                    n.n(eVar.f87707c);
                    return Unit.f87273a;
                }
                m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(dVar));
                mVar.t();
                e.f88198g.set(eVar, mVar);
                Object objS = mVar.s();
                return objS == CoroutineSingletons.COROUTINE_SUSPENDED ? objS : Unit.f87273a;
            default:
                FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) obj2;
                if (((in.swiggy.android.apputils.network.d) obj) instanceof in.swiggy.android.apputils.network.a) {
                    y yVar = (y) foodDiscoveryFragment.u1();
                    in.swiggy.android.searchresults.f fVar = foodDiscoveryFragment.y1;
                    if (fVar == null) {
                        Intrinsics.l("networkStatusListener");
                        throw null;
                    }
                    yVar.N5(fVar);
                }
                return Unit.f87273a;
        }
    }
}
