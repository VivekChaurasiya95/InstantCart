package in.swiggy.android.menupage.utils.cart;

import in.swiggy.android.repositories.cart.services.ICartService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.utils.cart.CartPrefetchService$initPrefetchFlow$$inlined$flatMapLatest$1", f = "CartPrefetchService.kt", l = {189}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Lkotlinx/coroutines/flow/h;", "it", "", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class CartPrefetchService$initPrefetchFlow$$inlined$flatMapLatest$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56717a;
    public /* synthetic */ kotlinx.coroutines.flow.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f56718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f56719d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartPrefetchService$initPrefetchFlow$$inlined$flatMapLatest$1(e eVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f56719d = eVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CartPrefetchService$initPrefetchFlow$$inlined$flatMapLatest$1 cartPrefetchService$initPrefetchFlow$$inlined$flatMapLatest$1 = new CartPrefetchService$initPrefetchFlow$$inlined$flatMapLatest$1(this.f56719d, (kotlin.coroutines.d) obj3);
        cartPrefetchService$initPrefetchFlow$$inlined$flatMapLatest$1.b = (kotlinx.coroutines.flow.h) obj;
        cartPrefetchService$initPrefetchFlow$$inlined$flatMapLatest$1.f56718c = obj2;
        return cartPrefetchService$initPrefetchFlow$$inlined$flatMapLatest$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56717a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.h hVar = this.b;
            ((Number) this.f56718c).longValue();
            e eVar = this.f56719d;
            ICartService iCartService = eVar.f56755i;
            kotlinx.coroutines.flow.g nVar = iCartService == null ? kotlinx.coroutines.flow.f.f87961a : new n(eVar.f56748a.b(iCartService), new CartPrefetchService$initPrefetchFlow$1$1(3, null), 1);
            this.b = null;
            this.f56718c = null;
            this.f56717a = 1;
            if (kotlinx.coroutines.flow.i.j(hVar, nVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
