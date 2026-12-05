package in.swiggy.android.discovery.usecases;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$observeUserLogoutForVoucherCartClear$disposable$1$1", f = "DiscoveryListingUseCase.kt", l = {1753}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryListingUseCase$observeUserLogoutForVoucherCartClear$disposable$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42683a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dovoucher.usecase.d f42684c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$observeUserLogoutForVoucherCartClear$disposable$1$1(in.swiggy.android.dovoucher.usecase.d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f42684c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryListingUseCase$observeUserLogoutForVoucherCartClear$disposable$1$1 discoveryListingUseCase$observeUserLogoutForVoucherCartClear$disposable$1$1 = new DiscoveryListingUseCase$observeUserLogoutForVoucherCartClear$disposable$1$1(this.f42684c, dVar);
        discoveryListingUseCase$observeUserLogoutForVoucherCartClear$disposable$1$1.b = obj;
        return discoveryListingUseCase$observeUserLogoutForVoucherCartClear$disposable$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$observeUserLogoutForVoucherCartClear$disposable$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42683a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                in.swiggy.android.dovoucher.usecase.d dVar = this.f42684c;
                kotlin.k kVar = Result.b;
                this.b = null;
                this.f42683a = 1;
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
