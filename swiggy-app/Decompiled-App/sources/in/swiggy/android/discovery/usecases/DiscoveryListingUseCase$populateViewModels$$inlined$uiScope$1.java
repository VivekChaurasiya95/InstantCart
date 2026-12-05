package in.swiggy.android.discovery.usecases;

import androidx.lifecycle.MediatorLiveData;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.mndutils.navigation.v2;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$populateViewModels$$inlined$uiScope$1", f = "DiscoveryListingUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DiscoveryListingUseCase$populateViewModels$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42693a;
    public final /* synthetic */ o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ApiSource f42694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.l f42695d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$populateViewModels$$inlined$uiScope$1(kotlin.coroutines.d dVar, o0 o0Var, ApiSource apiSource, in.swiggy.android.tejas.feature.listing.l lVar) {
        super(2, dVar);
        this.b = o0Var;
        this.f42694c = apiSource;
        this.f42695d = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryListingUseCase$populateViewModels$$inlined$uiScope$1 discoveryListingUseCase$populateViewModels$$inlined$uiScope$1 = new DiscoveryListingUseCase$populateViewModels$$inlined$uiScope$1(dVar, this.b, this.f42694c, this.f42695d);
        discoveryListingUseCase$populateViewModels$$inlined$uiScope$1.f42693a = obj;
        return discoveryListingUseCase$populateViewModels$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$populateViewModels$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        AtomicBoolean atomicBoolean = o0.T4;
        o0 o0Var = this.b;
        o0Var.Y4(this.f42694c);
        MediatorLiveData mediatorLiveData = o0Var.A;
        in.swiggy.android.tejas.feature.listing.l lVar = this.f42695d;
        mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new v2(lVar.h())));
        if (o0Var.f42908d.b()) {
            in.swiggy.android.discovery.viewmodels.o oVar = (in.swiggy.android.discovery.viewmodels.o) o0Var.Q2.getF87262a();
            String strH = lVar.h();
            if (strH == null) {
                oVar.getClass();
            } else {
                oVar.f43283h = strH;
            }
        }
        if (!o0Var.h3) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.l0(false)));
            o0Var.A3.f(false);
        }
        return Unit.f87273a;
    }
}
