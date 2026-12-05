package in.swiggy.android.discovery.usecases;

import in.swiggy.android.mndutils.navigation.l3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryLandingUseCase$showSnackBar$lambda$1$$inlined$uiScope$1", f = "DiscoveryLandingUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DiscoveryLandingUseCase$showSnackBar$lambda$1$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42642a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.snackbar.datamodels.g f42643c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryLandingUseCase$showSnackBar$lambda$1$$inlined$uiScope$1(kotlin.coroutines.d dVar, y yVar, in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        super(2, dVar);
        this.b = yVar;
        this.f42643c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryLandingUseCase$showSnackBar$lambda$1$$inlined$uiScope$1 discoveryLandingUseCase$showSnackBar$lambda$1$$inlined$uiScope$1 = new DiscoveryLandingUseCase$showSnackBar$lambda$1$$inlined$uiScope$1(dVar, this.b, this.f42643c);
        discoveryLandingUseCase$showSnackBar$lambda$1$$inlined$uiScope$1.f42642a = obj;
        return discoveryLandingUseCase$showSnackBar$lambda$1$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryLandingUseCase$showSnackBar$lambda$1$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        this.b.f43013e.setValue(new in.swiggy.android.commons.utils.l(new l3(this.f42643c)));
        return Unit.f87273a;
    }
}
