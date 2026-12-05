package in.swiggy.android.discovery.pageviewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$onMakeAPICompletion$$inlined$ioScope$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeDiscoveryFragmentViewModel$onMakeAPICompletion$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42166a;
    public final /* synthetic */ c0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$onMakeAPICompletion$$inlined$ioScope$1(c0 c0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeDiscoveryFragmentViewModel$onMakeAPICompletion$$inlined$ioScope$1 homeDiscoveryFragmentViewModel$onMakeAPICompletion$$inlined$ioScope$1 = new HomeDiscoveryFragmentViewModel$onMakeAPICompletion$$inlined$ioScope$1(this.b, dVar);
        homeDiscoveryFragmentViewModel$onMakeAPICompletion$$inlined$ioScope$1.f42166a = obj;
        return homeDiscoveryFragmentViewModel$onMakeAPICompletion$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$onMakeAPICompletion$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.tejas.feature.discovery.homev2.d dVar = this.b.X;
        if (dVar != null) {
            dVar.c(false);
            return Unit.f87273a;
        }
        Intrinsics.l("homeDiscoveryStoreManager");
        throw null;
    }
}
