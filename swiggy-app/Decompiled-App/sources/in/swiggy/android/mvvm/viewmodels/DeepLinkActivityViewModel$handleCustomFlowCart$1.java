package in.swiggy.android.mvvm.viewmodels;

import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.DeepLinkActivityViewModel$handleCustomFlowCart$1", f = "DeepLinkActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DeepLinkActivityViewModel$handleCustomFlowCart$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57974a;
    public final /* synthetic */ o b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepLinkActivityViewModel$handleCustomFlowCart$1(o oVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DeepLinkActivityViewModel$handleCustomFlowCart$1 deepLinkActivityViewModel$handleCustomFlowCart$1 = new DeepLinkActivityViewModel$handleCustomFlowCart$1(this.b, dVar);
        deepLinkActivityViewModel$handleCustomFlowCart$1.f57974a = obj;
        return deepLinkActivityViewModel$handleCustomFlowCart$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeepLinkActivityViewModel$handleCustomFlowCart$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        o oVar = this.b;
        try {
            kotlin.k kVar = Result.b;
            if (oVar.V3().getBoolean("is_custom_flow_cart", false)) {
                dagger.a aVar = oVar.r;
                if (aVar == null) {
                    Intrinsics.l("cartOperationsService");
                    throw null;
                }
                ((ICartOperationsService) aVar.get()).clearAllFoodCarts(MroCartScope.PREORDER.getScopeValue());
                com.facebook.appevents.internal.e.P(oVar.V3(), "is_custom_flow_cart", Boolean.FALSE);
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
        return Unit.f87273a;
    }
}
