package in.swiggy.android.foodcart.service;

import defpackage.e;
import in.swiggy.android.web.tejas.resources.f;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.foodcart.service.CartLynxFragmentService$toggleFoodCartShimmer$1", f = "CartLynxFragmentService.kt", l = {657}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CartLynxFragmentService$toggleFoodCartShimmer$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51245a;
    public final /* synthetic */ b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartLynxFragmentService$toggleFoodCartShimmer$1(b bVar, d dVar) {
        super(2, dVar);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new CartLynxFragmentService$toggleFoodCartShimmer$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CartLynxFragmentService$toggleFoodCartShimmer$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51245a;
        b bVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            long j2 = ((f) bVar.q.getF87262a()).b;
            this.f51245a = 1;
            if (n.l(j2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        bVar.v(false);
        in.swiggy.android.analytics.newrelic.b bVar2 = bVar.o;
        if (bVar2 != null) {
            bVar2.a("food_cart_shimmer_timeout_occurred", p0.e(new Pair("food_cart_shimmer_hide_source", "from_timeout")));
            return Unit.f87273a;
        }
        Intrinsics.l("newrelicPerformanceUtils");
        throw null;
    }
}
