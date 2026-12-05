package in.swiggy.android.discovery.usecases;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$observeCityChangeForVoucherCartClear$1$1", f = "DiscoveryListingUseCase.kt", l = {1772}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryListingUseCase$observeCityChangeForVoucherCartClear$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42681a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o0 f42682c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$observeCityChangeForVoucherCartClear$1$1(o0 o0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42682c = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryListingUseCase$observeCityChangeForVoucherCartClear$1$1 discoveryListingUseCase$observeCityChangeForVoucherCartClear$1$1 = new DiscoveryListingUseCase$observeCityChangeForVoucherCartClear$1$1(this.f42682c, dVar);
        discoveryListingUseCase$observeCityChangeForVoucherCartClear$1$1.b = obj;
        return discoveryListingUseCase$observeCityChangeForVoucherCartClear$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$observeCityChangeForVoucherCartClear$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42681a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                o0 o0Var = this.f42682c;
                kotlin.k kVar = Result.b;
                dagger.a aVar = o0Var.h2;
                if (aVar == null) {
                    Intrinsics.l("voucherCartSyncManager");
                    throw null;
                }
                in.swiggy.android.dovoucher.usecase.d dVar = (in.swiggy.android.dovoucher.usecase.d) aVar.get();
                this.b = null;
                this.f42681a = 1;
                if (dVar.b(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            kotlin.k kVar2 = Result.b;
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            new Result.Failure(th);
        }
        return Unit.f87273a;
    }
}
