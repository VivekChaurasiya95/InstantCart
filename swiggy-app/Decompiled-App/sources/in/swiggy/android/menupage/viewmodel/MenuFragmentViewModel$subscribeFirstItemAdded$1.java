package in.swiggy.android.menupage.viewmodel;

import in.swiggy.android.repositories.cart.services.ICartService;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$subscribeFirstItemAdded$1", f = "MenuFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuFragmentViewModel$subscribeFirstItemAdded$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f56873a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFragmentViewModel$subscribeFirstItemAdded$1(s sVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f56873a = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFragmentViewModel$subscribeFirstItemAdded$1(this.f56873a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFragmentViewModel$subscribeFirstItemAdded$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        io.reactivex.d dVarSubscribeFirstItemAdded;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        s sVar = this.f56873a;
        if (sVar.J3 == null) {
            ICartService iCartServiceD4 = sVar.D4();
            LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) ((iCartServiceD4 == null || (dVarSubscribeFirstItemAdded = iCartServiceD4.subscribeFirstItemAdded()) == null) ? null : dVarSubscribeFirstItemAdded.i(io.reactivex.android.schedulers.b.a()).l(new h(new f(sVar, 10), 2), new h(new q(0), 3)));
            sVar.J3 = lambdaSubscriber;
            if (lambdaSubscriber != null) {
                sVar.v.b(lambdaSubscriber);
            }
        }
        return Unit.f87273a;
    }
}
