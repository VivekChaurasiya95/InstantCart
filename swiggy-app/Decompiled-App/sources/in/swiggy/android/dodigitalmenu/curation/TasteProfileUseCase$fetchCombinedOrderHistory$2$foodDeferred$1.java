package in.swiggy.android.dodigitalmenu.curation;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.curation.TasteProfileUseCase$fetchCombinedOrderHistory$2$foodDeferred$1", f = "TasteProfileUseCase.kt", l = {110}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlin/Result;", "", "Lin/swiggy/android/ondevicellm/food/b;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
final class TasteProfileUseCase$fetchCombinedOrderHistory$2$foodDeferred$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Result<? extends List<? extends in.swiggy.android.ondevicellm.food.b>>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45872a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f45873c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TasteProfileUseCase$fetchCombinedOrderHistory$2$foodDeferred$1(r rVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45873c = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TasteProfileUseCase$fetchCombinedOrderHistory$2$foodDeferred$1 tasteProfileUseCase$fetchCombinedOrderHistory$2$foodDeferred$1 = new TasteProfileUseCase$fetchCombinedOrderHistory$2$foodDeferred$1(this.f45873c, dVar);
        tasteProfileUseCase$fetchCombinedOrderHistory$2$foodDeferred$1.b = obj;
        return tasteProfileUseCase$fetchCombinedOrderHistory$2$foodDeferred$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TasteProfileUseCase$fetchCombinedOrderHistory$2$foodDeferred$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45872a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                r rVar = this.f45873c;
                kotlin.k kVar = Result.b;
                o oVar = rVar.f45887a;
                this.b = null;
                this.f45872a = 1;
                oVar.getClass();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                obj = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new FoodOrderHistoryProvider$fetchFoodDeliveryOrders$2(oVar, null), this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            failure = (List) obj;
            kotlin.k kVar2 = Result.b;
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        return new Result(failure);
    }
}
