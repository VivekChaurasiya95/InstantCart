package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.restaurant.card.compose.RestaurantListCardRenderer$ExpressLottieOverlay$1$1", f = "RestaurantListCardRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RestaurantListCardRenderer$ExpressLottieOverlay$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y f76802a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.l f76803c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantListCardRenderer$ExpressLottieOverlay$1$1(in.swiggy.android.widget.compose.kit.y yVar, String str, com.airbnb.lottie.compose.l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f76802a = yVar;
        this.b = str;
        this.f76803c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RestaurantListCardRenderer$ExpressLottieOverlay$1$1(this.f76802a, this.b, this.f76803c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RestaurantListCardRenderer$ExpressLottieOverlay$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (this.f76803c.getValue() != null) {
            this.f76802a.f69998a.invoke(new e1(this.b));
        }
        return Unit.f87273a;
    }
}
